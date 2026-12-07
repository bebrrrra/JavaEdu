package block7.lab32;

import java.nio.file.Path;

public final class Main {
    public static void main(String[] args) {
        block7.lab30.Main.run(Path.of(args.length == 0 ? "orders.dat" : args[0]));
    }
}
