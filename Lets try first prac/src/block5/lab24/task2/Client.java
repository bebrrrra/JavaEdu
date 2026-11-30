package block5.lab24.task2;

import java.util.Objects;

public class Client {
    private Chair chair;

    public void setChair(Chair chair) {
        this.chair = Objects.requireNonNull(chair, "Укажите стул");
    }

    public void sit() {
        if (chair == null) {
            throw new IllegalStateException("Сначала выберите стул");
        }
        sit(chair);
    }

    public void sit(Chair chair) {
        System.out.println("Клиент садится на " + chair.description() + ".");
    }
}
