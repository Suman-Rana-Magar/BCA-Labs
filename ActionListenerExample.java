import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class ActionListenerExample{
    public static void main(String[] args){
        JFrame frame = new JFrame("Action Listener Example");
        JButton button=new JButton("Click Me");
        JLabel label=new JLabel("Click the button");
        button.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                label.setText("Welcome to button text");
            }
        });
        frame.setLayout(new FlowLayout());
        frame.add(button);
        frame.add(label);
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}