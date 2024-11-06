
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Algorithm:
 *
 * 1. Begin by initializing an empty stack to hold operands during the evaluation process.
 * 2. Split the input postfix expression into individual tokens based on spaces.
 * 3. Iterate through each token in the postfix expression:
 *     a. If the token is an operand (e.g., a number), push it onto the stack.
 *     b. If the token is an operator (e.g., +, -, *, /, ^), pop the top two operands from the stack.
 *     c. Apply the operator to the two operands, then push the result of the operation back onto the stack.
 * 4. After processing all the tokens, the stack should contain a single value, which represents the result of the postfix expression.
 * 5. Display the final result to the user.
 *
 */


/**
 * Set the title of the frame to "Postfix Expression Evaluator."
 * Set the size of the frame to 600x400 and define it to close when the user exits.
 * Set the layout of the frame to BorderLayout.
 * Create the input panel using FlowLayout:
 * Add a label for "Enter Postfix Expression."
 * Add a text field for user input.
 * Add "Evaluate," "Clear," and "Back" buttons.
 * Create a result table with column headers ("Step", "Token", "Stack Status", "Operation", "Result").
 * Add the result table to a scroll pane and set it in the center of the layout.
 * Add action listeners to the buttons:
 * For "Evaluate": validate the postfix expression, and if valid, evaluate it.
 * For "Clear": clear the input field and the result table.
 * For "Back": return to the main frame and close the current frame.
 */
public class PostfixEvaluatorGUI extends JFrame {
    // GUI Components
    private JTextField inputField;
    private JButton evaluateButton;
    private JButton clearButton;
    private JTable resultTable;
    private DefaultTableModel tableModel;
    private JFrame mainFrame;

    public PostfixEvaluatorGUI(JFrame mainFrame) {
        this.mainFrame = mainFrame;
        // Set up the frame
        setTitle("Postfix Expression Evaluator");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        JLabel inputLabel = new JLabel("Enter Postfix Expression:");
        inputField = new JTextField(20);
        evaluateButton = new JButton("Evaluate");
        clearButton = new JButton("Clear");
        JButton backButton = new JButton("Back");

        inputPanel.add(inputLabel);
        inputPanel.add(inputField);
        inputPanel.add(evaluateButton);
        inputPanel.add(clearButton);
        inputPanel.add(backButton);
        add(inputPanel, BorderLayout.NORTH);

        // Result Table Panel
        String[] columnNames = {"Step", "Token", "Stack Status", "Operation", "Result"};
        tableModel = new DefaultTableModel(columnNames, 0);
        resultTable = new JTable(tableModel);

        JScrollPane tableScrollPane = new JScrollPane(resultTable);
        add(tableScrollPane, BorderLayout.CENTER);

        // Button Actions
        evaluateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String expression = inputField.getText();
                // Validate the postfix expression using regex
                if (!isValidPostfixExpression(expression)) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid postfix expression.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    evaluatePostfix(expression);
                }
            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inputField.setText("");
                tableModel.setRowCount(0); // Clear the table
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.setVisible(true);
                dispose();
            }
        });
    }

    /**
     * Define a regular expression pattern to match valid postfix expressions.
     * If the input expression does not match the pattern, return false.
     * Call hasValidOperandOperatorRatio to check the balance between operands and operators.
     * If the operand-operator ratio is valid, return true; otherwise, return false.
     */

    private boolean isValidPostfixExpression(String expression) {
        String regex = "^(\\d+\\s)*\\d+\\s*([+\\-*/^]\\s*(\\d+\\s)*)*$";
        // Check if the expression matches the pattern
        if (!expression.matches(regex)) {
            return false;
        }
        // Check if there are enough operands and operators
        return hasValidOperandOperatorRatio(expression);
    }

    /**
     * Split the expression into tokens using spaces as delimiters.
     * Initialize operandCount to 0.
     * For each token:
     * If it is an operand, increase operandCount.
     * If it is an operator, ensure there are at least two operands on the stack. If not, return false.
     * After applying the operator, decrease operandCount.
     * At the end, ensure that the final operand count is exactly 1. Return true if it is, otherwise false.
     */
    private boolean hasValidOperandOperatorRatio(String expression) {
        String[] tokens = expression.trim().split("\\s+");
        int operandCount = 0;
        for (String token : tokens) {
            if (isOperand(token)) {
                operandCount++;
            } else if (isOperator(token)) {
                if (operandCount < 2) {
                    return false;  // Not enough operands for the operator
                }
                operandCount--;  // After applying an operator, two operands become one result
            }
        }
        return operandCount == 1; // Final count must be one for valid expression
    }
    /**
     * Clear the result table.
     * Split the postfix expression into tokens.
     * Initialize an empty stack for operands.
     * Initialize step to 1.
     * For each token:
     * If it is an operand, push it onto the stack and record the operation in the table.
     * If it is an operator:
     * Pop the top two operands from the stack.
     * Perform the operation based on the operator.
     * Push the result back onto the stack.
     * Record the operation and the result in the table.
     * The final result remains in the stack.
     */
    private void evaluatePostfix(String expression) {
        tableModel.setRowCount(0);  // Clear any previous results
        LinkedStack <Double> stack = new LinkedStack<Double>();
        String[] tokens = expression.split(" ");
        int step = 1;
        for (String token : tokens) {
            if (isOperand(token)) {
                stack.push(Double.parseDouble(token));
                addRowToTable(step++, token, stack, "Push " + token, token);
            } else if (isOperator(token)) {
                double operand2 = stack.pop();
                double operand1 = stack.pop();
                double result = performOperation(token, operand1, operand2);
                stack.push(result);
                String operation = operand1 + " " + token + " " + operand2;
                addRowToTable(step++, token, stack, operation, String.valueOf(result));
            }
        }
    }

    /**
     * Try to convert the token to a double.
     * If the conversion is successful, return true (it is an operand).
     * If a NumberFormatException occurs, return false.
     * 6. Method: isOperator(String token)
     * Algorithm:
     *
     * Check if the token is one of the following: "+", "-", "*", "/", or "^".
     * If it matches any of these, return true; otherwise, return false.
     */
    private boolean isOperand(String token) {
        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check if the token is one of the following: "+", "-", "*", "/", or "^".
     * If it matches any of these, return true; otherwise, return false.
     */

    private boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/") || token.equals("^");
    }

    /**
     * Based on the operator:
     * If the operator is "+", return the sum of operand1 and operand2.
     * If the operator is "-", return the difference (operand1 - operand2).
     * If the operator is "*", return the product of operand1 and operand2.
     * If the operator is "/", return the quotient (operand1 / operand2).
     * If the operator is "^", return operand1 raised to the power of operand2.
     * If the operator is unknown, throw an IllegalArgumentException.
     */
    // Perform the operation based on the operator
    private double performOperation(String operator, double operand1, double operand2) {
        switch (operator) {
            case "+":
                return operand1 + operand2;
            case "-":
                return operand1 - operand2;
            case "*":
                return operand1 * operand2;
            case "/":
                return operand1 / operand2;
            case "^":
                return Math.pow(operand1, operand2);  // Power operation
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    /**
     * Convert the stack to a string for display purposes.
     * Add a row to the table with the values:
     * Step number.
     * Current token.
     * Current stack status.
     * Operation performed.
     * Result of the operation.
     */
    private void addRowToTable(int step, String token, Stack<Double> stack, String operation, String result) {
        String stackStatus = stack.toString();
        tableModel.addRow(new Object[]{step, token, stackStatus, operation, result});
    }

    /**
     * Use SwingUtilities.invokeLater to ensure the GUI is created on the Event Dispatch Thread (EDT).
     * Instantiate a new PostfixEvaluatorGUI object and make it visible.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PostfixEvaluatorGUI(null).setVisible(true);
            }
        });
    }

}