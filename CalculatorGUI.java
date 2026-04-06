/* 
Homework 5
CalculatorGUI.java
*/

package cop2085;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI {

    public static void constructGUI() {
        // J Frame
        JFrame frame = new JFrame("Calculator App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set layout
        frame.setLayout(new GridLayout(5, 2));

        frame.add(new JLabel("Number 1: "));
        JTextField number1Field = new JTextField();
        number1Field.setHorizontalAlignment(JTextField.LEFT);
        number1Field.setPreferredSize(new Dimension(100, 25));
        frame.add(number1Field);

        frame.add(new JLabel("Number 2: "));
        JTextField number2Field = new JTextField();
        number1Field.setHorizontalAlignment(JTextField.LEFT);
        number1Field.setPreferredSize(new Dimension(100, 25));
        frame.add(number2Field);

        frame.add(new JLabel("Operation:"));
        String[] operations = { "Add", "Subtract", "Multiply", "Divide" };
        JComboBox<String> operationBox = new JComboBox<>(operations);
        operationBox.setPreferredSize(new Dimension(100, 25));
        frame.add(operationBox);

        JButton calculateButton = new JButton("Calculate");
        JLabel resultJLabel = new JLabel("Result will appear here");

        frame.add(new JLabel(""));
        frame.add(calculateButton);
        frame.add(new JLabel(""));
        frame.add(resultJLabel);

        
        // Action Listener for the button
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                double num1 = Double.parseDouble(number1Field.getText());
                double num2 = Double.parseDouble(number2Field.getText());
                String operation = (String) operationBox.getSelectedItem();
                double result = 0;

                    if ("Add".equals(operation)) {
                        result = num1 + num2;
                    }

                    else if ("Subtract".equals(operation)) {
                        result = num1 - num2;
                    }

                    else if ("Multiply".equals(operation)) {
                        result = num1 * num2;
                    }

                    else if ("Divide".equals(operation)) {
                        result = num1 / num2;
                    }

                    resultJLabel.setText("Result: " + result);
                }

                catch (NumberFormatException ex) {
                    resultJLabel.setText("Please enter valid numbers.");
                }

            }
        });


        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                constructGUI();
            }
        });
    }
}