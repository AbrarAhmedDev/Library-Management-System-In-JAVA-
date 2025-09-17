package Graphical_User_Interface;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class HomePage extends JPanel {

	private static final long serialVersionUID = 1L;
	JPanel jp1;
    JButton allStudents, allBooks, issuedBooks, returnedBooks, logout;
    JButton addStudent, addBook, searchStudent, issueBook, returnBook, deleteStudent;
    JLabel Welcome;

    public HomePage(MainFrame mainframe) {
        setLayout(null);
    	BackgroundImage img = new BackgroundImage("background.jpg");
    	img.setBounds(0, 0, 1500, 770);
    	add(img);

    	Welcome = new JLabel("Library Management System");
    	Welcome.setFont(new Font("Arial", Font.BOLD, 50));
    	Welcome.setBounds(360, 200, 700, 60);
    	Welcome.setForeground(Color.white);
    	Welcome.setOpaque(true);
    	Welcome.setBackground(new Color(50, 50, 50, 180));
    	img.add(Welcome);

    	
    	ImageIcon plusIcon = new ImageIcon(new ImageIcon("plusicon.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	addStudent = new JButton("Add a new student", plusIcon);
    	addStudent.setBounds(300, 350, 220, 50);
    	addStudent.setBackground(new Color(135, 206, 235, 220));
    	addStudent.setForeground(Color.BLACK);
    	addStudent.setFont(new Font("Arial", Font.BOLD, 16));
    	addStudent.setFocusPainted(false);
    	addStudent.setHorizontalTextPosition(SwingConstants.LEFT);
    	addStudent.setIconTextGap(10);
    	img.add(addStudent);

    	
    	ImageIcon bookicon = new ImageIcon(new ImageIcon("bookicon.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	addBook = new JButton("Add a new Book", bookicon);
    	addBook.setBounds(550, 350, 220, 50);
    	addBook.setBackground(new Color(135, 206, 235, 220));
    	addBook.setForeground(Color.BLACK);
    	addBook.setFont(new Font("Arial", Font.BOLD, 16));
    	addBook.setFocusPainted(false);
    	addBook.setHorizontalTextPosition(SwingConstants.LEFT);
    	addBook.setIconTextGap(10);
    	img.add(addBook);

    	// Search Student Button
    	ImageIcon searchIcon = new ImageIcon(new ImageIcon("searchicon.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	searchStudent = new JButton("Search Student", searchIcon);
    	searchStudent.setBounds(800, 350, 220, 50);
    	searchStudent.setBackground(new Color(135, 206, 235, 220));
    	searchStudent.setForeground(Color.BLACK);
    	searchStudent.setFont(new Font("Arial", Font.BOLD, 16));
    	searchStudent.setFocusPainted(false);
    	searchStudent.setHorizontalTextPosition(SwingConstants.LEFT);
    	searchStudent.setIconTextGap(10);
    	img.add(searchStudent);

    	
    	ImageIcon issueBookIcon = new ImageIcon(new ImageIcon("issuebook.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	issueBook = new JButton("Issue Book", issueBookIcon);
    	issueBook.setBounds(300, 450, 220, 50);
    	issueBook.setBackground(new Color(135, 206, 235, 220));
    	issueBook.setForeground(Color.BLACK);
    	issueBook.setFont(new Font("Arial", Font.BOLD, 16));
    	issueBook.setFocusPainted(false);
    	issueBook.setHorizontalTextPosition(SwingConstants.LEFT);
    	issueBook.setIconTextGap(10);
    	img.add(issueBook);

    	// Return Book Button
    	ImageIcon returnBookIcon = new ImageIcon(new ImageIcon("return.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	returnBook = new JButton("Return Book", returnBookIcon);
    	returnBook.setBounds(550, 450, 225, 50);
    	returnBook.setBackground(new Color(135, 206, 235, 220));
    	returnBook.setForeground(Color.BLACK);
    	returnBook.setFont(new Font("Arial", Font.BOLD, 16));
    	returnBook.setFocusPainted(false);
    	returnBook.setHorizontalTextPosition(SwingConstants.LEFT);
    	returnBook.setIconTextGap(10);
    	img.add(returnBook);

    	
    	ImageIcon deleteIcon = new ImageIcon(new ImageIcon("deleteicon.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	deleteStudent = new JButton("Delete Student", deleteIcon);
    	deleteStudent.setBounds(800, 450, 220, 50);
    	deleteStudent.setBackground(new Color(135, 206, 235, 220));
    	deleteStudent.setForeground(Color.BLACK);
    	deleteStudent.setFont(new Font("Arial", Font.BOLD, 16));
    	deleteStudent.setFocusPainted(false);
    	deleteStudent.setHorizontalTextPosition(SwingConstants.LEFT);
    	deleteStudent.setIconTextGap(10);
    	img.add(deleteStudent);

    	
    	ImageIcon allStudentsIcon = new ImageIcon(new ImageIcon("allstudent.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	allStudents = new JButton("All Students", allStudentsIcon);
    	allStudents.setBounds(500, 50, 200, 30);
    	allStudents.setBackground(new Color(135, 206, 235, 220));
    	allStudents.setForeground(Color.BLACK);
    	allStudents.setFont(new Font("Arial", Font.BOLD, 16));
    	allStudents.setFocusPainted(false);
    	allStudents.setHorizontalTextPosition(SwingConstants.LEFT);
    	allStudents.setIconTextGap(10);
    	img.add(allStudents);

    	// All Books Button
    	ImageIcon booksStackIcon = new ImageIcon(new ImageIcon("booksstack.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	allBooks = new JButton("All Books", booksStackIcon);
    	allBooks.setBounds(730, 50, 150, 30);
    	allBooks.setBackground(new Color(135, 206, 235, 220));
    	allBooks.setForeground(Color.BLACK);
    	allBooks.setFont(new Font("Arial", Font.BOLD, 16));
    	allBooks.setFocusPainted(false);
    	allBooks.setHorizontalTextPosition(SwingConstants.LEFT);
    	allBooks.setIconTextGap(10);
    	img.add(allBooks);

    	// Issued Books Button
    	ImageIcon issued = new ImageIcon(new ImageIcon("issuebook.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	issuedBooks = new JButton("Issued Books",issued);
    	issuedBooks.setBounds(900, 50, 200, 30);
    	issuedBooks.setBackground(new Color(135, 206, 235, 220));
    	issuedBooks.setForeground(Color.BLACK);
    	issuedBooks.setFont(new Font("Arial", Font.BOLD, 16));
    	issuedBooks.setHorizontalTextPosition(SwingConstants.LEFT);
    	issuedBooks.setIconTextGap(10);
    	issuedBooks.setFocusPainted(false);
    	img.add(issuedBooks);

    	// Returned Books Button
    	ImageIcon returned = new ImageIcon(new ImageIcon("return.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	returnedBooks = new JButton("Returned Books",returned);
    	returnedBooks.setBounds(1110, 50, 170, 30);
    	returnedBooks.setBackground(new Color(135, 206, 235, 220));
    	returnedBooks.setForeground(Color.BLACK);
    	returnedBooks.setFont(new Font("Arial", Font.BOLD, 16));
    	returnedBooks.setFocusPainted(false);
    	img.add(returnedBooks);

    	// Logout Button
    	ImageIcon logoutIcon = new ImageIcon(new ImageIcon("logout.png").getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH));
    	logout = new JButton("Logout", logoutIcon);
    	logout.setBounds(100, 50, 170, 30);
    	logout.setBackground(new Color(135, 206, 235, 220));
    	logout.setForeground(Color.BLACK);
    	logout.setFont(new Font("Arial", Font.BOLD, 16));
    	logout.setFocusPainted(false);
    	logout.setHorizontalTextPosition(SwingConstants.LEFT);
    	logout.setIconTextGap(10);
    	img.add(logout);
    	
    	addStudent.addActionListener(new ActionListener() {
      	  @Override
			public void actionPerformed(ActionEvent e) {
      		  mainframe.showPanel("Add Student");
      		  
			    
			}

			});
    	
    	addBook.addActionListener(new ActionListener() {
        	  @Override
  			public void actionPerformed(ActionEvent e) {
        		  mainframe.showPanel("Add Book");
        		  
  			    
  			}

  			});
    	
    	searchStudent.addActionListener(new ActionListener() {
      	  @Override
			public void actionPerformed(ActionEvent e) {
      		  mainframe.showPanel("Search Student");
      		  
			    
			}

			});
    	
    	issueBook.addActionListener(new ActionListener() {
        	  @Override
  			public void actionPerformed(ActionEvent e) {
        		  mainframe.showPanel("Issue Book");
        		  
  			    
  			}

  			});
    	
    	returnBook.addActionListener(new ActionListener() {
      	  @Override
			public void actionPerformed(ActionEvent e) {
      		  mainframe.showPanel("Return Book");
      		  
			    
			}

			});
    	
    	deleteStudent.addActionListener(new ActionListener() {
        	  @Override
  			public void actionPerformed(ActionEvent e) {
        		  mainframe.showPanel("Delete Student");
        		  
  			    
  			}

  			});
    	
    	allStudents.addActionListener(new ActionListener() {
      	  @Override
			public void actionPerformed(ActionEvent e) {
      		  mainframe.showPanel("Show All Students");
      		  
			    
			}

			});
    	
    	allBooks.addActionListener(new ActionListener() {
        	  @Override
  			public void actionPerformed(ActionEvent e) {
        		  mainframe.showPanel("Show All Books");
        		  
  			    
  			}

  			});
    	
    	issuedBooks.addActionListener(new ActionListener() {
      	  @Override
			public void actionPerformed(ActionEvent e) {
      		  mainframe.showPanel("All issued Books");
      		  
			    
			}

			});
    	
    	returnedBooks.addActionListener(new ActionListener() {
        	  @Override
  			public void actionPerformed(ActionEvent e) {
        		  mainframe.showPanel("All returned Books");
        		  
  			    
  			}

  			});
    	
    	logout.addActionListener(new ActionListener() {
      	  @Override
			public void actionPerformed(ActionEvent e) {
      		  mainframe.showPanel("Login");
      		  
			    
			}

			});
    	
    	
    	//adding hover effect to buttons
    	
    	addStudent.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			addStudent.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			addStudent.setBorderPainted(true);
    			addStudent.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			addStudent.setCursor(Cursor.getDefaultCursor());
    			addStudent.setBorderPainted(false);
    			addStudent.setFocusPainted(false);
    		}
    		
    	});
    	
    	
    	addBook.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			addBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			addBook.setBorderPainted(true);
    			addBook.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			addBook.setCursor(Cursor.getDefaultCursor());
    			addBook.setBorderPainted(false);
    			addBook.setFocusPainted(false);
    		}
    		
    	});
  	
    	searchStudent.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			searchStudent.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			searchStudent.setBorderPainted(true);
    			searchStudent.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			searchStudent.setCursor(Cursor.getDefaultCursor());
    			searchStudent.setBorderPainted(false);
    			searchStudent.setFocusPainted(false);
    		}
    		
    	});
    	
    	issueBook.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			issueBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			issueBook.setBorderPainted(true);
    			issueBook.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			issueBook.setCursor(Cursor.getDefaultCursor());
    			issueBook.setBorderPainted(false);
    			issueBook.setFocusPainted(false);
    		}
    		
    	});
    	
    	returnBook.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			returnBook.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			returnBook.setBorderPainted(true);
    			returnBook.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			returnBook.setCursor(Cursor.getDefaultCursor());
    			returnBook.setBorderPainted(false);
    			returnBook.setFocusPainted(false);
    		}
    		
    	});
    	
    	deleteStudent.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			deleteStudent.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			deleteStudent.setBorderPainted(true);
    			deleteStudent.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			deleteStudent.setCursor(Cursor.getDefaultCursor());
    			deleteStudent.setBorderPainted(false);
    			deleteStudent.setFocusPainted(false);
    		}
    		
    	});
    	//adding miuselistner in navigation buttons
    	
    	
    	allStudents.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			allStudents.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			allStudents.setBorderPainted(true);
    			allStudents.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			allStudents.setCursor(Cursor.getDefaultCursor());
    			allStudents.setBorderPainted(false);
    			allStudents.setFocusPainted(false);
    		}
    		
    	});
    	
    	 allBooks.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			 allBooks.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			 allBooks.setBorderPainted(true);
    			 allBooks.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			 allBooks.setCursor(Cursor.getDefaultCursor());
    			 allBooks.setBorderPainted(false);
    			 allBooks.setFocusPainted(false);
    		}
    		
    	});
    	
    	 issuedBooks.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			 issuedBooks.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			 issuedBooks.setBorderPainted(true);
    			 issuedBooks.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			 issuedBooks.setCursor(Cursor.getDefaultCursor());
    			 issuedBooks.setBorderPainted(false);
    			 issuedBooks.setFocusPainted(false);
    		}
    		
    	});
    	//
    	 returnedBooks.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			returnedBooks.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			returnedBooks.setBorderPainted(true);
    			returnedBooks.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			returnedBooks.setCursor(Cursor.getDefaultCursor());
    			returnedBooks.setBorderPainted(false);
    			returnedBooks.setFocusPainted(false);
    		}
    		
    	});
    	
    	 logout.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseEntered(MouseEvent e) {
    			 logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    			 logout.setBorderPainted(true);
    			 logout.setFocusPainted(true);
    			
    		}
    		@Override
    		public void mouseExited(MouseEvent e) {
    			 logout.setCursor(Cursor.getDefaultCursor());
    			 logout.setBorderPainted(false);
    			 logout.setFocusPainted(false);
    		}
    		
    	});
    	
    	
    	
    	
    	
    	
    	
    	
  	
    	
      	
    	
    	
      	
    	
  	
  	
    	
    	
  	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    }
}
