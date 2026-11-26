package JavaHomework3;



import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends Frame
        implements ActionListener {

    private TextField display;

    private double firstNumber = 0;
    private String operator = "";
    private boolean newNumber = true;

    public CalculatorApp() {

        setTitle("Basic Calculator");
        setSize(300, 360);
        setLayout(new BorderLayout(5, 5));

        display = new TextField("0");
        display.setEditable(false);

        add(display, BorderLayout.NORTH);

        Panel panel = new Panel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String text : buttons) {
            Button button = new Button(text);
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String key = e.getActionCommand();

        if (key.length() == 1 &&
            key.charAt(0) >= '0' &&
            key.charAt(0) <= '9') {

            if (newNumber || display.getText().equals("0")) {
                display.setText(key);
                newNumber = false;
            } else {
                display.setText(display.getText() + key);
            }

        } else if (key.equals("C")) {

            clear();

        } else if (key.equals("=")) {

            calculate();

        } else {

            try {
                firstNumber =
                    Double.parseDouble(display.getText());

                operator = key;
                newNumber = true;

            } catch (NumberFormatException ex) {
                clear();
            }
        }
    }

    private void calculate() {

        if (operator.isEmpty()) {
            return;
        }

        try {
            double secondNumber =
                Double.parseDouble(display.getText());

            double result = 0;

            switch (operator) {

                case "+":
                    result = firstNumber + secondNumber;
                    break;

                case "-":
                    result = firstNumber - secondNumber;
                    break;

                case "*":
                    result = firstNumber * secondNumber;
                    break;

                case "/":

                    if (secondNumber == 0) {
                        display.setText("Cannot divide by zero");
                        operator = "";
                        newNumber = true;
                        return;
                    }

                    result = firstNumber / secondNumber;
                    break;
            }

            if (result == Math.rint(result)) {
                display.setText(String.valueOf((long) result));
            } else {
                display.setText(String.valueOf(result));
            }

            operator = "";
            newNumber = true;

        } catch (NumberFormatException ex) {
            display.setText("Input Error");
            operator = "";
            newNumber = true;
        }
    }

    private void clear() {

        display.setText("0");
        firstNumber = 0;
        operator = "";
        newNumber = true;
    }

    public static void main(String[] args) {
        new CalculatorApp();
    }
}
