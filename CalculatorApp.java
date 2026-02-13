import model.CalculatorModel;
import view.CalculatorView;
import controller.CalculatorController;

/**
 * The Main class of the Calculator application.
 * This class serves as the entry point for the application.
 * It initializes the Model, View, and Controller.
 */
public class CalculatorApp {
    /**
     * The main method to start the application.
     * 
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        CalculatorModel model = new CalculatorModel();
        CalculatorView view = new CalculatorView();
        new CalculatorController(model, view);
    }

}
