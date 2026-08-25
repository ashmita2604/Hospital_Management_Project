package hospital.management;

import com.mysql.cj.exceptions.CJOperationNotSupportedException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    //Global Declaration (user input)
    JTextField textField;

    JPasswordField jPasswordField;

    JButton b1, b2;

    Login(){

        //Username
        JLabel namelabel = new JLabel("Username");
        namelabel.setBounds(40,20,100,30);
        namelabel.setFont(new Font("Tahoma", Font.BOLD,16));
        namelabel.setForeground(Color.BLACK);
        add(namelabel);


        //Password
        JLabel password = new JLabel("Password");
        password.setBounds(40,70,100,30);
        password.setFont(new Font("Tahoma", Font.BOLD,16));
        password.setForeground(Color.BLACK);
        add(password);



        //Textfield (input)
        textField = new JTextField();
        textField.setBounds(150,20,150,30);
        textField.setFont(new Font("Tahoma", Font.PLAIN,15));
        textField.setBackground(new Color(255,179,0));
        add(textField);


        //Password field input
        jPasswordField = new JPasswordField();
        jPasswordField.setBounds(150,70,150,30);
        jPasswordField.setFont(new Font("Tahoma", Font.PLAIN,15));
        jPasswordField.setBackground(new Color(255,179,0));
        add(jPasswordField);


        //Icon
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icons/login.png"));
        Image i1 = imageIcon.getImage().getScaledInstance(500,500,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i1);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(320,-30,400,300);
        add(label);


        //Login Button
        b1 = new JButton("Login");
        b1.setBounds(40,140,120,30);
        b1.setFont(new Font("Serif", Font.BOLD,15));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);


        //Cancel Button
        b2 = new JButton("Cancel");
        b2.setBounds(180,140,120,30);
        b2.setFont(new Font("Serif", Font.BOLD,15));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);



        //always at bottom
        getContentPane().setBackground(new Color(109,164,170));
        setSize(750,300);
        setLocation(350,250);
        setLayout(null);
        setVisible(true);

    }




    @Override
    public void actionPerformed(ActionEvent e) {

        //Login button pressed
        if (e.getSource() == b1) {
            try{
                conn c = new conn();

                //store user inputs
                String user = textField.getText();
                String pass = jPasswordField.getText();

                //database query
                String q = "select * from login where id = '"+user+"' and pw = '"+pass+"'";

                //run and store
                ResultSet resultSet = c.statement.executeQuery(q);

                //if input and database matched
                if(resultSet.next()){
                    new Reception();        //open Reception
                    setVisible(false);
                }

                //if not matched show 'invalid'
                else{
                    JOptionPane.showMessageDialog(null,"Invalid");
                }



            } catch (Exception E){
                E.printStackTrace();
            }


        }

        //Cancel button pressed
        else {
            System.exit(10);
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}
