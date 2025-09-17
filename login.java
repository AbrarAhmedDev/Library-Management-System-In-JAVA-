package Graphical_User_Interface;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class login extends JPanel{
	private static final long serialVersionUID = 1L;
	
	JLabel jltag,jlname,jlpassword;
	JTextField jtname;
	JPasswordField jtpassword;
	JButton login;
	public login(MainFrame mainframe) {
		setLayout(null);
		BackgroundImage img=new BackgroundImage("Background.jpg");
		img.setBounds(0,0,1500, 770);
		add(img);
		
		jltag = new JLabel("Login",SwingConstants.CENTER);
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
    	
    	jlpassword = new JLabel("Password",SwingConstants.CENTER);
    	jlpassword.setFont(new Font("Arial", Font.BOLD,20));
    	jlpassword.setBounds(360,400,150,40);
    	jlpassword.setForeground(Color.white);
    	jlpassword.setOpaque(true);
    	jlpassword.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlpassword);
    	
    	jtpassword= new JPasswordField();
    	jtpassword.setFont(new Font("Arial", Font.BOLD,20));
    	jtpassword.setBounds(550,400,500,40);
    	jtpassword.setOpaque(true);
    	jtpassword.setBackground(new Color(200, 200, 200,150));
    	img.add(jtpassword);
    	
    	login=new JButton("Login");
    	login.setFont(new Font("Arial",Font.BOLD,20));
    	login.setBounds(550,500,300,40);  
    	login.setBackground(new Color(135, 206, 235, 220));
    	login.setForeground(Color.BLACK);
    	login.setFocusPainted(false);
    	img.add(login);
    	
    	login.addActionListener(new ActionListener() {
        	  @Override
  			public void actionPerformed(ActionEvent e) {
        		  
        		  String name=jtname.getText();
        		  String password=jtpassword.getText();
        		  if(name.isEmpty() || password.isEmpty()) {
        			  JOptionPane.showMessageDialog(null,"Field Can not be Empty");
        			  jtname.setText("");
           			  jtpassword.setText("");
        		  }
        		  
        		  else if(name.equals("Abrar") && password.equals("245193")) {
        			  mainframe.showPanel("Home");
        		  }
      		  
        		  else {
        			  JOptionPane.showMessageDialog(null,"You Enetered the wrong password");
        			  jtname.setText("");
       			  jtpassword.setText("");
       		  }
        		  
        		  
        		  
        		  
        		  
  			    
  			}

  			});
		
		
	}
	

}
