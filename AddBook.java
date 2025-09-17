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

import DAO_Package.BookDAO;
import Model.BookModel;

public class AddBook extends JPanel  {
	private static final long serialVersionUID = 1L;
	JLabel jltag,jltitle,jlauthor,jlisbn,jlgenre,jlquantity;
	JTextField jttitle,jtauthor,jtisbn,jtgenre,jtquantity;
	JButton add,back;
	
	public AddBook(MainFrame mainframe) {
		setLayout(null);
		BackgroundImage img=new BackgroundImage("Background.jpg");
		img.setBounds(0,0,1500, 770);
		add(img);
		
		jltag = new JLabel("Add New Book",SwingConstants.CENTER);
		jltag.setFont(new Font("Arial", Font.BOLD, 30));
		jltag.setBounds(360, 100, 700, 60);
		jltag.setForeground(Color.white);
		jltag.setOpaque(true);
		jltag.setBackground(new Color(50, 50, 50, 180));
    	img.add(jltag);
    	
    	jltitle= new JLabel("Title",SwingConstants.CENTER);
    	jltitle.setFont(new Font("Arial", Font.BOLD, 20));
    	jltitle.setBounds(360,200,150,40);
    	jltitle.setForeground(Color.white);
    	jltitle.setOpaque(true);
    	jltitle.setBackground(new Color(50, 50, 50, 180));
    	img.add(jltitle);
    	
    	jttitle= new JTextField();
    	jttitle.setFont(new Font("Arial", Font.BOLD, 20));
    	jttitle.setBounds(550,200,500,40);
    	jttitle.setForeground(Color.black);
    	jttitle.setOpaque(true);
    	jttitle.setBackground(new Color(200, 200, 200,150));
    	img.add(jttitle);
    	
    	jlauthor= new JLabel("Author",SwingConstants.CENTER);
    	jlauthor.setFont(new Font("Arial", Font.BOLD, 20));
    	jlauthor.setBounds(360,260,150,40);
    	jlauthor.setForeground(Color.white);
    	jlauthor.setOpaque(true);
    	jlauthor.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlauthor);
    	
    	jtauthor= new JTextField();
    	jtauthor.setFont(new Font("Arial", Font.BOLD, 20));
    	jtauthor.setBounds(550,260,500,40);
    	jtauthor.setForeground(Color.black);
    	jtauthor.setOpaque(true);
    	jtauthor.setBackground(new Color(200, 200, 200,150));
    	img.add(jtauthor);
    	
    	jlisbn= new JLabel("ISBN",SwingConstants.CENTER);
    	jlisbn.setFont(new Font("Arial", Font.BOLD, 20));
    	jlisbn.setBounds(360,320,150,40);
    	jlisbn.setForeground(Color.white);
    	jlisbn.setOpaque(true);
    	jlisbn.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlisbn);
    	
    	jtisbn= new JTextField();
    	jtisbn.setFont(new Font("Arial", Font.BOLD, 20));
    	jtisbn.setBounds(550,320,500,40);
    	jtisbn.setForeground(Color.black);
    	jtisbn.setOpaque(true);
    	jtisbn.setBackground(new Color(200, 200, 200,150));
    	img.add(jtisbn);
    	
    	jlgenre= new JLabel("Genre",SwingConstants.CENTER);
    	jlgenre.setFont(new Font("Arial", Font.BOLD, 20));
    	jlgenre.setBounds(360,380,150,40);
    	jlgenre.setForeground(Color.white);
    	jlgenre.setOpaque(true);
    	jlgenre.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlgenre);
    	
    	jtgenre= new JTextField();
    	jtgenre.setFont(new Font("Arial", Font.BOLD, 20));
    	jtgenre.setBounds(550,380,500,40);
    	jtgenre.setForeground(Color.black);
    	jtgenre.setOpaque(true);
    	jtgenre.setBackground(new Color(200, 200, 200,150));
    	img.add(jtgenre);
    	
    	jlquantity= new JLabel("Quantity",SwingConstants.CENTER);
    	jlquantity.setFont(new Font("Arial", Font.BOLD, 20));
    	jlquantity.setBounds(360,440,150,40);
    	jlquantity.setForeground(Color.white);
    	jlquantity.setOpaque(true);
    	jlquantity.setBackground(new Color(50, 50, 50, 180));
    	img.add(jlquantity);
    	
    	jtquantity= new JTextField();
    	jtquantity.setFont(new Font("Arial", Font.BOLD, 20));
    	jtquantity.setBounds(550,440,500,40);
    	jtquantity.setForeground(Color.black);
    	jtquantity.setOpaque(true);
    	jtquantity.setBackground(new Color(200, 200, 200,150));
    	img.add(jtquantity);
    	
    	add=new JButton("Add");
    	add.setFont(new Font("Arial",Font.BOLD,20));
    	add.setBounds(360,550,300,40);  
    	add.setBackground(new Color(135, 206, 235, 220));
    	add.setForeground(Color.BLACK);
    	add.setFocusPainted(false);
    	img.add(add);
    	
    	back=new JButton("Back to Dashboard");
    	back.setFont(new Font("Arial",Font.BOLD,20));
    	back.setBounds(700,550,300,40);  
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
        		  String title=jttitle.getText();
        		  String author=  jtauthor.getText();
        		  String isbn=  jtisbn.getText();
        		  String genre=jtgenre.getText();
        		  String quantity= jtquantity.getText();
        		  
        		  if(title.isEmpty() || author.isEmpty() || isbn.isEmpty() ||genre.isEmpty() ||quantity.isEmpty() ) {
        			  JOptionPane.showMessageDialog(null,"Field Can not be Empty ");
        			 return;
         			  }
        		  if(!author.matches("[a-zA-Z ]+") ) {
         			 JOptionPane.showMessageDialog(null,"Please enter the Validate Author");
         			 jtauthor.setText("");
         			 return;
         		 }
        		  if(!isbn.matches("\\d+")) {
         			 JOptionPane.showMessageDialog(null,"Please enter the Validate ISBN number ");
         			jtisbn.setText("");
         			 return;
         		 }
        		 if(!quantity.matches("\\d+")) {
        			 
    
          			 JOptionPane.showMessageDialog(null,"Please enter the Validate isbn number ");
          			jtisbn.setText("");
        			 return;
          			 
          		 }
        		 BookModel bookmodel=new BookModel( title,  author,  isbn,  genre, quantity);
        		 BookDAO bookdao=new BookDAO();
        		 if(bookdao.addbook(bookmodel)) {
        			 JOptionPane.showMessageDialog(null, "Book Added successfully");
        			 jttitle.setText("");
        			 jtauthor.setText("");
        			 jtisbn.setText("");
        			 jtgenre.setText("");
        			 jtquantity.setText("");
        			 
        		 }
        		 else {
        			 JOptionPane.showMessageDialog(null, "Book Failed to added");
        			 jttitle.setText("");
        			 jtauthor.setText("");
        			 jtisbn.setText("");
        			 jtgenre.setText("");
        			 jtquantity.setText("");
        			 
        		 }
        		 
        		  
        		  
        		  
  			    
  			}

  			});
    	
    	
    	
    	
    	
    	
    	
    	
		
		
	}

}
