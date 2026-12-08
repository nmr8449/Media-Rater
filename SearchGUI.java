import javax.swing.*;
import java.awt.*;

public class SearchGUI{
    
    private JFrame f1;

    public SearchGUI() {
        
        f1 = new JFrame("Media Rater: Search Ratings");
        f1.setSize(400, 400);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(new FlowLayout());
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        
        JLabel title = new JLabel("Search Ratings", SwingConstants.CENTER);
       title.setFont(new Font("Arial", Font.BOLD, 26));
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        // TODO: add input
        JButton searchButton = new JButton("Search");
        searchPanel.add(searchButton);
        
        
                
        JPanel resultsPanel = new JPanel(new GridBagLayout());
        // TODO: add aspects
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        JButton cancelButton = new JButton("Cancel");
        //JButton deleteButton = new JButton("Delete");

        buttonPanel.add(cancelButton);
        //buttonPanel.add(deleteButton);
        
        panel.add(title);
        panel.add(searchPanel);
        panel.add(resultsPanel);
        panel.add(buttonPanel);

        
        f1.add(panel);
    }
    
    public void show(){
        f1.setVisible(true);
    }

    public void searchByTitle(String title){
        // TODO: implement
    }
    
    public void cancel(){
        // TODO: implement
    }
    
   

    public static void main(String[] args){
        SearchGUI gui = new SearchGUI();
        gui.show();
    }
}

