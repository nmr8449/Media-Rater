import javax.swing.*;
import java.awt.*;

public class AddRatingGUI{
    
    private JFrame f1;

    public AddRatingGUI() {
        
        f1 = new JFrame("Media Rater: Add Rating");
        f1.setSize(400, 400);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(new FlowLayout());
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        
        JLabel title = new JLabel("Add Rating", SwingConstants.CENTER);
       title.setFont(new Font("Arial", Font.BOLD, 26));
        
        JPanel inputPanel = new JPanel(new GridLayout(10,10,10,10));

        // TODO: add inputs
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        JButton cancelButton = new JButton("Cancel");
        JButton saveButton = new JButton("Save");

        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);
        
        panel.add(title);
        panel.add(inputPanel);
        panel.add(buttonPanel);
        
        f1.add(panel);
    }
    
    public void show(){
        f1.setVisible(true);
    }
    
    public void saveRating(String type, String title, String genre, int length1, int length2, int rating, String note){
        // TODO: implement
    }
    
    public void cancel(){
        // TODO: implement
    }
    
    public void close(){
        // TODO: implement
    }

    public static void main(String[] args){
        AddRatingGUI gui = new AddRatingGUI();
        gui.show();
    }
}

