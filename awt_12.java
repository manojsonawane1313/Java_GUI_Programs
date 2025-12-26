import java.awt.*;
import javax.swing.*;

public class awt_12 {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout()); // Set GridBagLayout as the layout manager

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Set padding between components

        // Create buttons with labels
        JButton b1 = new JButton("Button 1");
        JButton b2 = new JButton("Button 2");
        JButton b3 = new JButton("Button 3");
        JButton b4 = new JButton("Button 4");
        JButton b5 = new JButton("Button 5");
   

        
        gbc.gridx=1;
        gbc.gridy=0;
        frame.add(b1,gbc);
        


        gbc.gridx=2;
        gbc.gridy=0;
        frame.add(b2,gbc);

        gbc.gridx=0;
        gbc.gridy=0;
        frame.add(b3,gbc);

        gbc.gridx=0;
        gbc.gridy=1;
        frame.add(b4,gbc);

        gbc.gridx=1;
        gbc.gridy=1;
        frame.add(b5,gbc);

   





        frame.setVisible(true);
    }
}
