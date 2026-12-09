import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;

public class AddRatingGUI {

    private RatingManager ratingManager;
    private MainGUI mainGUI;

    private JFrame f1;
    private JComboBox<String> typeBox;
    private JTextField titleField;
    private JTextField genreField;
    private JLabel length1Label;
    private JLabel length2Label;
    private JTextField length1Field;
    private JTextField length2Field;
    private JComboBox<Integer> ratingBox;
    private JTextArea noteArea;

    public AddRatingGUI(RatingManager ratingManager, MainGUI mainGUI) {

        this.ratingManager = ratingManager;
        this.mainGUI = mainGUI;

        f1 = new JFrame("Media Rater: Add Rating");
        f1.setSize(600, 600);
        f1.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        f1.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cancel();
            }
        });
        f1.setLayout(new FlowLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Add Rating", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        typeBox = new JComboBox<>(new String[]{MediaRating.MOVIE, MediaRating.TV_SHOW, MediaRating.BOOK});
        titleField = new JTextField(15);
        genreField = new JTextField(15);
        length1Label = new JLabel();
        length2Label = new JLabel();
        length1Field = new JTextField();
        length2Field = new JTextField();
        ratingBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        noteArea = new JTextArea(2, 15);
        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);
        typeBox.addActionListener(e -> updateLengthFields());
        updateLengthFields();

        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        inputPanel.add(new JLabel("Type:"));
        inputPanel.add(typeBox);
        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("Genre:"));
        inputPanel.add(genreField);
        inputPanel.add(length1Label);
        inputPanel.add(length1Field);
        inputPanel.add(length2Label);
        inputPanel.add(length2Field);
        inputPanel.add(new JLabel("Rating (1-5 stars):"));
        inputPanel.add(ratingBox);
        
        JPanel notePanel = new JPanel(new GridLayout(1, 2, 10, 10));
        JLabel noteLabel = new JLabel("Note (optional):");
        noteLabel.setVerticalAlignment(SwingConstants.TOP);
        notePanel.add(noteLabel);
        notePanel.add(noteArea);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(notePanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        JButton cancelButton = new JButton("Cancel");
        JButton saveButton = new JButton("Save");
        JButton resetButton = new JButton("Reset");
        cancelButton.addActionListener(e -> cancel());
        resetButton.addActionListener(e -> resetFields());
        saveButton.addActionListener(e -> saveRating(
                (String) typeBox.getSelectedItem(),
                titleField.getText(),
                genreField.getText(),
                length1Field.getText(),
                length2Field.getText(),
                (Integer) ratingBox.getSelectedItem(),
                noteArea.getText()));

        buttonPanel.add(cancelButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(saveButton);

        panel.add(title, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        f1.add(panel);
        f1.setLocationRelativeTo(null);
    }

    /** change length field to match type */
    private void updateLengthFields() {
        String type = (String) typeBox.getSelectedItem();
        if (type == null || type.equals(MediaRating.MOVIE)) {
            length1Label.setText("Length (hours):");
            length2Label.setText("Length (minutes):");
        } else if (type.equals(MediaRating.TV_SHOW)) {
            length1Label.setText("Seasons:");
            length2Label.setText("Episodes:");
        } else {
            length1Label.setText("Pages:");
            length2Label.setText("");
        }
        length1Field.setText("");
        length2Field.setText("");
        length2Field.setVisible(!MediaRating.BOOK.equals(type));
    }

    public void show(){
        f1.setVisible(true);
    }

    /** saves rating */
    public void saveRating(String type, String title, String genre, String length1, String length2, int rating, String note){
        title = title.trim();
        genre = genre.trim();
        int value1 = toNumber(length1);
        int value2 = type.equals(MediaRating.BOOK) ? 0 : toNumber(length2);

        if (title.isEmpty() || genre.isEmpty()) {
            showError("Title and genre cannot be empty.");
        } else if (value1 < 0 || value2 < 0) {
            showError("Length must be whole numbers (0 or more).");
        } else if (rating < 1 || rating > 5) {
            showError("Rating must be from 1 to 5.");
        } else {
            MediaRating entry = new MediaRating(type, title, genre, value1, value2, rating, note.trim());
            if (ratingManager.addRating(entry)) {
                close();
            } else {
                showError("The rating could not be saved.");
            }
        }
    }

    /** error msg */
    public void showError(String message){
        JOptionPane.showMessageDialog(f1, message, "Invalid input", JOptionPane.WARNING_MESSAGE);
    }

    /** clear form */
    public void resetFields(){
        typeBox.setSelectedIndex(0);
        titleField.setText("");
        genreField.setText("");
        ratingBox.setSelectedItem(1);
        noteArea.setText("");
        updateLengthFields();
    }

    public void cancel(){
        close();
        
    }

    /** close screen, show main GUI */
   public void close() {
    f1.dispose();
    if (mainGUI != null) {
        mainGUI.show();
    }
}

    /** string to number */
    private int toNumber(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        DataFile dataFile = new DataFile("ratings.txt");
        RatingManager manager = new RatingManager(dataFile);
        AddRatingGUI gui = new AddRatingGUI(manager, null);
        gui.show();
    });
}

}