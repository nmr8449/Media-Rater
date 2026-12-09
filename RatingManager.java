<<<<<<< HEAD
public class RatingManager {

=======
import java.util.ArrayList;
import java.util.List;
public class RatingManager {

    private List<MediaRating> ratings = new ArrayList<>();
    private DataFile dataFile;

    public RatingManager(DataFile dataFile) {
        this.dataFile = dataFile;
    }

    /** saves new ratijg */
    public boolean addRating(MediaRating rating) {
        return dataFile.writeRating(rating);
    }

    /** returns all ratings */
    public List<MediaRating> getAllRatings() {
        ratings = dataFile.readRatings();
        return ratings;
    }

    /** returns ratings with titles containing input text */
    public List<MediaRating> searchByTitle(String title) {
        ratings = dataFile.readRatings();
        List<MediaRating> matchingRatings = new ArrayList<>();
        for (MediaRating rating : ratings) {
            if (rating.getTitle().toLowerCase().contains(title.trim().toLowerCase())) {
                matchingRatings.add(rating);
            }
        }
        return matchingRatings;
    }

    /** deletes a rating */
    public boolean deleteRating(MediaRating rating) {
        return dataFile.removeRating(rating);
    }
>>>>>>> 3ce8b97fd66622080670563a346c61d146992722
}