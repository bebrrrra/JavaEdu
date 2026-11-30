package block5.lab24.task2;

public class Task2 {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        VictorianChair victorian = factory.createVictorianChair();
        client.setChair(victorian);
        client.sit();
        System.out.println("Возраст стула: " + victorian.getAge());

        FunctionalChair functional = factory.createFunctionalChair();
        client.sit(functional);
        System.out.println("Сумма 2 и 3: " + functional.sum(2, 3));

        MagicChair magic = factory.createMagicianChair();
        client.sit(magic);
        magic.doMagic();
    }
}
