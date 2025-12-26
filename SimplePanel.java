import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimplePanel {

    public static void main(String[] args) {
        // Create a new frame (window)
        JFrame frame = new JFrame("Simple Panel Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        // Create a panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1));  // 3 rows, 1 column layout

        // Create a label and add it to the panel
        JLabel label = new JLabel("Enter your name:");
        panel.add(label);

        // Create a text field and add it to the panel
        JTextField textField = new JTextField(20);
        panel.add(textField);

        // Create a button and add it to the panel
        JButton button = new JButton("Submit");
        panel.add(button);

        // Add action listener to the button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Display a message dialog with the text entered in the text field
                JOptionPane.showMessageDialog(frame, "Hello, " + textField.getText() + "!");
            }
        });

        // Add the panel to the frame
        frame.add(panel);

        // Make the frame visible
        frame.setVisible(true);
    }
}
