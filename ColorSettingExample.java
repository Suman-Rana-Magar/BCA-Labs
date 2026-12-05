import javax.swing.*;
import java.awt.*;
public class ColorSettingExample{
    public static void main(String[] args){
        JFrame frame = new JFrame("Foreground and Background Color Example");
        JPanel panel = new JPanel();
        panel.setBackground(new Color(235, 245, 255,0));
        JLabel label = new JLabel("Colorful Text");
        label.setForeground(new Color(20, 70, 140));
        JButton button = new JButton("Continue");
        button.setBackground(new Color(40, 130, 80,100));
        button.setForeground(Color.WHITE);
        panel.add(label);
        panel.add(button);
        frame.add(panel);
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);       
    }
}