import javax.swing.*;
import java.awt.*;

public class ImageAndText{
    public static void main(String[] args){
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Profile");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            java.net.URL url=ImageAndText.class.getResource("favicon.png");
            System.out.println("Image URL"+url);
            JLabel picture;
            if(url !=null){
                picture = new JLabel(new ImageIcon(url));
            }else{
                picture = new JLabel("Image not found");
            }
            JLabel name = new JLabel("Suman Rana");
            name.setFont(new Font("SansSerif", Font.BOLD, 22));

            JPanel panel = new JPanel(new BorderLayout(12, 12));
            panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            panel.add(picture, BorderLayout.WEST);
            panel.add(name, BorderLayout.CENTER);

            frame.setContentPane(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}