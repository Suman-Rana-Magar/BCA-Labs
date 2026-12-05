import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ItemListenerExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("ItemListener Example");

        // Create a checkbox
        JCheckBox checkBox = new JCheckBox("I Like Java");

        // Label to display selection status
        JLabel label = new JLabel("Checkbox is not selected");

        // Register ItemListener
        checkBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                // Check whether the checkbox is selected
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    label.setText("You selected the checkbox!");
                } else {
                    label.setText("You deselected the checkbox!");
                }
            }
        });

        frame.setLayout(new FlowLayout());

        frame.add(checkBox);
        frame.add(label);

        frame.setSize(350, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
