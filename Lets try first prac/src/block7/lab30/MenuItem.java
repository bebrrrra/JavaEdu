package block7.lab30;

import block7.lab29.Position;

public abstract class MenuItem extends Position {
    private static final long serialVersionUID = 1L;

    protected MenuItem(int cost, String name, String description) {
        super(cost, name, description);
    }

    @Override
    public String toString() { return getName() + " — " + getCost() + " руб."; }
}
