package block3.lab5;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Task4 extends JPanel {
    private final BufferedImage[] frames;
    private int current = 0;   // номер текущего кадра
    private int posX = 0;      // положение спрайта по X

    public Task4(BufferedImage[] frames) {
        this.frames = frames;
        setPreferredSize(new Dimension(600, 300));

        // Таймер раз в 100 мс: следующий кадр + сдвиг вправо
        new Timer(100, e -> {
            current = (current + 1) % frames.length;
            posX += 5;
            if (posX > getWidth()) posX = -frames[0].getWidth();
            repaint();
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        BufferedImage f = frames[current];
        g.drawImage(f, posX, (getHeight() - f.getHeight()) / 2, this);
    }

    /** Режет картинку на n равных кадров по горизонтали. */
    static BufferedImage[] split(BufferedImage sheet, int n) {
        int fw = sheet.getWidth() / n;
        BufferedImage[] res = new BufferedImage[n];
        for (int i = 0; i < n; i++) {
            res[i] = sheet.getSubimage(i * fw, 0, fw, sheet.getHeight());
        }
        return res;
    }

    /** Запасные кадры, если картинка не передана. */
    static BufferedImage[] generate(int n) {
        BufferedImage[] res = new BufferedImage[n];
        for (int i = 0; i < n; i++) {
            BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = img.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int d = 30 + i * 60 / (n - 1);          // диаметр растёт от кадра к кадру
            g.setColor(Color.getHSBColor(i / (float) n, 0.8f, 0.95f));
            g.fillOval(50 - d / 2, 50 - d / 2, d, d);
            g.dispose();
            res[i] = img;
        }
        return res;
    }

    public static void main(String[] args) throws IOException {
        BufferedImage[] frames;
        if (args.length >= 1) {
            int n = args.length >= 2 ? Integer.parseInt(args[1]) : 4;
            frames = split(ImageIO.read(new File(args[0])), n);
        } else {
            frames = generate(6);
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Animation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new Task4(frames));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
