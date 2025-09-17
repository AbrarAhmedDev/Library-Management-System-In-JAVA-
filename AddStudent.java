package Graphical_User_Interface;

import java.awt.Color;
import javax.swing.text.*;

import DAO_Package.StudentDAO;
import Model.StudentModel;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class AddStudent extends JPanel  {
	private static final long serialVersionUID = 1L;

	JLabel jltag,jlname,jlphone,jlemail;
	JTextField jtname,jtphone,jtemail;
	JButton add,back;
	
	public AddStudent(MainFrame mainframe) {
		setLayout(null);
		BackgroundImage img=new BackgroundImage("Background.jpg");
		img.setBounds(0,0,1500, 770);
		add(img);
		
		jltag = new JLabel("Add New Student",SwingConstants.CENTER);
		jltag.setFont(new Font("Arial", Font.BOLD, 30));
		jltag.setBounds(360, 200, 700, 60);
		jltag.setForeground(Color.white);
		jltag.setOpaque(true);
		jltag.setBackground(new Color(50, 50, 50, 180));
    	img.add(jltag);
    	
    	jlname = new JLabel("Name",SwingConstants.CENTER);
    	jlname.setFont(new Font("Arial", Font.BOLD,20));
    	jlname.setBounds(360,300,150,40);
    	jlname.setForeground(Color.white);
    	jlname.setOpaque(true);
    	jlname.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlname);
    	
    	jtname = new JTextField();
    	jtname.setFont(new Font("Arial", Font.BOLD,20));
    	jtname.setBounds(550,300,500,40);
    	jtname.setOpaque(true);
    	jtname.setBackground(new Color(200, 200, 200,150));
    	
    	img.add(jtname);
    	
    	jlphone = new JLabel("Phone",SwingConstants.CENTER);
    	jlphone.setFont(new Font("Arial", Font.BOLD,20));
    	jlphone.setBounds(360,400,150,40);
    	jlphone.setForeground(Color.white);
    	jlphone.setOpaque(true);
    	jlphone.setBackground(new Color(50, 50, 50, 180));
    	
    	img.add(jlphone);
    	
    	jtphone = new JTextField();
    	jtphone.setFont(new Font("Arial", Font.BOLD,20));
    	jtphone.setBounds(550,400,500,40);
    	jtphone.setOpaque(true);
    	jtphone.setBackground(new Color(200, 200, 200,150));
    	jtphone.setToolTipText("Must contain 12 digits");
    	img.add(jtphone);
    	
    	jlemail = new JLabel("Email",SwingConstants.CENTER);
    	jlemail.setFont(new Font("Arial", Font.BOLD,20));
    	jlemail.setBounds(360,500,150,40);
    	jlemail.setForeground(Color.white);
    	jlemail.setOpaque(true);
    	jlemail.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlemail);
    	
    	
    	jtemail = new JTextField();
    	jtemail.setFont(new Font("Arial", Font.BOLD,20));
    	jtemail.setBounds(550,500,500,40);
    	jtemail.setOpaque(true);
    	jtemail.setBackground(new Color(200, 200, 200,150));
    	img.add(jtemail);
    	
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
        		  String name=jtname.getText();
        		  String phone=jtphone.getText();
        		  String email=jtemail.getText();
        		  
        		  if(name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
        			  JOptionPane.showMessageDialog(null,"Field Can not be Empty ");
        			 return;
         			 
        			  
        			  
        		  }
        		  
        		 if(!name.matches("[a-zA-Z ]+") ) {
        			 JOptionPane.showMessageDialog(null,"Please enter the Validate Name ");
        			 jtname.setText("");
        			 return;
        			 
        		 }
        		 
        		  if(!phone.matches("\\d{12}")) {
        			 JOptionPane.showMessageDialog(null,"Please enter the Validate phone number (must be 12 digits) ");
        			 jtphone.setText("");
        			 return;
        		 }
        		 if(!phone.matches("\\d{12}") &&!name.matches("[a-zA-Z]+")) {
        			 JOptionPane.showMessageDialog(null,"Please enter the Validate phone number and Name ");
        			 jtname.setText("");
        			 jtphone.setText("");
        			 return;
        			 
        		 }
        		 //move to database
        		 StudentModel studentmodel=new StudentModel(name,email,phone);
        		 StudentDAO studentdao=new StudentDAO();
        		 
        		 if(studentdao.addstudent(studentmodel)) {
        			 JOptionPane.showMessageDialog(null,"Student Added Succefully");
        			 jtname.setText("");
        			 jtphone.setText("");
        			 jtemail.setText("");
        		 }
        		 else {
                     JOptionPane.showMessageDialog(null, "Failed to add student.");
                 }
        		 
        		 
  			}

  			});
    	
    	
    	
    	
    	
    	
		
		
		
		
	}

}
