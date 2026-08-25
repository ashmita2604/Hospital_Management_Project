package hospital.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class New_Patient extends JFrame implements ActionListener {

    //Global Declaration of id's
    JComboBox comboBox;     //Drop-down using string values

    JTextField textFieldNumber, textName, textFieldDisease, textFieldDeposit;

    JRadioButton r1, r2;        //Gender radio-button

    Choice c1;      //Drop-down using db values

    JLabel date;

    JButton b1, b2;


    New_Patient() {

        JPanel panel = new JPanel();
        panel.setBounds(5,5,840,540);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        //Patient Image
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icons/patient.png"));
        Image image = imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(550, 150,200,200);
        panel.add(label);

        //Heading
        JLabel labelHead = new JLabel("NEW PATIENT FORM");
        labelHead.setBounds(118,11,260,53);
        labelHead.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(labelHead);

        //ID
        JLabel labelID = new JLabel("ID :");
        labelID.setBounds(35,76,200,14);
        labelID.setFont(new Font("Tahoma",Font.BOLD,14));
        labelID.setForeground(Color.WHITE);
        panel.add(labelID);

        //ID Drop-down box
        comboBox = new JComboBox(new String[] {"Aadhaar Card","Voter Id","Driving License"});    //JComboBox already globally declared
        comboBox.setBounds(271,73,150,20);
        comboBox.setBackground(new Color(3,45,48));
        comboBox.setForeground(Color.WHITE);
        comboBox.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(comboBox);

        //Number
        JLabel labelNumber = new JLabel("Number :");
        labelNumber.setBounds(35,111,200,14);
        labelNumber.setFont(new Font("Tahoma",Font.BOLD,14));
        labelNumber.setForeground(Color.WHITE);
        panel.add(labelNumber);

        //Number TextField
        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(271,111,150,20);
        panel.add(textFieldNumber);

        //Name
        JLabel labelName = new JLabel("Name :");
        labelName.setBounds(35,151,200,14);
        labelName.setFont(new Font("Tahoma",Font.BOLD,14));
        labelName.setForeground(Color.WHITE);
        panel.add(labelName);

        //Name TextField
        textName = new JTextField();
        textName.setBounds(271,151,150,20);
        panel.add(textName);

        //Gender
        JLabel labelGender = new JLabel("Gender :");
        labelGender.setBounds(35,191,200,14);
        labelGender.setFont(new Font("Tahoma",Font.BOLD,14));
        labelGender.setForeground(Color.WHITE);
        panel.add(labelGender);

        //Male Female Radio-buttons
        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Tahoma",Font.BOLD,14));
        r1.setForeground(Color.white);
        r1.setBackground(new Color(109,164,170));
        r1.setBounds(271,191,80,15);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Tahoma",Font.BOLD,14));
        r2.setForeground(Color.white);
        r2.setBackground(new Color(109,164,170));
        r2.setBounds(350,191,80,15);
        panel.add(r2);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        //Disease Name
        JLabel labelDisease = new JLabel("Disease :");
        labelDisease.setBounds(35,231,200,14);
        labelDisease.setFont(new Font("Tahoma",Font.BOLD,14));
        labelDisease.setForeground(Color.WHITE);
        panel.add(labelDisease);

        //Disease Name TextField
        textFieldDisease = new JTextField();
        textFieldDisease.setBounds(271,231,150,20);
        panel.add(textFieldDisease);

        //Room
        JLabel labelRoom = new JLabel("Room :");
        labelRoom.setBounds(35,274,200,14);
        labelRoom.setFont(new Font("Tahoma",Font.BOLD,14));
        labelRoom.setForeground(Color.WHITE);
        panel.add(labelRoom);

        //Room Choice
        c1 = new Choice();
        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from room where Availability = 'Available'");
            while (resultSet.next()) {
                c1.add(resultSet.getString("Room_No"));
            }


        } catch (Exception e) {
            e.printStackTrace();
        }

        c1.setBounds(271,274,150,20);
        c1.setFont(new Font("Tahoma",Font.BOLD,14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(3,45,48));
        panel.add(c1);

        //Date and Time
        JLabel labelDate = new JLabel("Date :");
        labelDate.setBounds(35,316,200,14);
        labelDate.setFont(new Font("Tahoma",Font.BOLD,14));
        labelDate.setForeground(Color.WHITE);
        panel.add(labelDate);

        //Fetch current Date and Time from System
        Date date1 = new Date();
        date = new JLabel(""+date1);
        date.setBounds(271,316,250,17);
        date.setForeground(Color.white);
        date.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(date);

        //Deposit
        JLabel labelDeposit = new JLabel("Deposit :");
        labelDeposit.setBounds(35,359,200,17);
        labelDeposit.setFont(new Font("Tahoma",Font.BOLD,14));
        labelDeposit.setForeground(Color.WHITE);
        panel.add(labelDeposit);

        //Deposit TextField
        textFieldDeposit = new JTextField();
        textFieldDeposit.setBounds(271,359,150,20);
        panel.add(textFieldDeposit);

        //Buttons
        b1  = new JButton("ADD");
        b1.setBounds(100,430,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(new Color(3,45,48));
        b1.addActionListener(this);
        panel.add(b1);

        b2  = new JButton("BACK");
        b2.setBounds(260,430,120,30);
        b2.setForeground(Color.WHITE);
        b2.setBackground(new Color(3,45,48));
        b2.addActionListener(this);
        panel.add(b2);


        //basic
        setSize(850, 550);
        setLayout(null);
        setLocation(300,150);
        setUndecorated(true);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        //ADD Button clicked
        if(e.getSource() == b1) {

            //Connection to db
            conn c = new conn();

            //Storing gender value in radioBtn
            String radioBtn = null;
            if(r1.isSelected()) {
                radioBtn = "Male";
            }
            else if (r2.isSelected()) {
                radioBtn = "Female";
            }

            //Storing Form Values
            String sId = (String) comboBox.getSelectedItem();
            String sNumber = textFieldNumber.getText();
            String sName = textName.getText();
            String sGender = radioBtn;
            String sDisease = textFieldDisease.getText();
            String sRoom = c1.getSelectedItem();
            String sDate = date.getText();
            String sDeposit = textFieldDeposit.getText();

            //Check for empty fields
            if (sNumber.trim().isEmpty() || sName.trim().isEmpty() || sDisease.trim().isEmpty() || sDeposit.trim().isEmpty() || sGender == null) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            }

            // Check if deposit is a valid number
            try {
                Integer.parseInt(sDeposit);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Deposit must be a number");
                return;
            }

            try {
                String q = "insert into patient_info values ('"+sId+"','"+sNumber+"','"+sName+"','"+sGender+"','"+sDisease+"','"+sRoom+"','"+sDate+"','"+sDeposit+"')";
                String q1 = "update room set Availability = 'Occupied' where Room_No = "+sRoom;
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);
                JOptionPane.showMessageDialog(null,"Added Successfully");
                setVisible(false);


            } catch (Exception E) {
                E.printStackTrace();
            }

        }

        //BACK Button clicked
        else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new New_Patient();
    }


}
