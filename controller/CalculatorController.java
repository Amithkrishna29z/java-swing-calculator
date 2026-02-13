package controller;

import model.CalculatorModel;
import view.CalculatorView;

import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import java.awt.event.ActionEvent;

/**
 * The Controller component of the Calculator application.
 * This class coordinates the Model and View.
 * It listens for user actions in the View, invokes the appropriate methods in
 * the Model,
 * and updates the View with the results.
 */
public class CalculatorController implements ActionListener {

    private CalculatorModel model;
    private CalculatorView view;

    /**
     * Constructor to initialize the controller.
     * 
     * @param model The CalculatorModel instance.
     * @param view  The CalculatorView instance.
     */
    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;

        view.addAddListener(this);
        view.addSubListener(this);
        view.addMulListener(this);
        view.addDivListener(this);
        view.addClearListener(this);
    }

    /**
     * Handles action events from the view.
     * Performs the requested operation and updates the view.
     * 
     * @param e The ActionEvent.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double a = view.getNum1();
            double b = view.getNum2();
            double res = 0;
            Object src = e.getSource();

            if (src instanceof JButton) {
                String cmd = e.getActionCommand();
                switch (cmd) {
                    case "Add":
                        res = model.add(a, b);
                        break;
                    case "Sub":
                        res = model.sub(a, b);
                        break;
                    case "Mul":
                        res = model.mul(a, b);
                        break;
                    case "Div":
                        res = model.div(a, b);
                        break;
                    case "Clear":
                        view.clearFields();
                        break;
                }
                view.setResult(res);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
