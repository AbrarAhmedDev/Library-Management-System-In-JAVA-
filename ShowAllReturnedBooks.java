package Graphical_User_Interface;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import DAO_Package.ReturnedBookDAO;
import Model.ReturnedBook;

public class ShowAllReturnedBooks extends JPanel {

    private static final long serialVersionUID = 1L;
    JLabel jltag, jlreturnedid, jlissuedid, jlstudentname, jltitle, jlduedate, jlfine;
    JButton back;

    public ShowAllReturnedBooks(MainFrame mainframe) {
        setLayout(null);
        BackgroundImage img = new BackgroundImage("Background.jpg");
        img.setBounds(0, 0, 1500, 770);
        add(img);

        jltag = new JLabel("All Returned Books", SwingConstants.CENTER);
        jltag.setFont(new Font("Arial", Font.BOLD, 30));
        jltag.setBounds(360, 100, 700, 60);
        jltag.setForeground(Color.white);
        jltag.setOpaque(true);
        jltag.setBackground(new Color(50, 50, 50, 180));
        img.add(jltag);

        jlreturnedid = new JLabel("Return ID", SwingConstants.CENTER);
        jlreturnedid.setFont(new Font("Arial", Font.BOLD, 20));
        jlreturnedid.setBounds(170, 170, 150, 40);
        jlreturnedid.setForeground(Color.white);
        jlreturnedid.setOpaque(true);
        jlreturnedid.setBackground(new Color(50, 50, 50, 180));
        img.add(jlreturnedid);

        jlissuedid = new JLabel("Issue ID", SwingConstants.CENTER);
        jlissuedid.setFont(new Font("Arial", Font.BOLD, 20));
        jlissuedid.setBounds(320, 170, 150, 40);
        jlissuedid.setForeground(Color.white);
        jlissuedid.setOpaque(true);
        jlissuedid.setBackground(new Color(50, 50, 50, 180));
        img.add(jlissuedid);

        jlstudentname = new JLabel("Student Name", SwingConstants.CENTER);
        jlstudentname.setFont(new Font("Arial", Font.BOLD, 20));
        jlstudentname.setBounds(470, 170, 250, 40);
        jlstudentname.setForeground(Color.white);
        jlstudentname.setOpaque(true);
        jlstudentname.setBackground(new Color(50, 50, 50, 180));
        img.add(jlstudentname);

        jltitle = new JLabel("Book Title", SwingConstants.CENTER);
        jltitle.setFont(new Font("Arial", Font.BOLD, 20));
        jltitle.setBounds(720, 170, 200, 40);
        jltitle.setForeground(Color.white);
        jltitle.setOpaque(true);
        jltitle.setBackground(new Color(50, 50, 50, 180));
        img.add(jltitle);

        jlduedate = new JLabel("Return Date", SwingConstants.CENTER);
        jlduedate.setFont(new Font("Arial", Font.BOLD, 20));
        jlduedate.setBounds(920, 170, 200, 40);
        jlduedate.setForeground(Color.white);
        jlduedate.setOpaque(true);
        jlduedate.setBackground(new Color(50, 50, 50, 180));
        img.add(jlduedate);

        jlfine = new JLabel("Fine Amount", SwingConstants.CENTER);
        jlfine.setFont(new Font("Arial", Font.BOLD, 20));
        jlfine.setBounds(1120, 170, 200, 40);
        jlfine.setForeground(Color.white);
        jlfine.setOpaque(true);
        jlfine.setBackground(new Color(50, 50, 50, 180));
        img.add(jlfine);

        back = new JButton("Back");
        back.setFont(new Font("Arial", Font.BOLD, 20));
        back.setBounds(100, 70, 150, 40);
        back.setBackground(new Color(135, 206, 235, 220));
        back.setForeground(Color.BLACK);
        back.setFocusPainted(false);
        img.add(back);

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainframe.showPanel("Home");
            }
        });

        // Table setup
        String[] columns = { "Return ID", "Issue ID", "Student Name", "Book Title", "Return Date", "Fine Amount" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(30);

        // Load data from DAO
        ReturnedBookDAO dao = new ReturnedBookDAO();
        List<ReturnedBook> returnedBooks = dao.getAllReturnedBooks();
        for (ReturnedBook rb : returnedBooks) {
            Object[] row = {
                rb.getReturnId(),
                rb.getIssueId(),
                rb.getStudentName(),
                rb.getBookTitle(),
                rb.getReturnDate(),
                rb.getFineAmount()
            };
            model.addRow(row);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(170, 220, 1150, 450);
        img.add(scrollPane);
    }
}
