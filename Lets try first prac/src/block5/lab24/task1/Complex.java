package block5.lab24.task1;

public record Complex(int real, int imaginary) {
    @Override
    public String toString() {
        return real + (imaginary < 0 ? " - " : " + ") + Math.abs((long) imaginary) + "i";
    }
}
