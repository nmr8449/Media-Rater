import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class SearchGUI{
    
    private RatingManager ratingManager;
    private MainGUI mainGUI;

    private JFrame f1;
    private JTextField searchField;

    private DefaultListModel<String> resultModel;
    private JList<String> resultList;

    private List<MediaRating> ratings;


    public SearchGUI(RatingManager ratingManager, MainGUI mainGUI) {
        
        this.ratingManager = ratingManager;
        this.mainGUI = mainGUI;
        this.ratings = new ArrayList<>();

        f1 = new JFrame("Media Rater: Search Ratings");
        f1.setSize(600, 600);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLocationRelativeTo(null);
        f1.setLayout(new BorderLayout());
        
        ratings = new ArrayList<>();

        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,30,20,30));
        
        JLabel title = new JLabel("Search Ratings", SwingConstants.CENTER);
       title.setFont(new Font("Arial", Font.BOLD, 26));
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        searchField = new JTextField(16);
        JButton searchButton = new JButton("Search");
        searchPanel.add(new JLabel("Search by title: "), BorderLayout.NORTH);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);
                        
        JPanel top = new JPanel(new GridLayout(2,1,0,10));
        top.add(title);
        top.add(searchPanel);
        

        resultModel = new DefaultListModel<>();
        resultList = new JList<>(resultModel);

        JScrollPane scrollPane = new JScrollPane(resultList);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        JButton cancelButton = new JButton("Cancel");
        JButton deleteButton = new JButton("Delete Selected");

        buttonPanel.add(cancelButton);
        buttonPanel.add(deleteButton);
        
        panel.add(top, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        
        f1.add(panel);

        searchButton.addActionListener(e -> search());
        deleteButton.addActionListener(e -> helpDelete());
        cancelButton.addActionListener(e -> cancel());
    }
    
    public void show(){
        f1.setVisible(true);
    }

    public void search(){
        String query = searchField.getText().trim();
        if(query.isEmpty()){
            JOptionPane.showMessageDialog(f1, "Enter a title");
            return;
        }
        ratings = ratingManager.searchByTitle(query);
        display();
    }
    
    public void helpDelete() {
    int selectedIndex = resultList.getSelectedIndex();
    if (selectedIndex < 0 || ratings == null || selectedIndex >= ratings.size()) {
        JOptionPane.showMessageDialog(f1, "Please select a rating to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
        return;
    } 

    MediaRating selected = ratings.get(selectedIndex);
    int confirm = JOptionPane.showConfirmDialog(f1, "Delete \"" + selected.getTitle() + "\"?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
    
    if (confirm == JOptionPane.YES_OPTION) {
        if (ratingManager.deleteRating(selected)) { 
            ratings.remove(selectedIndex);
            display();
        } else {
            JOptionPane.showMessageDialog(f1, "Could not delete rating.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

    public void display(){
        resultModel.clear();
        if(ratings == null || ratings.isEmpty())
            resultModel.addElement("No matching ratings");
        else{
            for(MediaRating r : ratings){
                resultModel.addElement(r.toString());
            }
        }

    }
    
    public void resetFields(){
        // TODO: implement
    }
    
    public void cancel() {
        close();
    }

    public void close() {
        f1.dispose();
        if (mainGUI != null) {
            mainGUI.show();
        }
    }
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RatingManager manager = new RatingManager(new DataFile("ratings.txt"));
            new SearchGUI(manager, null).show();
        });
    }
}

