import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class awt_4 {
    public static void main(String[] args) {
        // Ensure GUI creation is done on the EDT
        SwingUtilities.invokeLater(() -> {
            // Create a new JFrame
            JFrame frame = new JFrame("ActionListener Example");

            // Create a JButton
            JButton button = new JButton("Click Me");
            button.setBounds(100, 30, 100, 30);

            // Create a JLabel to display the message
            JLabel label = new JLabel("Message will appear here");
            label.setBounds(50, 80, 200, 30);

            // Add an ActionListener to the button
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    label.setText("Button was clicked!");
                }
            });

            // Add components to the frame
            frame.add(button);
            frame.add(label);

            // Frame setup
            frame.setLayout(null);
            frame.setSize(300, 150);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
