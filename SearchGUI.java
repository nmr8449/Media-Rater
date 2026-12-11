import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * searches ratings by title and lets user delete one of the results
 */
public class SearchGUI {

    private RatingManager ratingManager;
    private MainGUI mainGUI;
    private MediaRating selectedRating;

    private JFrame frame;
    private JTextField titleField;
    private JTable table;
    private DefaultTableModel tableModel;
    private List<MediaRating> displayed = new ArrayList<>();

    public SearchGUI(RatingManager ratingManager, MainGUI mainGUI) {
        this.ratingManager = ratingManager;
        this.mainGUI = mainGUI;

        frame = new JFrame("Media Rater - Search Ratings");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cancel();
            }
        });

        titleField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton resetButton = new JButton("Reset");
        searchButton.addActionListener(e -> search(titleField.getText()));
        resetButton.addActionListener(e -> resetFields());

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchBar.add(new JLabel("Title:"));
        searchBar.add(titleField);
        searchBar.add(searchButton);
        searchBar.add(resetButton);

        tableModel = new DefaultTableModel(new String[]{"Type", "Title", "Genre", "Length", "Rating", "Note"}, 0);
        table = new JTable(tableModel);
        table.setDefaultEditor(Object.class, null);
        table.getColumnModel().getColumn(3).setPreferredWidth(200);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            selectRating(row < 0 ? null : displayed.get(row));
        });

        JButton deleteButton = new JButton("Delete Selected");
        JButton backButton = new JButton("Back");
        deleteButton.addActionListener(e -> helpDelete());
        backButton.addActionListener(e -> cancel());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(deleteButton);
        buttons.add(backButton);

        frame.add(searchBar, BorderLayout.NORTH);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);
        frame.setSize(800, 450);
        frame.setLocationRelativeTo(null);
    }

    public void show() {
        frame.setVisible(true);
    }

    /** search ratings by title */
    public void search(String title) {
        display(ratingManager.searchByTitle(title));
    }

    /** fill table with ratings */
    public void display(List<MediaRating> ratings) {
        displayed = ratings;
        tableModel.setRowCount(0);
        for (MediaRating r : ratings) {
            tableModel.addRow(new Object[]{r.getType(), r.getTitle(), r.getGenre(),
                    r.getLength(), "★".repeat(r.getRating()), r.getNote()});
        }
    }

    /** set selected rating */
    public void selectRating(MediaRating rating) {
        selectedRating = rating;
    }

    /** deletes selected rating */
    public void helpDelete() {
        if (selectedRating == null) {
            JOptionPane.showMessageDialog(frame, "Select a rating in the table first.");
        } else if (ratingManager.deleteRating(selectedRating)) {
            display(ratingManager.searchByTitle(titleField.getText()));
        } else {
            JOptionPane.showMessageDialog(frame, "The rating could not be deleted.");
        }
    }

    /** clears search box */
    public void resetFields() {
        titleField.setText("");
        display(new ArrayList<>());
    }

    public void cancel() {
        close();
    }

    /** closes screen and shows main GUI again */
    public void close() {
        frame.dispose();
        mainGUI.show();
    }
}