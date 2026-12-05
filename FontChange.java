import javax.swing.*;
import java.awt.*;

public class FontChange {

  public static void main(String[] args) {

    JFrame frame = new JFrame("Font Styles Example");

    FontPanel panel = new FontPanel();

    frame.add(panel);

    frame.pack();

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    frame.setLocationRelativeTo(null);

    frame.setVisible(true);
  }
}

class FontPanel extends JPanel {

  public FontPanel() {
    setPreferredSize(new Dimension(420, 190));
  }

  @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // First line: plain serif font.
        g.setFont(new Font("Serif", Font.PLAIN, 22));
        g.drawString("Plain Serif Text", 25, 45);

        // Second line: bold sans-serif font.
        g.setFont(new Font("SansSerif", Font.BOLD, 26));
        g.drawString("Bold SansSerif", 25, 95);

        // Third line: italic monospaced font.
        g.setFont(new Font("Monospaced", Font.ITALIC, 20));
        g.drawString("Italic Monospaced", 25, 145);
    }
}
