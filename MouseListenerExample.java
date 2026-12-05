// package GUI.event;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseListenerExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("MouseListener Example");

        // Create a panel
        JPanel panel = new JPanel();

        panel.setPreferredSize(new Dimension(350, 200));
        panel.setBackground(Color.CYAN);

        // Label to display mouse activity
        JLabel label = new JLabel("Perform mouse activities inside the panel");

        // Register MouseListener with the panel
        panel.addMouseListener(new MouseListener() {

            // Executes when the mouse is clicked
            @Override
            public void mouseClicked(MouseEvent e) {

                label.setText("Mouse Clicked!");
            }

            // Executes when a mouse button is pressed
            @Override
            public void mousePressed(MouseEvent e) {

                label.setText("Mouse Button Pressed!");
            }

            // Executes when a mouse button is released
            @Override
            public void mouseReleased(MouseEvent e) {

                label.setText("Mouse Button Released!");
            }

            // Executes when the mouse enters the panel
            @Override
            public void mouseEntered(MouseEvent e) {

                label.setText("Mouse Entered the Panel!");
            }

            // Executes when the mouse leaves the panel
            @Override
            public void mouseExited(MouseEvent e) {

                label.setText("Mouse Exited the Panel!");
            }
        });

        frame.setLayout(new BorderLayout());

        frame.add(panel, BorderLayout.CENTER);
        frame.add(label, BorderLayout.SOUTH);

        frame.setSize(450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}