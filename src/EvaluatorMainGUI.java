import javax.swing.*;
import java.awt.*;

/**
 * Algorithm:
 * Create a JFrame object called frame with the title "Main GUI" and set its layout as BorderLayout.
 * Configure the frame to close the application when the window is closed using setDefaultCloseOperation.
 * Set the frame's size to 400x300 pixels.
 * Create a JLabel object titleLabel with the text "Infix to Postfix Evaluator" and center the text using SwingConstants.CENTER.
 * Set the font of the title label to a bold serif font, size 24.
 * Add the label to the top (BorderLayout.NORTH) of the frame.
 * Create two JPanel objects:
 * One called namesPanel that will hold elements vertically using BoxLayout.Y_AXIS.
 * One called panel to hold buttons, with a GridBagLayout.
 * Initialize a GridBagConstraints object gbc with an inset of 10 pixels on all sides to manage spacing.
 * Create a JButton labeled "Open InfixToPostfixGUI". Add an action listener:
 * When clicked, instantiate InfixToPostfixGUI with the current frame as an argument.
 * Make the new GUI visible and hide the current frame.
 * Add the button to the panel at position (0, 0) using GridBagLayout.
 * Create a JButton labeled "Open PostfixEvaluatorGUI". Add an action listener:
 * When clicked, instantiate PostfixEvaluatorGUI with the current frame as an argument.
 * Make the new GUI visible and hide the current frame.
 * Add the button to the panel at position (1, 0) using GridBagLayout.
 * Add the button panel to the center of the frame (BorderLayout.CENTER).
 * Set the frame visible using frame.setVisible(true).
 */

public class EvaluatorMainGUI{
    public static void main(String[] args) {
        // Create the main frame
        JFrame frame = new JFrame("Main GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // Create the title label
        JLabel titleLabel = new JLabel("Infix to Postfix Evaluator", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Create the panel to hold names
        JPanel namesPanel = new JPanel();
        namesPanel.setLayout(new BoxLayout(namesPanel, BoxLayout.Y_AXIS));

        // Create the panel to hold the buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Create the InfixToPostfix button
        JButton infixToPostfixButton = new JButton("Open InfixToPostfixGUI");
        infixToPostfixButton.addActionListener(e -> {
            InfixToPostfixGUI infixGui = new InfixToPostfixGUI(frame);
            infixGui.setVisible(true);
            frame.setVisible(false);
        });
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(infixToPostfixButton, gbc);

        // Create the PostfixEvaluator button
        JButton postfixEvaluatorButton = new JButton("Open PostfixEvaluatorGUI");
        postfixEvaluatorButton.addActionListener(e -> {
            PostfixEvaluatorGUI postfixGui = new PostfixEvaluatorGUI(frame);
            postfixGui.setVisible(true);
            frame.setVisible(false);
        });
        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(postfixEvaluatorButton, gbc);

        // Add panel to the frame
        frame.add(panel, BorderLayout.CENTER);

        // Set the frame visibility
        frame.setVisible(true);
    }
}