package bank.management.system;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;
import java.awt.*;

//In Java, a package is a folder (namespace) that is used to group related classes and interfaces together.
public class Login extends JFrame implements ActionListener {
    JLabel label1,label2,label3;  //it is used to show text,images on JFrame

    JTextField textField2;

    JPasswordField passwordField3;

    JButton button1,button2,button3;

    Login(){
        super("Bank Management System"); // hamareJFrame open hone ke baad uper ye title dikhega
                                             // ise hamesha sabase uper hilikhana hai
        // import bank image
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2= i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3); // image ko jframe me lekaer aane ke liye
        image.setBounds(350,10,100,100);
        add(image);  // JLabel wala image add kiya hai "JLabel image=new JLabel(i3);"

        //import card image
        ImageIcon ii1= new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2 =ii1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel iimage=new JLabel(ii3);
        iimage.setBounds(630,350,100,100);
        add(iimage);



        // label banana hai
        label1=new JLabel("Welcome to ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("KeshavKolekar",Font.BOLD,38));
        label1.setBounds(250,120,450,40);
        add(label1);

        //label for card
        label2=new JLabel("Card No :");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Ralway",Font.BOLD,28));
        label2.setBounds(150,190,375,30);
        add(label2);

        textField2=new JTextField(15);
        textField2.setBounds(325,190,230,30);
        textField2.setFont(new Font("Arial",Font.BOLD,14));
        add(textField2);

        // label for PIN number
        label3=new JLabel("PIN :");
        label3.setForeground(Color.WHITE); // font ka color
        label3.setFont(new Font("Ralway",Font.BOLD,28));
        label3.setBounds(150,230,375,30);
        add(label3);

        passwordField3=new JPasswordField(15);
        passwordField3.setBounds(325,230,230,30);
        passwordField3.setFont(new Font("Arial",Font.BOLD,14));
        add(passwordField3);

        //SignIN  button
        button1=new JButton("SIGN IN");
        button1.setFont(new Font("Arial",Font.BOLD,14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(325,300,100,30);
        button1.addActionListener(this);
        add(button1);

        //Clear Button
        button2=new JButton("CLEAR");
        button2.setFont(new Font("Arial",Font.BOLD,14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(455,300,100,30);
        button2.addActionListener(this);
        add(button2);

        //for SIGN UP button
        button3=new JButton("SIGN UP");
        button3.setFont(new Font("Arial",Font.BOLD,14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(325,350,230,30);
        button3.addActionListener(this);
        add(button3);



        // background me image lena hai
        ImageIcon iii1= new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2=iii1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iii3=new ImageIcon(iii2);
        JLabel iiimage =new JLabel(iii3);
        iiimage.setBounds(0,0,850,480);
        add(iiimage);


        setLayout(null);  // default border layout hota hai but hame hamare according cahiye
        setSize(850,480 ); // jframe ak size
        setLocation(450,200); // x=right se kitan , y=upper se kitana(Open hote waqt centre se hona cahiye)
        setVisible(true);  // JFrame ki visibility bidefault invisible hoti hai isiliye hame use visible karana hoga


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if (e.getSource() == button1){

            }else if (e.getSource() == button2){
                textField2.setText("");
                passwordField3.setText("");

            }else if(e.getSource() == button3){

            }else {

            }

        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();

    }

}
