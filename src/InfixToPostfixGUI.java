import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;

/**
 * This class extends JFrame and contains interactive components such as text fields,
 * buttons, and tables to manage the user interface. It implements the stack-based
 * algorithm to convert infix expressions to postfix.
 */

public class InfixToPostfixGUI extends JFrame {
    //pajavadoc comment dito ange at aleks
    private JTextField inputField;
    private JButton convertButton;
    private JButton clearButton;
    private JTable resultTable;
    private DefaultTableModel tableModel;
    private JFrame mainFrame; //references for the back button

    /**
     * Initialize the title of the frame to "Infix to Postfix Converter" and set the size to 600x400 pixels.
     * Set the default operation to exit the application when the window is closed.
     * Create a JPanel object inputPanel with a FlowLayout and add components:
     * A label prompting the user to enter an infix expression.
     * A text field inputField to input the expression.
     * A "Convert" button for triggering the conversion.
     * A "Clear" button to reset the input and table.
     * A "Back" button to return to the main frame.
     * Add the input panel to the BorderLayout.NORTH of the frame.
     * Create a DefaultTableModel with column names for the conversion steps and initialize a table resultTable with this model.
     * Add the table in the center (BorderLayout.CENTER) using a JScrollPane.
     * Attach action listeners:
     * For the "Convert" button, invoke the convertToPostfix() method, display the result in a dialog, and update the table.
     * For the "Clear" button, reset the input field and clear the table model.
     * For the "Back" button, make the main frame visible and close the current window.
     */

    public InfixToPostfixGUI(JFrame mainFrame) {
        this.mainFrame = mainFrame; //A reference for the back button
        setTitle("Infix to Postfix Converter");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel inputPanel = new JPanel(new FlowLayout());
        JLabel inputLabel = new JLabel("Enter Infix Expression:");
        inputField = new JTextField(20);
        convertButton = new JButton("Convert");
        clearButton = new JButton("Clear");
        JButton backButton = new JButton("Back");


        inputPanel.add(inputLabel);
        inputPanel.add(inputField);
        inputPanel.add(convertButton);
        inputPanel.add(clearButton);
        inputPanel.add(backButton); //back button
        add(inputPanel, BorderLayout.NORTH);

        String[] columnNames = {"Step", "Token", "Output", "Stack"};
        tableModel = new DefaultTableModel(columnNames, 0);
        resultTable = new JTable(tableModel);

        JScrollPane tableScrollPane = new JScrollPane(resultTable);
        add(tableScrollPane, BorderLayout.CENTER);

        //pajavadoc comment dito ange at aleks
        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String expression = inputField.getText().replaceAll("\\s+", "");
                tableModel.setRowCount(0);
                String postfix = convertToPostfix(expression);
                JOptionPane.showMessageDialog(null, "Postfix Expression: " + postfix,
                        "Conversion Result", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inputField.setText("");
                tableModel.setRowCount(0); // Clear the table
            }
        });
        //backbutton
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.setVisible(true);
                dispose();
            }
        });
    }

    /**
     * Initialize an empty StringBuilder output to store the resulting postfix expression.
     * Create an empty Stack<String> to hold operators and parentheses.
     * Convert the input expression into a char[] array.
     * Initialize a step counter (step = 1) to track each conversion step.
     * Loop through each character (token) in the expression:
     * If token is an operand (numeric or alphabetical), append it to the output, update the table with the current step, token, output, and stack.
     * If token is an operator, pop operators from the stack with higher or equal precedence and append them to the output, push the current operator to the stack, and update the table.
     * If token is a left parenthesis (, push it to the stack.
     * If token is a right parenthesis ), pop and append operators from the stack until the left parenthesis ( is found, and update the table.
     * After the loop, pop all remaining operators from the stack and append them to the output.
     * Return the resulting output string as the postfix expression.
     */

    private String convertToPostfix(String expression) {
        StringBuilder output = new StringBuilder();
        Stack<String> stack = new Stack<>();
        char[] tokens = expression.toCharArray();
        int step = 1;

        for (char token : tokens) {
            String tokenStr = String.valueOf(token);
            if (isOperand(tokenStr)) {
                output.append(tokenStr).append(" ");
                addRowToTable(step++, tokenStr, output.toString().trim(), stack.toString());
            } else if (isOperator(tokenStr)) {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(tokenStr)) {
                    output.append(stack.pop()).append(" ");
                }
                stack.push(tokenStr);
                addRowToTable(step++, tokenStr, output.toString().trim(), stack.toString());
            } else if (tokenStr.equals("(")) {
                stack.push(tokenStr);
            } else if (tokenStr.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    output.append(stack.pop()).append(" ");
                }
                stack.pop(); // Remove the "(" from the stack
                addRowToTable(step++, ")", output.toString().trim(), stack.toString());
            }
        }

        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(" ");
        }

        return output.toString().trim();
    }

    /**
     * Check if the token matches either a numeric digit (\\d+) or an alphabetical letter ([A-Za-z]).
     * Return true if it matches; otherwise, return false.
     */
    private boolean isOperand(String token) {
        return token.matches("\\d+") || token.matches("[A-Za-z]");
    }

    /**
     * Check if the token equals one of the operators +, -, *, /, or ^.
     * Return true if it matches; otherwise, return false.
     */
    private boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/") || token.equals("^");
    }

    /**
     * If the operator is + or -, return precedence level 1.
     * If the operator is * or /, return precedence level 2.
     * If the operator is ^, return precedence level 3.
     * Return precedence level 0 for invalid operators or unrecognized inputs.
     */
    private int precedence(String operator) {
        switch (operator) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 2;
            case "^":
                return 3;
            default:
                return 0;
        }
    }

    /**
     * Add a new row to the tableModel with the step, token, output, and stack as column values.
     */
    private void addRowToTable(int step, String token, String output, String stack) {
        tableModel.addRow(new Object[]{step, token, output, stack});
    }

    /**
     * Use SwingUtilities.invokeLater() to ensure that the GUI creation runs on the Event Dispatch Thread (EDT).
     * Create a new instance of InfixToPostfixGUI with null as the mainFrame argument and set the GUI visible.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new InfixToPostfixGUI(null).setVisible(true);
            }
        });
    }

}