import javax.swing.*;

public class NumberCounter extends JFrame {
    private JPanel numberCounter;
    private JButton increaseButton;
    private JButton decreaseButton;
    private JLabel countLabel;

    private int count = 0; // internal counter

    public NumberCounter() {
        setTitle("Number Counter"); // gives the window a name.
        setContentPane(numberCounter); // attaches your designed panel to the window.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // closes the app when the window is closed.
        pack(); // sizes the window to fit the components neatly.
        setLocationRelativeTo(null); // centers the window on the screen.

        // Set initial label text
        countLabel.setText(Integer.toString(count)); // Initialize the label so it shows 0 on startup

        // Set component names (for testing or accessibility)
        countLabel.setName("countLabel");
        increaseButton.setName("increaseButton");
        decreaseButton.setName("decreaseButton");

        // Increase button logic
        increaseButton.addActionListener (e -> {
            count++;
            countLabel.setText(Integer.toString(count));
        });

        // Decrease button logic
        decreaseButton.addActionListener(e -> {
            count--;
            countLabel.setText(Integer.toString(count));
        });

        setVisible(true); // makes the window appear on screen
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NumberCounter::new);
    }
}
