import javax.swing.*;
import java.awt.event.*;

public class awt_11 {
    public static void main(String[] args) {
        // Create a new JFrame (window)
        JFrame frame = new JFrame("FocusListener Example");

        // Create two JTextFields
        JTextField textField1 = new JTextField("Text Field 1");
        JTextField textField2 = new JTextField("Text Field 2");

        // Create a JLabel to display focus messages
        JLabel label = new JLabel("Focus Status", SwingConstants.CENTER);

        // Add FocusListener to textField1
        textField1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                label.setText("Text Field 1 has focus");
            }

            @Override
            public void focusLost(FocusEvent e) {
                label.setText("Text Field 1 lost focus");
            }
        });

        // Add FocusListener to textField2
        textField2.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                label.setText("Text Field 2 has focus");
            }

            @Override
            public void focusLost(FocusEvent e) {
                label.setText("Text Field 2 lost focus");
            }
        });

        // Set up the frame layout
        frame.setLayout(new java.awt.GridLayout(3, 1));
        frame.add(textField1);
        frame.add(textField2);
        frame.add(label);

        // Set up the frame
        frame.setSize(400, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Ensure the app exits when the frame is closed
        frame.setVisible(true);
    }
}
