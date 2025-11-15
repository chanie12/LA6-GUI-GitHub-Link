import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class Survey_Progress_Indicator extends JFrame {
    private JPanel contentPane;
    private JProgressBar progressBar;
    private JLabel nameLabel;
    private JTextField nameField;
    private JLabel BirthLabel;
    private JTextField BirthField;
    private JLabel genderLabel;
    private JTextField genderField;
    private JLabel numberLabel;
    private JTextField numberField;
    private JLabel emailLabel;
    private JTextField emailField;
    private JLabel messageLabel;
    private JButton submitButton;

    public Survey_Progress_Indicator() {
        setTitle("Survey Progress Indicator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        pack();
        setLocationRelativeTo(null);

        // Set component names (for testing or accessibility)
        progressBar.setName("progressBar");
        nameField.setName("nameField");
        BirthField.setName("birthField");
        genderField.setName("genderField");
        numberField.setName("numberField");
        emailField.setName("emailField");
        submitButton.setName("submitButton");
        messageLabel.setName("messageLabel");

        // Set progress bar range
        progressBar.setMinimum(0);
        progressBar.setMaximum(5);
        progressBar.setValue(0);

        // Add listeners to all text fields
        addProgressListener(nameField);
        addProgressListener(BirthField);
        addProgressListener(genderField);
        addProgressListener(numberField);
        addProgressListener(emailField);

        // Submit button logic
        submitButton.addActionListener(e -> {
            boolean allFilled = !nameField.getText().trim().isEmpty()
                    && !BirthField.getText().trim().isEmpty()
                    && !genderField.getText().trim().isEmpty()
                    && !numberField.getText().trim().isEmpty()
                    && !emailField.getText().trim().isEmpty();

            if (allFilled) {
                messageLabel.setText("Thank you for answering");
            } else {
                messageLabel.setText("All fields are required");
            }
        });

        setVisible(true);
    }

    // Helper method to track progress
    private void addProgressListener(JTextField field) {
        field.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateProgress(); }
            public void removeUpdate(DocumentEvent e) { updateProgress(); }
            public void changedUpdate(DocumentEvent e) { updateProgress(); }
        });
    }

    // Count how many fields are filled and update progress bar
    private void updateProgress() {
        int filled = 0;
        if (!nameField.getText().trim().isEmpty()) filled++;
        if (!BirthField.getText().trim().isEmpty()) filled++;
        if (!genderField.getText().trim().isEmpty()) filled++;
        if (!numberField.getText().trim().isEmpty()) filled++;
        if (!emailField.getText().trim().isEmpty()) filled++;

        progressBar.setValue(filled);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Survey_Progress_Indicator::new);
    }
}
