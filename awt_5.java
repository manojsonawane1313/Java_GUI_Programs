import java.awt.event.*;
import javax.swing.*;

public class awt_5{
  public static void main(String[] args){
    JFrame f=new JFrame("frame");

    JCheckBox a=new JCheckBox("one");
    a.setBounds(3,1,93,33);

    JCheckBox b=new JCheckBox("two");
    b.setBounds(3,30,93,33);

    JCheckBox c=new JCheckBox("three");
    c.setBounds(3,60,93,33);

    JCheckBox d=new JCheckBox("four");
    d.setBounds(3,90,93,33);

    
  
    JLabel l=new JLabel("wait");
    l.setBounds(90,20,300,80);

    ItemListener event =new ItemListener(){
      public void itemStateChanged(ItemEvent e){
        StringBuilder str=new StringBuilder("selected options: ");
        if(a.isSelected()){
        str.append("one ");
        }
        if(b.isSelected()){
          str.append("two ");
        }
        if(c.isSelected()){
          str.append("three ");
        }
        if(d.isSelected()){
          str.append("four ");
        }
        // l.setText(str.toString());
      }
    };

    a.addItemListener(event);
    b.addItemListener(event);
    c.addItemListener(event);
    d.addItemListener(event);
  
   


    f.add(a);
    f.add(b);
    f.add(c);
    f.add(d);
    f.add(l);

    
    f.setSize(800,400);
    f.setVisible(true);
  }
}