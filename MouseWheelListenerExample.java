// package GUI.event;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseWheelListenerExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("MouseWheelListener Example");

        // Create a panel
        JPanel panel = new JPanel();

        panel.setBackground(Color.LIGHT_GRAY);

        // Label to display wheel movement
        JLabel label = new JLabel("Scroll your mouse wheel");

        // Register MouseWheelListener
        panel.addMouseWheelListener(new MouseWheelListener() {

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {

                // Get the number of wheel rotation units
                int rotation = e.getWheelRotation();

                if (rotation < 0) {

                    label.setText("Mouse Wheel Scrolled UP!");

                } else if (rotation > 0) {

                    label.setText("Mouse Wheel Scrolled DOWN!");

                } else {

                    label.setText("No wheel movement!");
                }
            }
        });

        frame.setLayout(new BorderLayout());

        frame.add(panel, BorderLayout.CENTER);
        frame.add(label, BorderLayout.SOUTH);

        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}