package Graphical_User_Interface;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainFrame extends JFrame {
	
	CardLayout cardlayout;
	JPanel cardpanel;
	
	public MainFrame() {
		super("Library Management System");
		setSize(1500,770);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		cardlayout=new CardLayout();
		cardpanel=new JPanel(cardlayout);
		
		login log=new login(this);
		HomePage homepage=new HomePage(this);
		AddBook addbook=new AddBook (this);
		AddStudent addstudent=new AddStudent(this);
		DeleteStudent deletestudent=new DeleteStudent(this);
		IssueBook issuebook=new IssueBook(this);
		ReturnBook returnbook=new ReturnBook(this);
		SearchStudent searchstudent=new SearchStudent(this);
		ShowAllBooks allbooks=new ShowAllBooks(this);
		ShowAllissuedBooks allissuedbooks=new ShowAllissuedBooks(this);
		ShowAllReturnedBooks allreturnedbooks=new ShowAllReturnedBooks(this);
		ShowAllStudents allstudents=new ShowAllStudents(this);
		
		
		cardpanel.add(log,"Login");
		cardpanel.add(homepage,"Home");
		cardpanel.add(addbook,"Add Book");
		cardpanel.add(addstudent,"Add Student");
		cardpanel.add(deletestudent,"Delete Student");
		cardpanel.add(issuebook,"Issue Book");
		cardpanel.add(returnbook,"Return Book");
		cardpanel.add(searchstudent,"Search Student");
		cardpanel.add(allbooks,"Show All Books");
		cardpanel.add(allissuedbooks,"All issued Books");
		cardpanel.add(allreturnedbooks,"All returned Books");
		cardpanel.add(allstudents,"Show All Students");
		
		add(cardpanel);
		setVisible(true);
		showPanel("Login");
	}
		
		public void showPanel(String name) {
			cardlayout.show(cardpanel, name);
			
			
		}
		
		
		
		
		
		
	}
	


