package block5.lab22;

import javax.swing.SwingUtilities;

public class Task2 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorView view = new CalculatorView();
            new CalculatorController(new RpnCalculator(), view);
            view.setVisible(true);
        });
    }
}
