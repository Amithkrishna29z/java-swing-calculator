package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.ActionListener;

/**
 * The View component of the Calculator application.
 * This class handles the user interface and user interactions.
 * It displays the calculator form and captures user input.
 */
public class CalculatorView extends JFrame {

    private JTextField num1 = new JTextField();
    private JTextField num2 = new JTextField();
    private JTextField result = new JTextField();

    private JButton add = new JButton("Add");
    private JButton sub = new JButton("Sub");
    private JButton mul = new JButton("Mul");
    private JButton div = new JButton("Div");
    private JButton clear = new JButton("Clear");

    /**
     * Constructor to initialize the view.
     * Sets up the frame, layout, and components.
     */
    public CalculatorView() {
        setTitle("Swing Calculator");
        setSize(400, 250);
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel clearPanel = new JPanel(new BorderLayout());
        clearPanel.add(clear, BorderLayout.CENTER);
        setLayout(new GridLayout(6, 2, 5, 5));

        add(new JLabel("Number 1"));
        add(num1);
        add(new JLabel("Number 2"));
        add(num2);

        add(add);
        add(sub);
        add(mul);
        add(div);
        add(clearPanel);
        add(new JLabel());

        add(new JLabel("Result"));
        add(result);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    /**
     * Registers an ActionListener for the Add button.
     * 
     * @param l The ActionListener to be added.
     */
    public void addAddListener(ActionListener l) {
        add.addActionListener(l);
    }

    /**
     * Registers an ActionListener for the Subtract button.
     * 
     * @param l The ActionListener to be added.
     */
    public void addSubListener(ActionListener l) {
        sub.addActionListener(l);
    }

    /**
     * Registers an ActionListener for the Multiply button.
     * 
     * @param l The ActionListener to be added.
     */
    public void addMulListener(ActionListener l) {
        mul.addActionListener(l);
    }

    /**
     * Registers an ActionListener for the Divide button.
     * 
     * @param l The ActionListener to be added.
     */
    public void addDivListener(ActionListener l) {
        div.addActionListener(l);
    }

    /**
     * Registers an ActionListener for the Clear button.
     * 
     * @param l The ActionListener to be added.
     */
    public void addClearListener(ActionListener l) {
        clear.addActionListener(l);
    }

    /**
     * Retrieves the first number from the input field.
     * 
     * @return The first number as a double.
     * @throws NumberFormatException if the input is not a valid number.
     */
    public double getNum1() {
        return Double.parseDouble(num1.getText());
    }

    /**
     * Retrieves the second number from the input field.
     * 
     * @return The second number as a double.
     * @throws NumberFormatException if the input is not a valid number.
     */
    public double getNum2() {
        return Double.parseDouble(num2.getText());
    }

    /**
     * Sets the result in the result field.
     * 
     * @param value The result value to display.
     */
    public void setResult(double value) {
        result.setText(String.valueOf(value));
    }

    /**
     * Clears all input and result fields.
     */
    public void clearFields() {
        num1.setText("");
        num2.setText("");
        result.setText("");
    }

}
