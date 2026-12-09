import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * saves and loads ratings in a text file so they are kept between sessions.
 * one rating per line, with the fields separated by tabs.
 */
public class DataFile {

    private String fileName;

    public DataFile(String fileName) {
        this.fileName = fileName;
    }

    /** reads every rating in the file. return empty list if file does not exist. */
    public List<MediaRating> readRatings() {
        List<MediaRating> ratings = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            return ratings;
        }
        try (Scanner in = new Scanner(file)) {
            while (in.hasNextLine()) {
                String[] p = in.nextLine().split("\t", -1);
                ratings.add(new MediaRating(p[0], p[1], p[2], p[3],
                        Integer.parseInt(p[4]), Integer.parseInt(p[5]),
                        Integer.parseInt(p[6]), p[7]));
            }
        } catch (Exception e) {
            System.err.println("Could not read " + fileName + ": " + e.getMessage());
        }
        return ratings;
    }

    /** adds one rating to end of file. returns true on success. */
    public boolean writeRating(MediaRating rating) {
        try (FileWriter out = new FileWriter(fileName, true)) {
            out.write(format(rating) + "\n");
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /** removes the rating from the file. returns true if removed. */
    public boolean removeRating(MediaRating rating) {
        List<MediaRating> ratings = readRatings();
        boolean removed = ratings.removeIf(r -> r.getRatingID().equals(rating.getRatingID()));
        if (!removed) {
            return false;
        }
        try (FileWriter out = new FileWriter(fileName)) {
            for (MediaRating r : ratings) {
                out.write(format(r) + "\n");
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /** turns one rating into one line of text. */
    private String format(MediaRating r) {
        return r.getRatingID() + "\t" + r.getType() + "\t" + clean(r.getTitle()) + "\t"
                + clean(r.getGenre()) + "\t" + r.getLengthValue1() + "\t" + r.getLengthValue2()
                + "\t" + r.getRating() + "\t" + clean(r.getNote());
    }

    /** tabs and line breaks would break the one-line format so they become spaces. */
    private String clean(String text) {
        return text.replace("\t", " ").replace("\n", " ").replace("\r", " ");
    }
}