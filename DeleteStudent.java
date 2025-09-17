package Graphical_User_Interface;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import DAO_Package.DeleteStudentDAO;
import Model.DeleteStudentModel;

public class DeleteStudent extends JPanel {
    private static final long serialVersionUID = 1L;
    JLabel jltag, jlstudent_id;
    JTextField jtstudent_id;
    JButton delete, back;

    public DeleteStudent(MainFrame mainframe) {
        setLayout(null);
        BackgroundImage img = new BackgroundImage("Background.jpg");
        img.setBounds(0, 0, 1500, 770);
        add(img);

        jltag = new JLabel("Delete Student", SwingConstants.CENTER);
        jltag.setFont(new Font("Arial", Font.BOLD, 30));
        jltag.setBounds(350, 150, 700, 60);
        jltag.setForeground(Color.white);
        jltag.setOpaque(true);
        jltag.setBackground(new Color(50, 50, 50, 180));
        img.add(jltag);

        jlstudent_id = new JLabel("Student ID", SwingConstants.CENTER);
        jlstudent_id.setFont(new Font("Arial", Font.BOLD, 20));
        jlstudent_id.setBounds(360, 300, 150, 40);
        jlstudent_id.setForeground(Color.white);
        jlstudent_id.setOpaque(true);
        jlstudent_id.setBackground(new Color(50, 50, 50, 180));
        img.add(jlstudent_id);

        jtstudent_id = new JTextField();
        jtstudent_id.setFont(new Font("Arial", Font.BOLD, 20));
        jtstudent_id.setBounds(550, 300, 500, 40);
        jtstudent_id.setForeground(Color.black);
        jtstudent_id.setOpaque(true);
        jtstudent_id.setBackground(new Color(200, 200, 200, 150));
        img.add(jtstudent_id);

        delete = new JButton("Delete");
        delete.setFont(new Font("Arial", Font.BOLD, 20));
        delete.setBounds(360, 400, 300, 40);
        delete.setBackground(new Color(135, 206, 235, 220));
        delete.setForeground(Color.BLACK);
        delete.setFocusPainted(false);
        img.add(delete);

        back = new JButton("Back to Dashboard");
        back.setFont(new Font("Arial", Font.BOLD, 20));
        back.setBounds(700, 400, 300, 40);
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

        delete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String inputId = jtstudent_id.getText();

                if (inputId.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Field cannot be empty.");
                    return;
                }

                if (!inputId.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid numeric student ID.");
                    jtstudent_id.setText("");
                    return;
                }

                int studentId = Integer.parseInt(inputId);

                int confirm = JOptionPane.showConfirmDialog(null,
                        "Are you sure you want to delete student ID " + studentId + "?",
                        "Confirm Deletion", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    DeleteStudentModel model = new DeleteStudentModel(studentId);
                    DeleteStudentDAO dao = new DeleteStudentDAO();

                    if (dao.deleteStudent(model)) {
                        JOptionPane.showMessageDialog(null, "Student deleted successfully.");
                        jtstudent_id.setText("");
                    } else {
                        JOptionPane.showMessageDialog(null, "Failed to delete student. Please check if the student ID exists.");
                    }
                }
            }
        });
    }
}
