package block5.lab24.task3;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

public class EditorFrame extends JFrame {
    private final ICreateDocument factory;
    private final JFileChooser chooser = new JFileChooser();
    private IDocument document;

    public EditorFrame(ICreateDocument factory) {
        this.factory = factory;
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                exit();
            }
        });

        JMenu file = new JMenu("File");
        addMenuItem(file, "New", this::newDocument);
        addMenuItem(file, "Open", this::openDocument);
        addMenuItem(file, "Save", this::saveDocument);
        file.addSeparator();
        addMenuItem(file, "Exit", this::exit);
        JMenuBar menu = new JMenuBar();
        menu.add(file);
        setJMenuBar(menu);

        showDocument(factory.createNew());
        pack();
        setLocationRelativeTo(null);
    }

    private void addMenuItem(JMenu menu, String label, Runnable action) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(event -> action.run());
        menu.add(item);
    }

    private void newDocument() {
        if (canReplaceDocument()) {
            showDocument(factory.createNew());
        }
    }

    private void openDocument() {
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path path = chooser.getSelectedFile().toPath();
        if (!canReplaceDocument()) {
            return;
        }
        try {
            showDocument(factory.createOpen(path));
        } catch (IOException exception) {
            showError("Не удалось открыть файл", exception);
        }
    }

    private boolean saveDocument() {
        Path path = document.getPath();
        if (path == null) {
            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
                return false;
            }
            path = chooser.getSelectedFile().toPath();
            if (Files.exists(path) && JOptionPane.showConfirmDialog(this,
                    "Заменить существующий файл?", "Сохранение", JOptionPane.YES_NO_OPTION)
                    != JOptionPane.YES_OPTION) {
                return false;
            }
        }
        try {
            document.save(path);
            updateTitle();
            return true;
        } catch (IOException exception) {
            showError("Не удалось сохранить файл", exception);
            return false;
        }
    }

    private boolean canReplaceDocument() {
        if (!document.isModified()) {
            return true;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Сохранить изменения?",
                "Редактор", JOptionPane.YES_NO_CANCEL_OPTION);
        return choice == JOptionPane.NO_OPTION
                || (choice == JOptionPane.YES_OPTION && saveDocument());
    }

    private void exit() {
        if (canReplaceDocument()) {
            dispose();
        }
    }

    private void showDocument(IDocument document) {
        this.document = document;
        setContentPane(document.getComponent());
        updateTitle();
        validate();
        repaint();
    }

    private void updateTitle() {
        Path path = document.getPath();
        setTitle("Редактор — " + (path == null ? "Новый документ" : path.getFileName()));
    }

    private void showError(String message, IOException exception) {
        JOptionPane.showMessageDialog(this, message + "\n" + exception.getMessage(),
                "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
