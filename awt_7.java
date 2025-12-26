import javax.swing.*;
import java.awt.event.*;

public class awt_7 {
    public static void main(String[] args) {
        JFrame f = new JFrame("Frame");
        JLabel l = new JLabel("Press any key");

        // Make the label focusable and request focus for it
        l.setFocusable(true);
        l.requestFocusInWindow();

        // Implement the KeyListener interface
        l.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                l.setText("Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
            }

            @Override
            public void keyReleased(KeyEvent e) {
                l.setText("Key Released: " + KeyEvent.getKeyText(e.getKeyCode()));
            }

            @Override
            public void keyTyped(KeyEvent e) {
                // This method is called when a key is typed (pressed and released)
            }
        });

        f.add(l);
        f.setSize(800, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
