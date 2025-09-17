package Graphical_User_Interface;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import DAO_Package.AllStudentDAO;
import Model.showAllModel;

public class ShowAllStudents extends JPanel {
    private static final long serialVersionUID = 1L;
    JLabel jltag, jlstudentid, jlname, jlemail, jlphone;
    JButton back, showStudents;
    JTable table;
    JScrollPane scrollPane;

    public ShowAllStudents(MainFrame mainframe) {
        setLayout(null);
        BackgroundImage img = new BackgroundImage("Background.jpg");
        img.setBounds(0, 0, 1500, 770);
        add(img);

        jltag = new JLabel("All Students", SwingConstants.CENTER);
        jltag.setFont(new Font("Arial", Font.BOLD, 30));
        jltag.setBounds(360, 100, 700, 60);
        jltag.setForeground(Color.white);
        jltag.setOpaque(true);
        jltag.setBackground(new Color(50, 50, 50, 180));
        img.add(jltag);

        back = new JButton("Back");
        back.setFont(new Font("Arial", Font.BOLD, 20));
        back.setBounds(100, 70, 200, 40);
        back.setBackground(new Color(135, 206, 235, 220));
        back.setForeground(Color.BLACK);
        back.setFocusPainted(false);
        img.add(back);

        showStudents = new JButton("Show All Students");
        showStudents.setFont(new Font("Arial", Font.BOLD, 20));
        showStudents.setBounds(550,650,250, 40);
        showStudents.setBackground(new Color(135, 206, 235, 220));
        showStudents.setForeground(Color.BLACK);
        showStudents.setFocusPainted(false);
        img.add(showStudents);

        // Table setup
        table = new JTable();
        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(25);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 230, 1300, 400);
        img.add(scrollPane);

        // Back button logic
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainframe.showPanel("Home");
            }
        });

        // Show Students logic
        showStudents.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                populateTable();
            }
        });
    }

    private void populateTable() {
        AllStudentDAO dao = new AllStudentDAO();
        List<showAllModel> students = dao.getAllStudents();

        String[] columnNames = {"Student ID", "Name", "Email", "Phone", "Registered At"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (showAllModel s : students) {
            Object[] row = {
                s.getStudentId(),
                s.getName(),
                s.getEmail(),
                s.getPhone(),
                s.getRegisteredAt() != null ? s.getRegisteredAt().toString() : "N/A"
            };
            model.addRow(row);
        }

        table.setModel(model);
    }
}
