import javax.swing.*;
import java.awt.*;

public class MainGUI{
    
    private JFrame f1;
    private RatingManager ratingManager;

    public MainGUI() {
        this.ratingManager = new RatingManager(new DataFile("ratings.txt"));

        f1 = new JFrame("Media Rater");
        f1.setSize(400, 400);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLocationRelativeTo(null);

        f1.setLayout(new FlowLayout());
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        
        JLabel title = new JLabel("Media Rater", SwingConstants.CENTER);
       title.setFont(new Font("Arial", Font.BOLD, 26));
        
        JButton addButton = new JButton("Add Rating");
        JButton searchButton = new JButton("Search Ratings");
        JButton browseButton = new JButton("Browse Ratings");
        
        addButton.addActionListener(e -> helpAddRating());
        searchButton.addActionListener(e -> helpSearch());
        browseButton.addActionListener(e -> helpBrowse());

        panel.add(title);
        panel.add(addButton);
        panel.add(searchButton);
        panel.add(browseButton);
        
        f1.add(panel);
    }
    
    public void show(){
        f1.setVisible(true);
    }
    
    public void helpAddRating(){
        f1.dispose();
        new AddRatingGUI(ratingManager, this).show();
    }
    
    public void helpSearch(){
        f1.dispose();
        new SearchGUI(ratingManager, this).show();
    }
    
    public void helpBrowse(){
        f1.dispose();
        new BrowseGUI(ratingManager, this).show();
    }

    public static void main(String[] args){
        MainGUI gui = new MainGUI();
        gui.show();
    }
}
