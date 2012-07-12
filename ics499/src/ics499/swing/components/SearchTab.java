package ics499.swing.components;

import ics499.TwitterManager;
import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.UserEntity;
import ics499.swing.ApplicationWindow;
import ics499.swing.tablemodel.ListTableModel;

import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import twitter4j.QueryResult;
import twitter4j.Tweet;

/**
 * Represents the Applications' Search Tab.  Note that this class does not extend JPanel,
 * but uses composition over inheritance to represent a tab.  A JPanel instance is
 * is accessed and returned via the getTab() method.  Also note that the instance is 
 * first wrapped in a Twitter Tab returned from the TabFactory.  Each tab in the 
 * Application should do the same.
 * 
 * @author Felix Maina
 */
public class SearchTab implements  ActionListener {

	private JPanel tab;	
	JButton enterKey;	
	JTextField textBox;
	String searchQuery;
	JScrollPane tableScrollPane;
	QueryResult result = null;

	TwitterManager tsearch = new TwitterManager();
	ApplicationWindow wind = new ApplicationWindow();
	
	public void Doit(){
		searchQuery = textBox.getText();
		result = tsearch.queryResult(searchQuery);
		
		paintIt();
		tab.repaint();
		
		tableScrollPane.setEnabled(true);
		tableScrollPane.repaint();
	
		System.out.println("HAHAHA");
	}

	public JPanel getTab() {
		// Creation of tab happens here, instead of at construction to prevent
		// eager instantiation when Spring initializes the Application

		if (this.tab != null) {
			return this.tab;
		}
		
		enterKey = new JButton("Enter");
		enterKey.setIcon(new ImageIcon(ApplicationWindow.class.getResource("images/search.png")));
		enterKey.addActionListener(this);
		
		textBox = new JTextField("Enter your search query");
				
		
		searchQuery = "go";
			
		// Get Tweets to initialize JTable
		result = tsearch.queryResult(searchQuery);
		int count = 1;
		// Create 2-D List for Table Data Model
		@SuppressWarnings("rawtypes")
		ArrayList<List> rows = new ArrayList<List>();
		for (Tweet tweet : result.getTweets()) {
			ArrayList<Object> entityData = new ArrayList<Object>();
			//entityData.add(u.getProfileImageURL());
			entityData.add(count);
			entityData.add(tweet.getFromUser());
			//entityData.add(tweet.getFromUserId());
			entityData.add(tweet.getText());

			rows.add(entityData);
			count++;
		}

		// List of column names to pass to Table Model
		ArrayList<String> columnNames = new ArrayList<String>();
		//columnNames.add("Profile Image");
		columnNames.add("Count");
		columnNames.add("User name");
		//columnNames.add("User ID");
		columnNames.add("User Tweet");
		//columnNames.add("IsTracked");

		// Create Tweets Table
		JTable usersTable = new JTable();
		usersTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
		usersTable.setRowHeight(23);
		usersTable.setShowGrid(false);
		usersTable.setShowVerticalLines(true);
		usersTable.setShowHorizontalLines(true);

		// Set Table Model using Tweet data and column names
		usersTable.setModel(new ListTableModel(rows, columnNames));
		
		
		// Set column preferences
		usersTable.getColumnModel().getColumn(0).setPreferredWidth(30);
		usersTable.getColumnModel().getColumn(0).setMaxWidth(30);
		usersTable.getColumnModel().getColumn(1).setPreferredWidth(150);
		usersTable.getColumnModel().getColumn(1).setMaxWidth(150);
		
		// Put Table and TextArea in a ScrollPane
		tableScrollPane = new JScrollPane(usersTable);
		//JScrollPane textScrollPane = new JScrollPane(panel);

		// Get a TwitterTab instance with our configured scrollpanes
		return this.tab = new TabFactory().newSearchTab( tableScrollPane,enterKey,textBox);

	}
	
	public void paintIt(){
		
		// Get Tweets to initialize JTable
				result = tsearch.queryResult(searchQuery);
				int count = 1;
				// Create 2-D List for Table Data Model
				@SuppressWarnings("rawtypes")
				ArrayList<List> rows = new ArrayList<List>();
				for (Tweet tweet : result.getTweets()) {
					ArrayList<Object> entityData = new ArrayList<Object>();
					//entityData.add(u.getProfileImageURL());
					entityData.add(count);
					entityData.add(tweet.getFromUser());
					//entityData.add(tweet.getFromUserId());
					entityData.add(tweet.getText());

					rows.add(entityData);
					count++;
				}

				// List of column names to pass to Table Model
				ArrayList<String> columnNames = new ArrayList<String>();
				//columnNames.add("Profile Image");
				columnNames.add("Count");
				columnNames.add("User name");
				//columnNames.add("User ID");
				columnNames.add("User Tweet");
				//columnNames.add("IsTracked");

				// Create Tweets Table
				JTable usersTable = new JTable();
				usersTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
				usersTable.setRowHeight(23);
				usersTable.setShowGrid(false);
				usersTable.setShowVerticalLines(true);
				usersTable.setShowHorizontalLines(true);

				// Set Table Model using Tweet data and column names
				usersTable.setModel(new ListTableModel(rows, columnNames));
				
				
				// Set column preferences
				usersTable.getColumnModel().getColumn(0).setPreferredWidth(30);
				usersTable.getColumnModel().getColumn(0).setMaxWidth(30);
				usersTable.getColumnModel().getColumn(1).setPreferredWidth(150);
				usersTable.getColumnModel().getColumn(1).setMaxWidth(150);
				
				// Put Table and TextArea in a ScrollPane
				tableScrollPane = new JScrollPane(usersTable);
				//JScrollPane textScrollPane = new JScrollPane(panel);

				
	}

	
	@Override
	public void actionPerformed(ActionEvent e) {
		Doit();
	}
	

}
