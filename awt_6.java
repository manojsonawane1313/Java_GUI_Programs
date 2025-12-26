import java.awt.*;
import javax.swing.*;

public class awt_6{
    public static void main(String[] args){
        JFrame frame=new JFrame("this is a demo program:");
        
      JButton b1=new JButton("button1");
      JButton b2=new JButton("button2");
      JButton b3=new JButton("button3");
      JButton b4=new JButton("button4");
      JButton b5=new JButton("button5");
     
      
      frame.add(b1,BorderLayout.EAST);
      frame.add(b2,BorderLayout.WEST);
      frame.add(b3,BorderLayout.SOUTH);
      frame.add(b4,BorderLayout.NORTH);
      frame.add(b5,BorderLayout.CENTER);








        frame.setSize(300,200);
        frame.setVisible(true);
    }
}