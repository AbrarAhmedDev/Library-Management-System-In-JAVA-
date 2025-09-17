package Graphical_User_Interface;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import DAO_Package.SearchDAO;
import Model.SearchModel;

public class SearchStudent extends JPanel {

    private static final long serialVersionUID = 1L;
    JLabel jltag, jlsearch, joutput;
    JTextField jtsearch;
    JButton search, back;

    public SearchStudent(MainFrame mainframe) {

        setLayout(null);
        BackgroundImage img = new BackgroundImage("Background.jpg");
        img.setBounds(0, 0, 1500, 770);
        add(img);

        jltag = new JLabel("Search Student", SwingConstants.CENTER);
        jltag.setFont(new Font("Arial", Font.BOLD, 30));
        jltag.setBounds(360, 200, 700, 60);
        jltag.setForeground(Color.white);
        jltag.setOpaque(true);
        jltag.setBackground(new Color(50, 50, 50, 180));
        img.add(jltag);

        jlsearch = new JLabel("Student ID", SwingConstants.CENTER);
        jlsearch.setFont(new Font("Arial", Font.BOLD, 20));
        jlsearch.setBounds(360, 300, 150, 40);
        jlsearch.setForeground(Color.white);
        jlsearch.setOpaque(true);
        jlsearch.setBackground(new Color(50, 50, 50, 180));
        img.add(jlsearch);

        jtsearch = new JTextField();
        jtsearch.setFont(new Font("Arial", Font.BOLD, 20));
        jtsearch.setBounds(550, 300, 500, 40);
        jtsearch.setOpaque(true);
        jtsearch.setBackground(new Color(200, 200, 200, 150));
        img.add(jtsearch);

        search = new JButton("Search");
        search.setFont(new Font("Arial", Font.BOLD, 20));
        search.setBounds(360, 450, 300, 40);
        search.setBackground(new Color(135, 206, 235, 220));
        search.setForeground(Color.BLACK);
        search.setFocusPainted(false);
        img.add(search);

        back = new JButton("Back to Dashboard");
        back.setFont(new Font("Arial", Font.BOLD, 20));
        back.setBounds(700, 450, 300, 40);
        back.setBackground(new Color(135, 206, 235, 220));
        back.setForeground(Color.BLACK);
        back.setFocusPainted(false);
        img.add(back);

        // Output label
        joutput = new JLabel("", SwingConstants.CENTER);
        joutput.setFont(new Font("Arial", Font.BOLD, 20));
        joutput.setBounds(360, 520, 700, 150);
        joutput.setForeground(Color.WHITE);
        joutput.setOpaque(true);
        joutput.setBackground(new Color(50, 50, 50, 180));
        img.add(joutput);

        // Back button action
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainframe.showPanel("Home");
            }
        });

        // Search button action
        search.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String search = jtsearch.getText();

                if (search.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Field cannot be empty");
                    return;
                }

                if (!search.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid ID number");
                    jtsearch.setText("");
                    return;
                }

                int id = Integer.parseInt(search);

                // Use DAO to search
                SearchDAO searchdao = new SearchDAO();
                SearchModel student = searchdao.searchStudentById(id);

                if (student != null) {
                    String result = "<html>Student Found:<br/>"
                                  + "ID: " + student.getId() + "<br/>"
                                  + "Name: " + student.getName() + "<br/>"
                                  + "Email: " + student.getEmail() + "<br/>"
                                  + "Phone: " + student.getPhone() + "<br/>"
                                  + "Registered At: " + student.getRegisteredAt() + "</html>";
                    joutput.setText(result);
                } else {
                    joutput.setText("No student found with ID: " + id);
                }
            }
        });
    }
}
