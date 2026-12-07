package block7.lab29;

public abstract class Position implements Item, java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final int cost;
    private final String name;
    private final String description;

    protected Position(int cost, String name, String description) {
        if (cost < 0 || name == null || name.isBlank() || description == null || description.isBlank()) {
            throw new IllegalArgumentException("Укажите название, описание и неотрицательную цену");
        }
        this.cost = cost;
        this.name = name;
        this.description = description;
    }

    public final int getCost() { return cost; }
    public final String getName() { return name; }
    public final String getDescription() { return description; }
}
