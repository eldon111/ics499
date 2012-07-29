package ics499.swing.components;

import ics499.TwitterManager;
import ics499.swing.ApplicationWindow;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Represents the Applications' Login Tab.  Note that this class does not extend JPanel,
 * but uses composition over inheritance to represent a tab.  A JPanel instance is
 * is accessed and returned via the getTab() method.  Also note that the instance is 
 * first wrapped in a Twitter Tab returned from the TabFactory.  Each tab in the 
 * Application should do the same.
 * 
 * @author Felix Maina
 */
public class LoginTab implements ActionListener {

	private JPanel tab;
	JButton enterKey;
	private JTextField textBox;
	private JTextField textBox1;

	TwitterManager tsearch = new TwitterManager();
	ApplicationWindow wind = new ApplicationWindow();
	private JTextField textBox2;
	private JTextField textBox3;
	private JTextField textBox4;
	private JTextField textBox5;
	
	public void Login(){
		
		if(textBox.getText() != " "|| textBox1.getText() != " "){
			tsearch.shutDownInstance();
		String  username = textBox.getText();
		String 	password = textBox1.getText();	
		try{
		tsearch.requestLogin(username, password);
		String Blank = "*";
		for(int i = 0 ; i < password.length(); i ++){			
			Blank += "*";
		}
		textBox1.setText(Blank);
		}catch(IllegalStateException e){
			textBox.setText("THE AUTHENTICATION HAS ALREADY BEEN SET TO RESET RESTART APPLICATION");
			textBox1.setText("  ");	
		}
		
		}
		else{
			textBox.setText("ENTER YOUR TWITTER USERNAME (LOGIN IF YOU WANT TO GRAB NONPUBLIC TWEETS)");
			textBox1.setText("PASSWORD");	
		}		
	}
	


	public JPanel getTab() {
		// Creation of tab happens here, instead of at construction to prevent
		// eager instantiation when Spring initializes the Application

		if (this.tab != null) {
			return this.tab;
		}

		enterKey = new JButton(" LOGIN");
		enterKey.setIcon(new ImageIcon(ApplicationWindow.class
				.getResource("images/login.png")));		
		enterKey.addActionListener(this);
		
		Font font1 = new Font("SansSerif", Font.PLAIN, 14);
		
		textBox = new JTextField("ENTER YOUR TWITTER USERNAME (LOGIN IF YOU WANT TO GRAB NONPUBLIC TWEETS)");
		textBox.setFont(font1);
		textBox.setForeground(Color.blue);
		
		textBox1 = new JTextField("PASSWORD");	
		textBox1.setFont(font1);
		textBox1.setForeground(Color.blue);
		
		textBox2 = new JTextField("ENTER FIRST OAUTH KEY");
		textBox2.setFont(font1);
		textBox2.setForeground(Color.blue);
		
		textBox3 = new JTextField("ENTER SECOND OAUTH KEY");
		textBox3.setFont(font1);
		textBox3.setForeground(Color.blue);
		
		textBox4 = new JTextField("ENTER FIRST ACCESS TOKEN KEY");
		textBox4.setFont(font1);
		textBox4.setForeground(Color.blue);
		
		textBox5 = new JTextField("ENTER SECOND ACCESS TOKEN KEY");
		textBox5.setFont(font1);
		textBox5.setForeground(Color.blue);
		
		
		
		// Get a TwitterTab instance with our configured scrollpanes
		return this.tab = new TabFactory().newLoginTab (enterKey, textBox, textBox1);
		

	}

	
	@Override
	public void actionPerformed(ActionEvent e) {
		Login();
	}

}
