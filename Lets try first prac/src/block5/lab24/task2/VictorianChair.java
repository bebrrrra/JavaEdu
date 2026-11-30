package block5.lab24.task2;

public class VictorianChair implements Chair {
    private final int age;

    public VictorianChair(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст стула не может быть отрицательным");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String description() {
        return "викторианский стул";
    }
}
