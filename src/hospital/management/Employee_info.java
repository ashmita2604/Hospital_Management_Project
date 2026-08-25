package hospital.management;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {

    Employee_info() {

        JPanel panel = new JPanel();
        panel.setBounds(5,5,990,540);
        panel.setBackground(new Color(109,164,170));
        panel.setLayout(null);
        add(panel);

        //Creating Table
        JTable table = new JTable();
        table.setBounds(10,40,980,450);
        table.setBackground(new Color(109,164,170));
//        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);

        try {

            conn c = new conn();
            String q = "select * from employee_info";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {
            e.printStackTrace();
        }

        //Headings
        JLabel name = new JLabel("Name");
        name.setBounds(41,11,70,20);
        name.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(name);

        JLabel age = new JLabel("Age");
        age.setBounds(230,11,70,20);
        age.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(age);

        JLabel phone_no = new JLabel("Phone Number");
        phone_no.setBounds(370,11,150,20);
        phone_no.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(phone_no);

        JLabel salary = new JLabel("Salary");
        salary.setBounds(580,11,70,20);
        salary.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(salary);

        JLabel gmail = new JLabel("Gmail");
        gmail.setBounds(700,11,70,20);
        gmail.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(gmail);

        JLabel aadhaar_number = new JLabel("Aadhaar Number");
        aadhaar_number.setBounds(850,11,150,20);
        aadhaar_number.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(aadhaar_number);

        JButton back = new JButton("Back");
        back.setBounds(480,410,130,30);
        back.setBackground(new Color(3,45,48));
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        //basics
        setSize(1000, 550);
        setLayout(null);
        setLocation(280,150);
        setUndecorated(true);
        setVisible(true);
    }


    public static void main(String[] args) {
        new Employee_info();
    }
}
