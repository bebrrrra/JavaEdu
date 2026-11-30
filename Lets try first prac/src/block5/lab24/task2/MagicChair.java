package block5.lab24.task2;

public class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магический стул исчезает и появляется снова.");
    }

    @Override
    public String description() {
        return "магический стул";
    }
}
