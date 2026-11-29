package block5.lab22;

public class CalculatorController {
    public CalculatorController(RpnCalculator calculator, CalculatorView view) {
        view.onCalculate(event -> {
            try {
                view.showResult(Double.toString(calculator.evaluate(view.getExpression())));
            } catch (IllegalArgumentException | ArithmeticException exception) {
                view.showError(exception.getMessage());
            }
        });
        view.onClear(event -> view.clear());
    }
}
