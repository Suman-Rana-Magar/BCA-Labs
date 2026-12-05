// package GUI.event;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseMotionListenerExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("MouseMotionListener Example");

        // Create a panel
        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);

        // Label to display mouse coordinates
        JLabel label = new JLabel("Move your mouse inside the panel");

        // Register MouseMotionListener
        panel.addMouseMotionListener(new MouseMotionListener() {

            // Executes whenever the mouse moves without pressing a button
            @Override
            public void mouseMoved(MouseEvent e) {

                int x = e.getX();
                int y = e.getY();

                label.setText("Mouse Position: X = " + x + ", Y = " + y);
            }

            // Executes when the mouse moves while a button is pressed
            @Override
            public void mouseDragged(MouseEvent e) {

                int x = e.getX();
                int y = e.getY();

                label.setText("Dragging: X = " + x + ", Y = " + y);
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