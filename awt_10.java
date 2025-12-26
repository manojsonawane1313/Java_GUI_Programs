import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class awt_10 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("demo program");
        JScrollBar scrollbar = new JScrollBar(Scrollbar.HORIZONTAL, 10, 1, 0, 100);

        JLabel label = new JLabel("value is", SwingConstants.CENTER);

        scrollbar.addAdjustmentListener(new AdjustmentListener() {
            public void adjustmentValueChanged(AdjustmentEvent e) {
                label.setText("the value is" + e.getValue());
            }
        });

        frame.add(scrollbar, BorderLayout.SOUTH);
        frame.add(label);
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }
}