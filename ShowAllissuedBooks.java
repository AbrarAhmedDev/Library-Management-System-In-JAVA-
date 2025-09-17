package Graphical_User_Interface;

import java.awt.Color;
import java.awt.Font;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import DAO_Package.IssuedBookDAO;
import Model.IssuedBook;

public class ShowAllissuedBooks extends JPanel {

    private static final long serialVersionUID = 1L;

    public ShowAllissuedBooks(MainFrame mainframe) {
        setLayout(null);

        BackgroundImage img = new BackgroundImage("Background.jpg");
        img.setBounds(0, 0, 1500, 770);
        add(img);

        JLabel jltag = new JLabel("All Issued Books", SwingConstants.CENTER);
        jltag.setFont(new Font("Arial", Font.BOLD, 30));
        jltag.setBounds(360, 100, 700, 60);
        jltag.setForeground(Color.white);
        jltag.setOpaque(true);
        jltag.setBackground(new Color(50, 50, 50, 180));
        img.add(jltag);

        JButton back = new JButton("Back");
        back.setFont(new Font("Arial", Font.BOLD, 20));
        back.setBounds(100, 70, 150, 40);
        back.setBackground(new Color(135, 206, 235, 220));
        back.setForeground(Color.BLACK);
        back.setFocusPainted(false);
        img.add(back);

        back.addActionListener(e -> mainframe.showPanel("Home"));

        // Table columns
        String[] columnNames = { "Issue ID", "Student ID", "Book ID", "Issue Date", "Due Date" };

        // Fetch data from DAO
        IssuedBookDAO dao = new IssuedBookDAO();
        List<IssuedBook> bookList = dao.getAllIssuedBooks();

        // Convert list to table data
        String[][] data = new String[bookList.size()][5];
        for (int i = 0; i < bookList.size(); i++) {
            IssuedBook book = bookList.get(i);
            data[i][0] = String.valueOf(book.getIssueId());
            data[i][1] = String.valueOf(book.getStudentId());
            data[i][2] = String.valueOf(book.getBookId());
            data[i][3] = book.getIssueDate().toString();
            data[i][4] = book.getDueDate().toString();
        }

        // JTable and JScrollPane
        JTable table = new JTable(new DefaultTableModel(data, columnNames));
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(150, 230, 1200, 400);
        img.add(scrollPane);
    }
}
