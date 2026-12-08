import javax.swing.*;
import java.awt.*;

public class MainGUI{
    
    private JFrame f1;

    public MainGUI() {
        
        f1 = new JFrame("Media Rater");
        f1.setSize(400, 400);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(new FlowLayout());
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        
        JLabel title = new JLabel("Media Rater", SwingConstants.CENTER);
       title.setFont(new Font("Arial", Font.BOLD, 26));
        
        JButton addButton = new JButton("Add Rating");
        JButton searchButton = new JButton("Search Ratings");
        JButton browseButton = new JButton("Browse Ratings");
        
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
        // TODO: implement
    }
    
    public void helpSearch(){
        // TODO: implement
    }
    
    public void helpBrowse(){
        // TODO: implement
    }

    public static void main(String[] args){
        MainGUI gui = new MainGUI();
        gui.show();
    }
}
