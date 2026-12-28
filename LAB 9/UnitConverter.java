import javax.swing.*;
import java.awt.*;

public class UnitConverter extends JFrame {

    private JTextField inputField;
    private JComboBox<String> conversionBox;
    private JLabel resultLabel;

    public UnitConverter() {
        setTitle("GUI Unit Converter");
        setSize(420, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));

        JLabel heading = new JLabel("UNIT CONVERTER");
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        add(heading);

        add(new JLabel("Enter Value:"));

        inputField = new JTextField(12);
        add(inputField);

        String[] conversions = {
            "Kilometres to Miles",
            "Miles to Kilometres",
            "Celsius to Fahrenheit",
            "Fahrenheit to Celsius",
            "Kilograms to Pounds",
            "Pounds to Kilograms"
        };

        conversionBox = new JComboBox<>(conversions);
        add(conversionBox);

        JButton convertButton = new JButton("Convert");
        add(convertButton);

        resultLabel = new JLabel("Result will appear here.");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 15));
        add(resultLabel);

        convertButton.addActionListener(e -> convert());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void convert() {
        try {
            double value = Double.parseDouble(
                inputField.getText().trim()
            );

            String choice =
                (String) conversionBox.getSelectedItem();

            double result;
            String unit;

            switch (choice) {

                case "Kilometres to Miles":
                    result = value * 0.621371;
                    unit = "miles";
                    break;

                case "Miles to Kilometres":
                    result = value / 0.621371;
                    unit = "kilometres";
                    break;

                case "Celsius to Fahrenheit":
                    result = (value * 9 / 5) + 32;
                    unit = "Fahrenheit";
                    break;

                case "Fahrenheit to Celsius":
                    result = (value - 32) * 5 / 9;
                    unit = "Celsius";
                    break;

                case "Kilograms to Pounds":
                    result = value * 2.20462;
                    unit = "pounds";
                    break;

                case "Pounds to Kilograms":
                    result = value / 2.20462;
                    unit = "kilograms";
                    break;

                default:
                    return;
            }

            resultLabel.setText(
                String.format("Result: %.2f %s", result, unit)
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Please enter a valid number."
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UnitConverter());
    }
}