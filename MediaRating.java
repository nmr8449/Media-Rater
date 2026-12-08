import java.util.UUID;

/**
 * single rating entry for a movie, TV show or book.
 *
 * Length is stored as two numbers whose meaning depends on the type:
 *   Movie   -> lengthValue1 = hours,   lengthValue2 = minutes
 *   TV Show -> lengthValue1 = seasons, lengthValue2 = episodes
 *   Book    -> lengthValue1 = pages,   lengthValue2 = 0 (unused)
 */
public class MediaRating {

    public static final String MOVIE = "Movie";
    public static final String TV_SHOW = "TV Show";
    public static final String BOOK = "Book";

    private String ratingID;
    private String title;
    private String genre;
    private String type;
    private int lengthValue1;
    private int lengthValue2;
    private int rating;      // 1 to 5 stars
    private String note;     // optional

    /** creates a rating with a generated ID */
    public MediaRating(String type, String title, String genre,
                       int lengthValue1, int lengthValue2, int rating, String note) {
        this(UUID.randomUUID().toString(), type, title, genre,
                lengthValue1, lengthValue2, rating, note);
    }

    /** recreates a rating that already has an ID. */
    public MediaRating(String ratingID, String type, String title, String genre,
                       int lengthValue1, int lengthValue2, int rating, String note) {
        this.ratingID = ratingID;
        this.type = type == null ? "" : type;
        this.title = title == null ? "" : title;
        this.genre = genre == null ? "" : genre;
        this.lengthValue1 = lengthValue1;
        this.lengthValue2 = lengthValue2;
        this.rating = rating;
        this.note = note == null ? "" : note;
    }

    public String getRatingID() {
        return ratingID;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public String getGenre() {
        return genre;
    }

    public int getRating() {
        return rating;
    }

    public String getNote() {
        return note;
    }

    public int getLengthValue1() {
        return lengthValue1;
    }

    public int getLengthValue2() {
        return lengthValue2;
    }

    /** readable length". */
    public String getLength() {
        switch (type) {
            case MOVIE:
                return lengthValue1 + "h " + lengthValue2 + "m";
            case TV_SHOW:
                return plural(lengthValue1, "season") + ", " + plural(lengthValue2, "episode");
            case BOOK:
                return plural(lengthValue1, "page");
            default:
                return lengthValue1 + " / " + lengthValue2;
        }
    }

    private static String plural(int n, String word) {
        return n + " " + word + (n == 1 ? "" : "s");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MediaRating)) {
            return false;
        }
        return ratingID != null && ratingID.equals(((MediaRating) o).ratingID);
    }

    @Override
    public int hashCode() {
        return ratingID == null ? 0 : ratingID.hashCode();
    }

    @Override
    public String toString() {
        return type + ": " + title + " (" + rating + "/5)";
    }
}