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