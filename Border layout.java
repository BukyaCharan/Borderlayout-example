import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BorderLayoutExample {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("BorderLayout Example");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Make frame closable

       
        frame.setLayout(new BorderLayout());

       
        JButton northButton = new JButton("North");
        JButton southButton = new JButton("South");
        JButton eastButton = new JButton("East");
        JButton westButton = new JButton("West");
        JButton centerButton = new JButton("Center");

       
        northButton.addActionListener(e -> System.out.println("North button clicked"));
        southButton.addActionListener(e -> System.out.println("South button clicked"));
        eastButton.addActionListener(e -> System.out.println("East button clicked"));
        westButton.addActionListener(e -> System.out.println("West button clicked"));
        centerButton.addActionListener(e -> System.out.println("Center button clicked"));

     
        frame.add(northButton, BorderLayout.NORTH);
        frame.add(southButton, BorderLayout.SOUTH);
        frame.add(eastButton, BorderLayout.EAST);
        frame.add(westButton, BorderLayout.WEST);
        frame.add(centerButton, BorderLayout.CENTER);

       
        frame.setVisible(true);
    }
}
