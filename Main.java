import javax.swing.*;
import java.awt.*;

class LightPanel extends JPanel {
    private Timer timer;
    private String activeLight = "RED";
    private int secondsSpent = 0;

    public LightPanel() {
        timer = new Timer(1000, e -> {
            secondsSpent++;

            if (activeLight.equals("RED") && secondsSpent == 10) {
                activeLight = "YELLOW";
                secondsSpent = 0;
            } else if (activeLight.equals("YELLOW") && secondsSpent == 3) {
                activeLight = "GREEN";
                secondsSpent = 0;
            } else if (activeLight.equals("GREEN") && secondsSpent == 7) {
                activeLight = "RED";
                secondsSpent = 0;
            }

            repaint();
        });
        timer.start();
    }

    public void restartCycle() {
        activeLight = "RED";
        secondsSpent = 0;
        repaint();
        timer.restart();
    }

    private int getCurrentDuration() {
        switch (activeLight) {
            case "YELLOW":
                return 3;
            case "GREEN":
                return 7;
            default:
                return 10;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int redAlpha = activeLight.equals("RED") ? 255 : 70;
        int yellowAlpha = activeLight.equals("YELLOW") ? 255 : 70;
        int greenAlpha = activeLight.equals("GREEN") ? 255 : 70;

        g.setColor(Color.DARK_GRAY);
        g.fillRoundRect(100, 80, 70, 200, 15, 15);

        g.setColor(new Color(255, 0, 0, redAlpha));
        g.fillOval(110, 90, 50, 50);

        g.setColor(new Color(255, 255, 0, yellowAlpha));
        g.fillOval(110, 150, 50, 50);

        g.setColor(new Color(0, 255, 0, greenAlpha));
        g.fillOval(110, 210, 50, 50);

        int remaining = getCurrentDuration() - secondsSpent;
        g.setColor(Color.BLACK);
        g.drawString(activeLight + " (" + remaining + " s)", 100, 305);
    }
}

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Traffic Light");
            LightPanel p = new LightPanel();

            JPanel bar = new JPanel();
            JButton restart = new JButton("Restart");
            restart.addActionListener(e -> p.restartCycle());
            bar.add(restart);

            f.setLayout(new BorderLayout());
            f.add(bar, BorderLayout.NORTH);
            f.add(p, BorderLayout.CENTER);

            f.setSize(300, 450);
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setVisible(true);
        });
    }
}