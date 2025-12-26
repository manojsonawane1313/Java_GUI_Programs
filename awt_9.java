import java.awt.event.*;
import javax.swing.*;

public class awt_9 {
    public static void main(String[] args) {
        // Create a new JFrame (window)
        JFrame frame = new JFrame("WindowListener Example");

        // Create a JLabel to display messages
        JLabel label = new JLabel("Window is active", SwingConstants.CENTER);

        // Implementing the WindowListener interface
        frame.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {
                label.setText("Window Opened");
            }

            @Override
            public void windowClosing(WindowEvent e) {
                label.setText("Window Closing");
            }

            @Override
            public void windowClosed(WindowEvent e) {
                label.setText("Window Closed");
            }

            @Override
            public void windowIconified(WindowEvent e) {
                label.setText("Window Minimized");
            }

            @Override
            public void windowDeiconified(WindowEvent e) {
                label.setText("Window Restored");
            }

            @Override
            public void windowActivated(WindowEvent e) {
                label.setText("Window Activated");
            }

            @Override
            public void windowDeactivated(WindowEvent e) {
                label.setText("Window Deactivated");
            }
        });

        // Add the label to the frame
        frame.add(label);

        // Set up the frame
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Ensures the app exits when the frame is closed
        frame.setVisible(true);
    }
}
