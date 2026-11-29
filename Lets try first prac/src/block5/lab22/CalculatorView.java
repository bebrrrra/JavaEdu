package block5.lab22;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CalculatorView extends JFrame {
    private final JTextField expression = new JTextField(34);
    private final JTextField result = new JTextField(34);
    private final JButton calculate = new JButton("Вычислить");
    private final JButton clear = new JButton("Очистить");

    public CalculatorView() {
        super("Калькулятор ОПН");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel expressionLabel = new JLabel("Выражение (например, 2 3 +)");
        expressionLabel.setLabelFor(expression);
        JLabel resultLabel = new JLabel("Результат");
        resultLabel.setLabelFor(result);
        result.setEditable(false);

        JPanel fields = new JPanel(new GridLayout(0, 1, 0, 6));
        fields.add(expressionLabel);
        fields.add(expression);
        fields.add(resultLabel);
        fields.add(result);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(clear);
        buttons.add(calculate);

        JPanel content = new JPanel(new BorderLayout(0, 8));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(fields, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        setContentPane(content);
        getRootPane().setDefaultButton(calculate);
        pack();
        setLocationRelativeTo(null);
    }

    public String getExpression() {
        return expression.getText();
    }

    public void onCalculate(ActionListener listener) {
        calculate.addActionListener(listener);
    }

    public void onClear(ActionListener listener) {
        clear.addActionListener(listener);
    }

    public void showResult(String value) {
        result.setText(value);
    }

    public void showError(String message) {
        result.setText("");
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
        expression.requestFocusInWindow();
    }

    public void clear() {
        expression.setText("");
        result.setText("");
        expression.requestFocusInWindow();
    }
}
