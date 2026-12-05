// package GUI.event;

import javax.swing.*;
import java.awt.event.*;

public class WindowListenerExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("WindowListener Example");

        // Register WindowListener with JFrame
        frame.addWindowListener(new WindowListener() {

            // Executes when the window is opened for the first time
            @Override
            public void windowOpened(WindowEvent e) {

                System.out.println("Window Opened");
            }

            // Executes when the user attempts to close the window
            @Override
            public void windowClosing(WindowEvent e) {

                System.out.println("Window Closing");

                // Close the window
                frame.dispose();
            }

            // Executes after the window has been closed
            @Override
            public void windowClosed(WindowEvent e) {

                System.out.println("Window Closed");
            }

            // Executes when the window becomes active
            @Override
            public void windowActivated(WindowEvent e) {

                System.out.println("Window Activated");
            }

            // Executes when the window becomes inactive
            @Override
            public void windowDeactivated(WindowEvent e) {

                System.out.println("Window Deactivated");
            }

            // Executes when the window is minimized
            @Override
            public void windowIconified(WindowEvent e) {

                System.out.println("Window Minimized");
            }

            // Executes when the minimized window is restored
            @Override
            public void windowDeiconified(WindowEvent e) {

                System.out.println("Window Restored");
            }
        });

        frame.setSize(400, 250);

        // Do not automatically exit before our listener handles closing
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}