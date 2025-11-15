import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CharacterCounter extends JFrame {
    private JPanel contentPane;            // bind root panel to this name in the .form
    private JTextArea messageTextArea;     // bind to messageTextArea
    private JTextField characterTextField; // bind to characterTextField
    private JButton countButton;           // bind to countButton
    private JLabel countLabel;             // bind to countLabel
    private JLabel enterCharacterLabel;    // bind to enterCharacterLabel (optional label in UI)

    public CharacterCounter() {
        setTitle("Character Counter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Attach the form root panel created by the GUI Designer
        setContentPane(contentPane);

        // Ensure proper sizing and location
        pack();
        setLocationRelativeTo(null);

        // Initialize visible text
        countLabel.setText("Count: 0");
        enterCharacterLabel.setText("Enter character:"); // optional, if not set in .form

        // Optional: set component names for testing/accessibility
        messageTextArea.setName("messageTextArea");
        characterTextField.setName("characterTextField");
        countButton.setName("countButton");
        countLabel.setName("countLabel");

        // Count button logic (explicit, simple)
        countButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = messageTextArea.getText();
                String chText = characterTextField.getText();

                if (chText == null || chText.length() != 1) {
                    JOptionPane.showMessageDialog(
                            CharacterCounter.this,
                            "Please enter exactly one character.",
                            "Input error",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                char target = chText.charAt(0);
                int count = 0;
                for (int i = 0; i < text.length(); i++) {
                    if (text.charAt(i) == target) {
                        count++;
                    }
                }

                countLabel.setText("Count: " + count);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CharacterCounter::new);
    }
}
