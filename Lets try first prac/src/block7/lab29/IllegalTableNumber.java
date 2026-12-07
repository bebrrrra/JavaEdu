package block7.lab29;

public class IllegalTableNumber extends RuntimeException {
    public IllegalTableNumber(int number) {
        super("Столика №" + number + " нет");
    }
}
