package Graphical_User_Interface;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class BackgroundImage extends JPanel{
	
	    private Image background;

	    public BackgroundImage(String imagePath) {
	        background = new ImageIcon(getClass().getResource(imagePath)).getImage();
	        setLayout(null);
	    }

	    @Override
	    protected void paintComponent(Graphics g) {
	        super.paintComponent(g);
	        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
	    }
	}



