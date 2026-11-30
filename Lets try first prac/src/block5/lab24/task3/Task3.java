package block5.lab24.task3;

import javax.swing.SwingUtilities;

public class Task3 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EditorFrame(new CreateTextDocument()).setVisible(true));
    }
}
