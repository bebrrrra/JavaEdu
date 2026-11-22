package block4.lab20;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Tasks 1-3 ===");
        GenericTriple<String, Dog, Integer> triple =
                new GenericTriple<>("Hello", new Dog("Rex"), 25);
        System.out.println(triple.getFirst());
        System.out.println(triple.getSecond());
        System.out.println(triple.getThird());
        triple.printTypes();

        System.out.println("\n=== MinMax ===");
        MinMax<Integer> numbers = new MinMax<>(new Integer[]{Integer.valueOf(5),
                Integer.valueOf(2),
                Integer.valueOf(9),
                Integer.valueOf(1),
                Integer.valueOf(7)});
        System.out.println("Min: " + numbers.min());
        System.out.println("Max: " + numbers.max());

        System.out.println("\n=== Calculator ===");
        System.out.println("Sum: " + Calculator.sum(10, 2.5));
        System.out.println("Multiply: " + Calculator.multiply(4, 2.5f));
        System.out.println("Divide: " + Calculator.divide(10, 4.0));
        System.out.println("Subtract: " + Calculator.subtraction(10L, 2.5));


    }
}