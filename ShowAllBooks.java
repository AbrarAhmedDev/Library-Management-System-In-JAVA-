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
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import DAO_Package.AllBooksDAO;

import Model.Book;

public class ShowAllBooks extends JPanel {

    private static final long serialVersionUID = 1L;
    JLabel jltag;
    JButton back;
    JTable table;
    DefaultTableModel tableModel;

    public ShowAllBooks(MainFrame mainframe) {
        setLayout(null);
        BackgroundImage img = new BackgroundImage("Background.jpg");
        img.setBounds(0, 0, 1500, 770);
        add(img);

        jltag = new JLabel("All Books", SwingConstants.CENTER);
        jltag.setFont(new Font("Arial", Font.BOLD, 30));
        jltag.setBounds(360, 100, 700, 60);
        jltag.setForeground(Color.white);
        jltag.setOpaque(true);
        jltag.setBackground(new Color(50, 50, 50, 180));
        img.add(jltag);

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

        // Column headers
        String[] columns = { "Book ID", "Title", "Author", "ISBN", "Genre", "Quantity", "Added At" };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 18));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(100, 170, 1200, 500);
        img.add(scrollPane);

        loadDataFromDAO(); // Load data into table
    }

    private void loadDataFromDAO() {
    	AllBooksDAO dao = new AllBooksDAO();  
        List<Book> books = dao.getAllBooks();

        for (Book book : books) {
            Object[] rowData = {
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getGenre(),
                book.getQuantity(),
                book.getAddedAt()
            };
            tableModel.addRow(rowData);
        }
    }
}
