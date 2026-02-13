# Swing Calculator

A simple calculator application built using Java Swing and the MVC (Model-View-Controller) architectural pattern.

## Project Structure

The project is organized into the following packages:

- **src** (Root)
    - `CalculatorApp.java`: The main entry point of the application. It initializes the Model, View, and Controller and launches the application.
- **model**
    - `CalculatorModel.java`: Contains the business logic of the application. It performs arithmetic operations like addition, subtraction, multiplication, and division.
- **view**
    - `CalculatorView.java`: Handles the user interface. It creates the window, buttons, and text fields, and provides methods to get user input and display results.
- **controller**
    - `CalculatorController.java`: Acts as an intermediary between the Model and the View. It listens for user actions (button clicks) from the View, calls the appropriate methods in the Model, and updates the View with the result.

## MVC Architecture

This project follows the Model-View-Controller (MVC) design pattern:

1.  **Model (`CalculatorModel`)**: Represents the data and business logic. It is independent of the user interface. In this app, it performs the calculations.
2.  **View (`CalculatorView`)**: Represents the visualization of the data. It displays the UI components (buttons, text fields) and sends user actions to the Controller. It does not contain any business logic.
3.  **Controller (`CalculatorController`)**: Handles user input and interactions. It receives events from the View, updates the Model, and refreshes the View. It keeps the Model and View separate.

## How to Run

1.  **Compile the Java files:**
    Open a terminal or command prompt, navigate to the project root directory (where `CalculatorApp.java` is located), and run:

    ```bash
    javac CalculatorApp.java model/CalculatorModel.java view/CalculatorView.java controller/CalculatorController.java
    ```

2.  **Run the Application:**
    After compilation, run the application using:

    ```bash
    java CalculatorApp
    ```

## Usage

1.  Enter a number in the "Number 1" field.
2.  Enter a number in the "Number 2" field.
3.  Click on one of the operation buttons ("Add", "Sub", "Mul", "Div").
4.  The result will be displayed in the "Result" field.
5.  Click "Clear" to reset the fields.
