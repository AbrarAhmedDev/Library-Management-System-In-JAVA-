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

import DAO_Package.IssueBookDAO;
import Model.IssueBookModel;

public class IssueBook extends JPanel  {
	private static final long serialVersionUID = 1L;
	JLabel jltag,jlstdudent_id,jlbook_id,jldate;
	JTextField jtstdudent_id,jtbook_id,jtdate;
	JButton add,back;
	
	
	public IssueBook(MainFrame mainframe) {
		setLayout(null);
		BackgroundImage img=new BackgroundImage("Background.jpg");
		img.setBounds(0,0,1500, 770);
		add(img);
		
		jltag = new JLabel("Issue Book",SwingConstants.CENTER);
		jltag.setFont(new Font("Arial", Font.BOLD, 30));
		jltag.setBounds(360, 200, 700, 60);
		jltag.setForeground(Color.white);
		jltag.setOpaque(true);
		jltag.setBackground(new Color(50, 50, 50, 180));
    	img.add(jltag);
    	
    	jlstdudent_id = new JLabel("Student ID",SwingConstants.CENTER);
    	jlstdudent_id.setFont(new Font("Arial", Font.BOLD,20));
    	jlstdudent_id.setBounds(360,300,150,40);
    	jlstdudent_id.setForeground(Color.white);
    	jlstdudent_id.setOpaque(true);
    	jlstdudent_id.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlstdudent_id);
    	
    	jtstdudent_id = new JTextField();
    	jtstdudent_id.setFont(new Font("Arial", Font.BOLD,20));
    	jtstdudent_id.setBounds(550,300,500,40);
    	jtstdudent_id.setOpaque(true);
    	jtstdudent_id.setBackground(new Color(200, 200, 200,150));
    	img.add(jtstdudent_id);
    	
    	jlbook_id = new JLabel("Book ID",SwingConstants.CENTER);
    	jlbook_id.setFont(new Font("Arial", Font.BOLD,20));
    	jlbook_id.setBounds(360,400,150,40);
    	jlbook_id.setForeground(Color.white);
    	jlbook_id.setOpaque(true);
    	jlbook_id.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlbook_id);
    	
    	jtbook_id = new JTextField();
    	jtbook_id.setFont(new Font("Arial", Font.BOLD,20));
    	jtbook_id.setBounds(550,400,500,40);
    	jtbook_id.setOpaque(true);
    	jtbook_id.setBackground(new Color(200, 200, 200,150));
    	img.add(jtbook_id);
    	
    	jldate = new JLabel("Date",SwingConstants.CENTER);
    	jldate.setFont(new Font("Arial", Font.BOLD,20));
    	jldate.setBounds(360,500,150,40);
    	jldate.setForeground(Color.white);
    	jldate.setOpaque(true);
    	jldate.setBackground(new Color(50, 50, 50, 180));
    	img.add(jldate);
    	
    	
    	jtdate = new JTextField("Enter Date (yyyy-mm-dd):");
    	jtdate.setFont(new Font("Arial", Font.BOLD,20));
    	jtdate.setBounds(550,500,500,40);
    	jtdate.setOpaque(true);
    	jtdate.setBackground(new Color(200, 200, 200,150));
    	img.add(jtdate);
    	
    	add=new JButton("Add");
    	add.setFont(new Font("Arial",Font.BOLD,20));
    	add.setBounds(360,600,300,40);  
    	add.setBackground(new Color(135, 206, 235, 220));
    	add.setForeground(Color.BLACK);
    	add.setFocusPainted(false);
    	img.add(add);
    	
    	back=new JButton("Back to Dashboard");
    	back.setFont(new Font("Arial",Font.BOLD,20));
    	back.setBounds(700,600,300,40);  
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
    	
    	add.addActionListener(new ActionListener() {
    	    @Override
    	    public void actionPerformed(ActionEvent e) {
    	        String studentid = jtstdudent_id.getText();
    	        String bookid = jtbook_id.getText();
    	        String date = jtdate.getText();

    	        if (studentid.isEmpty() || bookid.isEmpty() || date.isEmpty()) {
    	            JOptionPane.showMessageDialog(null, "Fields are mandatory");
    	            return;
    	        }

    	        if (!studentid.matches("\\d+")) {
    	            JOptionPane.showMessageDialog(null, "Please enter a valid student ID");
    	            jtstdudent_id.setText("");
    	            return;
    	        }

    	        if (!bookid.matches("\\d+")) {
    	            JOptionPane.showMessageDialog(null, "Please enter a valid book ID");
    	            jtbook_id.setText("");
    	            return;
    	        }

    	        if (!date.matches("\\d{4}-\\d{1,2}-\\d{1,2}")) {
    	            JOptionPane.showMessageDialog(null, "Date must be in yyyy-mm-dd format");
    	            jtdate.setText("");
    	            return;
    	        }

    	        int stdid = Integer.parseInt(studentid);
    	        int bkid = Integer.parseInt(bookid);

    	        IssueBookModel issuebook = new IssueBookModel(stdid, bkid, date);
    	        IssueBookDAO issuedao = new IssueBookDAO(); 

    	        if (issuedao.issueBook(issuebook)) {
    	            JOptionPane.showMessageDialog(null, "Book issued successfully");
    	            jtstdudent_id.setText("");
    	            jtbook_id.setText("");
    	            jtdate.setText("");
    	        } else {
    	            JOptionPane.showMessageDialog(null, "Book issue failed");
    	        }
    	    }
    	});

    	}
	}
		
		
	


