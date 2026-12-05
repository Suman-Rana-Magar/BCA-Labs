import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KeyListenerExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("KeyListener Example");

        JTextField textField = new JTextField("", 20);

        JLabel pressedLabel = new JLabel("Key Pressed: ");
        JLabel typedLabel = new JLabel("Character Typed: ");
        JLabel releasedLabel = new JLabel("Key Released: ");

        textField.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                pressedLabel.setText(
                        "Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode())
                );
            }

            @Override
            public void keyTyped(KeyEvent e) {
                typedLabel.setText(
                        "Character Typed: " + e.getKeyChar()
                );
            }

            @Override
            public void keyReleased(KeyEvent e) {
                releasedLabel.setText(
                        "Key Released: " + KeyEvent.getKeyText(e.getKeyCode())
                );
            }
        });

        frame.setLayout(new FlowLayout());

        frame.add(textField);
        frame.add(pressedLabel);
        frame.add(typedLabel);
        frame.add(releasedLabel);

        frame.setSize(400, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
