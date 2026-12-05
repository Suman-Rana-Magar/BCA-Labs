// package GUI.event;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ComponentListenerExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("ComponentListener Example");

        // Create a panel
        JPanel panel = new JPanel();

        panel.setBackground(Color.CYAN);

        // Create a label
        JLabel label = new JLabel(
            "Resize the window or hide/show the panel"
        );

        // Create a button to hide or show the panel
        JButton button = new JButton("Hide Panel");

        // Register ComponentListener with the panel
        panel.addComponentListener(new ComponentListener() {

            // Executes when the panel is resized
            @Override
            public void componentResized(ComponentEvent e) {

                System.out.println(
                    "Panel Resized: Width = "
                    + panel.getWidth()
                    + ", Height = "
                    + panel.getHeight()
                );
            }

            // Executes when the panel is moved
            @Override
            public void componentMoved(ComponentEvent e) {

                System.out.println("Panel Moved");
            }

            // Executes when the panel becomes visible
            @Override
            public void componentShown(ComponentEvent e) {

                System.out.println("Panel Shown");
            }

            // Executes when the panel becomes hidden
            @Override
            public void componentHidden(ComponentEvent e) {

                System.out.println("Panel Hidden");
            }
        });

        // Button action to hide or show the panel
        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                // Change panel visibility
                panel.setVisible(!panel.isVisible());

                // Update button text
                if (panel.isVisible()) {

                    button.setText("Hide Panel");

                } else {

                    button.setText("Show Panel");
                }
            }
        });

        // Add components to frame
        frame.setLayout(new BorderLayout());

        frame.add(panel, BorderLayout.CENTER);
        frame.add(button, BorderLayout.SOUTH);
        frame.add(label, BorderLayout.NORTH);

        frame.setSize(450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}