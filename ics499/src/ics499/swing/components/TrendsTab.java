package ics499.swing.components;

import ics499.TwitterManager;
import ics499.swing.tablemodel.ListTableModel;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import twitter4j.Trend;
import twitter4j.Trends;

@SuppressWarnings("rawtypes")
public class TrendsTab  {
	
	TwitterManager tweetTrends = new TwitterManager();
	
	private JPanel tab;
	
		
	public JPanel getTab() {
		// Creation of tab happens here, instead of at construction to prevent
		// eager instantiation when Spring initializes the Application

		if (this.tab != null) {
			return this.tab;
		}		
		
		// Get Weekly trending tweets
		List<Trends> tweets = tweetTrends.weeklyTrends();
		
		// Create 2-D List for Table Data Model		
		ArrayList<List> rows = new ArrayList<List>();
		for (Trends t : tweets) {			
			 for (Trend trend : t.getTrends()) {
				 ArrayList<Object> entityData = new ArrayList<Object>(); 
				 entityData.add(trend.getName());
				 rows.add(entityData);
			 }			
			break;
		}
		
		// List of column names to pass to Table Model
		ArrayList<String> columnNames = new ArrayList<String>();
		columnNames.add("WEEKLY TRENDING");
		
		JTable usersTable1 = new JTable();
		usersTable1.setFont(new Font("SansSerif", Font.PLAIN, 14));
		usersTable1.setRowHeight(23);
		usersTable1.setShowGrid(false);
		usersTable1.setShowVerticalLines(true);
		usersTable1.setShowHorizontalLines(true);
		
		// Set Table Model using Tweet data and column names
		usersTable1.setModel(new ListTableModel(rows, columnNames));		
		
		// Get daily trending tweets
		List<Trends> tweets1 = tweetTrends.dailyTrends();		
				
		// Create 2-D List for Table Data Model
		ArrayList<List> rows1 = new ArrayList<List>();
		for (Trends t : tweets1) {			
			 for (Trend trend : t.getTrends()) {
				 ArrayList<Object> entityData = new ArrayList<Object>(); 
				 entityData.add(trend.getName());
				 rows1.add(entityData);
			 }			
			break;
		}			
				
		// List of column names to pass to Table Model
		ArrayList<String> columnNames1 = new ArrayList<String>();
			columnNames1.add("DAILY TRENDING");
			
		// Create Tweets display Table
		JTable usersTable = new JTable();
		usersTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
		usersTable.setRowHeight(23);
		usersTable.setShowGrid(false);
		usersTable.setShowVerticalLines(true);
		usersTable.setShowHorizontalLines(true);		
		
		// Set Table Model using Tweet data and column names
		usersTable.setModel(new ListTableModel(rows1, columnNames1));		
		
		// Put Table and TextArea in a ScrollPane
		JScrollPane tableScrollPane = new JScrollPane(usersTable1);
		JScrollPane textScrollPane = new JScrollPane(usersTable);
		
		// Get a TwitterTab instance with our configured scrollpanes
		this.tab = new TrendsTabFactory().newTwitterTab(TabFactory.HORIZONTAL, tableScrollPane,textScrollPane);				
		
		return this.tab;		
	}	

}
