package hospital.management;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {

    Department() {

        JPanel panel = new JPanel();
        panel.setBounds(5,5,690,490);
        panel.setLayout(null);
        panel.setBackground(new Color(90,156,163));
        add(panel);

        //Creating Table
        JTable table = new JTable();
        table.setBounds(10,40,700,350);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);

        try {

            conn c = new conn();
            String q = "select * from department";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception E) {
            E.printStackTrace();
        }


        JLabel department = new JLabel("Department");
        department.setBounds(145,11,105,20);
        department.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(department);

        JLabel phone = new JLabel("Phone No");
        phone.setBounds(431,11,105,20);
        phone.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(phone);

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
        setSize(700,500);
        setLayout(null);
        setLocation(350,150);
        setUndecorated(true);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Department();
    }
}
