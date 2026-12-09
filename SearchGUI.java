import javax.swing.*;
import java.awt.*;
import java.util.*;

public class SearchGUI{
    
    private JFrame f1;
    private JTextField searchField;

    private DefaultListModel<String> resultModel;
    private JList<String> resultList;

    private ArrayList<String> ratings;

    public SearchGUI() {
        
        f1 = new JFrame("Media Rater: Search Ratings");
        f1.setSize(400, 560);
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
        // TODO: implement
    }

    public void selectRating(MediaRating rating){
        // TODO: implement
    }
    
    public void helpDelete(){
        // TODO: implement
    }

    public void display(){
        // TODO: implement
    }
    
    public void resetFields(){
        // TODO: implement
    }
    
    public void cancel(){
        // TODO: implement
    }

    public void close(){
        // TODO: implement
    }
    
   

    public static void main(String[] args){
        SearchGUI gui = new SearchGUI();
        gui.show();
    }
}

