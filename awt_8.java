import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class awt_8 {
    public static void main(String[] args) {
        // Create a new JFrame (window)
        JFrame frame = new JFrame("MouseListener Example");
        
        // Create a JLabel to display messages
        JLabel label = new JLabel("Interact with the mouse", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.PLAIN, 24));
        
        // Add a MouseListener to the label
        label.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                label.setText("Mouse Clicked at (" + e.getX() + ", " + e.getY() + ")");
            }

            @Override
            public void mousePressed(MouseEvent e) {
                label.setText("Mouse Pressed");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                label.setText("Mouse Released");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                label.setText("Mouse Entered");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                label.setText("Mouse Exited");
            }
        });

        // Add the label to the frame
        frame.add(label);
        
        // Set up the frame
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
