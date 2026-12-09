import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BrowseGUI{

    private RatingManager ratingManager;
    private MainGUI mainGUI;
    private MediaRating selectedRating;

    private JFrame f1;
    private JTable table;
    private DefaultTableModel tableModel;
    private List<MediaRating> displayed = new ArrayList<>();

    public BrowseGUI(RatingManager ratingManager, MainGUI mainGUI) {

        this.ratingManager = ratingManager;
        this.mainGUI = mainGUI;

        f1 = new JFrame("Media Rater: Browse Ratings");
        f1.setSize(800, 500);
        f1.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        f1.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                close();
            }
        });
        f1.setLayout(new FlowLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Browse Ratings", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JPanel resultsPanel = new JPanel(new BorderLayout());
        tableModel = new DefaultTableModel(new String[]{"Type", "Title", "Genre", "Length", "Rating", "Note"}, 0);
        table = new JTable(tableModel);
        table.setDefaultEditor(Object.class, null);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(3).setPreferredWidth(200);
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            selectRating(row < 0 ? null : displayed.get(row));
        });
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(720, 300));
        resultsPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        JButton cancelButton = new JButton("Cancel");
        JButton deleteButton = new JButton("Delete");
        cancelButton.addActionListener(e -> close());
        deleteButton.addActionListener(e -> helpDelete());

        buttonPanel.add(cancelButton);
        buttonPanel.add(deleteButton);

        panel.add(title, BorderLayout.NORTH);
        panel.add(resultsPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        f1.add(panel);
        f1.setLocationRelativeTo(null);
    }

    /** load all saved ratings into table */
    public void show(){
        f1.setVisible(true);
        display(ratingManager.getAllRatings());
    }

    /** fills table */
    public void display(List<MediaRating> ratings){
        displayed = ratings;
        tableModel.setRowCount(0);
        for (MediaRating r : ratings) {
            tableModel.addRow(new Object[]{r.getType(), r.getTitle(), r.getGenre(),
                    r.getLength(), "★".repeat(r.getRating()), r.getNote()});
        }
    }

    /** select rating*/
    public void selectRating(MediaRating rating){
        selectedRating = rating;
    }

    /** deletes selected rating */
    /*public void helpDelete(){
        if (selectedRating == null) {
            JOptionPane.showMessageDialog(f1, "Select a rating in the table first.");
        } else if (ratingManager.deleteRating(selectedRating)) {
            display(ratingManager.getAllRatings());
        } else {
            JOptionPane.showMessageDialog(f1, "The rating could not be deleted.");
        }
    }*/
    /** deletes selected rating */
    public void helpDelete() {
        if (selectedRating == null) {
            JOptionPane.showMessageDialog(f1, "Select a rating in the table first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                f1,
                "Delete \"" + selectedRating.getTitle() + "\"?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (ratingManager.deleteRating(selectedRating)) {
                selectedRating = null;
                display(ratingManager.getAllRatings());
            } else {
                JOptionPane.showMessageDialog(f1, "The rating could not be deleted.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
}


    /** close screen and show main GUI */
    public void close(){
        f1.dispose();
        mainGUI.show();
    }
}
