package hospital.management;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {

    JTable table;


    Room() {

        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,540);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        //Image
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icons/room.png"));
        Image image = imageIcon.getImage().getScaledInstance(200,280,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(600,200,200,200);
        panel.add(label);

        //Table
        table = new JTable();
        table.setBounds(10,40,500,400);
        table.setBackground(new Color(90,156,163));
        panel.add(table);

        //Fetching room details from db
        try {
            //Connection
            conn c = new conn();

            //fetching room details
            String q = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e){
            e.printStackTrace();

        }

        JLabel labelRoom = new JLabel("Room No");
        labelRoom.setBounds(12,15,80,15);
        labelRoom.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(labelRoom);

        JLabel labelAvailability = new JLabel("Availability");
        labelAvailability.setBounds(140,15,80,15);
        labelAvailability.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(labelAvailability);

        JLabel labelPrice = new JLabel("Price");
        labelPrice.setBounds(270,15,80,15);
        labelPrice.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(labelPrice);

        JLabel labelBedType = new JLabel("Bed Type");
        labelBedType.setBounds(400,15,80,15);
        labelBedType.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(labelBedType);

        //Back Button
        JButton back = new JButton("BACK");
        back.setBounds(200,450,120,30);
        back.setBackground(new Color(3,45,48));
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        //basic framing
        setSize(900,550);
        setLayout(null);
        setLocation(250,150);
        setUndecorated(true);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Room();
    }
}
