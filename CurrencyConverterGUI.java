import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class CurrencyConverterGUI extends JFrame {

    private JComboBox<String> fromCurrency;
    private JComboBox<String> toCurrency;
    private JTextField amountField;
    private JLabel resultLabel;

    private Map<String, Double> rates;

    public CurrencyConverterGUI() {
        setTitle("Currency Converter");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Exchange rates ---
        rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("INR", 83.5);
        rates.put("EUR", 0.92);
        rates.put("JPY", 150.25);
        rates.put("GBP", 0.78);

        // --- Components ---
        JLabel amountLabel = new JLabel("Amount:");
        gbc.gridx = 0; gbc.gridy = 0;
        add(amountLabel, gbc);

        amountField = new JTextField();
        gbc.gridx = 1; gbc.gridy = 0;
        add(amountField, gbc);

        JLabel fromLabel = new JLabel("From:");
        gbc.gridx = 0; gbc.gridy = 1;
        add(fromLabel, gbc);

        fromCurrency = new JComboBox<>(rates.keySet().toArray(new String[0]));
        gbc.gridx = 1; gbc.gridy = 1;
        add(fromCurrency, gbc);

        JLabel toLabel = new JLabel("To:");
        gbc.gridx = 0; gbc.gridy = 2;
        add(toLabel, gbc);

        toCurrency = new JComboBox<>(rates.keySet().toArray(new String[0]));
        gbc.gridx = 1; gbc.gridy = 2;
        add(toCurrency, gbc);

        JButton convertBtn = new JButton("Convert");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(convertBtn, gbc);

        resultLabel = new JLabel(" ");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(resultLabel, gbc);

        // --- Button Action ---
        convertBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                convertCurrency();
            }
        });
    }

    private void convertCurrency() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String from = (String) fromCurrency.getSelectedItem();
            String to = (String) toCurrency.getSelectedItem();

            double result = amount * (rates.get(to) / rates.get(from));
            resultLabel.setText(String.format("%.2f %s = %.2f %s", amount, from, result, to));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CurrencyConverterGUI().setVisible(true));
    }
}