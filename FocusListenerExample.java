// package GUI.event;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FocusListenerExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("FocusListener Example");

        JTextField nameField = new JTextField(15);
        JTextField emailField = new JTextField(15);

        JLabel nameLabel = new JLabel("Name:");
        JLabel emailLabel = new JLabel("Email:");

        JLabel statusLabel = new JLabel(
            "Click inside a text field"
        );

        // Allow the JFrame to receive keyboard focus
        frame.setFocusable(true);

        // FocusListener for Name field
        nameField.addFocusListener(new FocusListener() {

            @Override
            public void focusGained(FocusEvent e) {

                statusLabel.setText("Name field gained focus");
            }

            @Override
            public void focusLost(FocusEvent e) {

                statusLabel.setText("Name field lost focus");
            }
        });

        // FocusListener for Email field
        emailField.addFocusListener(new FocusListener() {

            @Override
            public void focusGained(FocusEvent e) {

                statusLabel.setText("Email field gained focus");
            }

            @Override
            public void focusLost(FocusEvent e) {

                statusLabel.setText("Email field lost focus");
            }
        });

        // Detect clicks on the empty area of JFrame
        frame.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                // Transfer keyboard focus to JFrame
                frame.requestFocusInWindow();
            }
        });

        frame.setLayout(new FlowLayout());

        frame.add(nameLabel);
        frame.add(nameField);

        frame.add(emailLabel);
        frame.add(emailField);

        frame.add(statusLabel);

        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Initially give focus to the JFrame
        SwingUtilities.invokeLater(() ->
            frame.requestFocusInWindow()
        );
    }
}