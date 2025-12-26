import java.awt.*;   
import javax.swing.*;

 class Awt extends JFrame
{
    JLabel l1, l2, l3, l4, l5;

    public Awt(){
        FlowLayout layout = new FlowLayout(FlowLayout.RIGHT);
        this.setLayout(layout);
        l1 = new JLabel("label 1");
        l2 = new JLabel("label 2");
        l3 = new JLabel("label 3");
        l4 = new JLabel("label 4");
        l5 = new JLabel("label 5");
        this.add(l1);
        this.add(l2);
        this.add(l3);
        this.add(l4);
        this.add(l5);
    }    
}

class awt_1 {
    public static void main(String[] args) {
        Awt f = new Awt();
        f.setTitle("Kamil Example of FlowLayout");
        f.setBounds(200, 100, 600, 400);
        f.setVisible(true);
    }
}
