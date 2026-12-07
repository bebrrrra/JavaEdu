package block7.lab30;

public final class Drink extends MenuItem implements Alcoholable {
    private static final long serialVersionUID = 1L;

    private final DrinkTypeEnum type;
    private final double alcoholVol;

    public Drink(int cost, String name, String description, DrinkTypeEnum type, double alcoholVol) {
        super(cost, name, description);
        if (type == null || !Double.isFinite(alcoholVol) || alcoholVol < 0 || alcoholVol > 100) {
            throw new IllegalArgumentException("Проверьте вид напитка и процент алкоголя");
        }
        this.type = type;
        this.alcoholVol = alcoholVol;
    }

    public DrinkTypeEnum getType() { return type; }
    public boolean isAlcoholicDrink() { return alcoholVol > 0; }
    public double getAlcoholVol() { return alcoholVol; }
}
