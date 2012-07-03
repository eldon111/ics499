package ics499.swing.components;

import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.TweetEntity;
import ics499.swing.tablemodel.ListTableModel;

import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;

/**
 * Represents the Applications' Tweets Tab.  Note that this class does not extend JPanel,
 * but uses composition over inheritance to represent a tab.  A JPanel instance is
 * is accessed and returned via the getTab() method.  Also note that the instance is 
 * first wrapped in a Twitter Tab returned from the TabFactory.  Each tab in the 
 * Application should do the same.
 * 
 * @author Ryan
 */
public class TweetsTab implements ActionListener {
	
	private JPanel tab;
	
	private TweetDAO tweetDAO;
	
	public JPanel getTab() {
		// Creation of tab happens here, instead of at construction to prevent
		// eager instantiation when Spring initializes the Application

		if (this.tab != null) {
			return this.tab;
		}
		
		// For use in UI
		SimpleDateFormat digitFormat = new SimpleDateFormat("MM/dd/yyyy");

		// Get Tweets to initialize JTable
		// List<TweetEntity> tweets = tweetDAO.findAll();
		List<TweetEntity> tweets = tweetDAO.getTweets(0, 50);
		
		// Create 2-D List for Table Data Model
		@SuppressWarnings("rawtypes")
		ArrayList<List> rows = new ArrayList<List>();
		for (TweetEntity t : tweets) {
			ArrayList<Object> entityData = new ArrayList<Object>();
			entityData.add(t.getTweetId());
			entityData.add(t.getUserId().getRealName());
			entityData.add(t.getUserId().getUsername());
			entityData.add(t.getText());
			entityData.add(t.getIsRetweet());
			entityData.add(digitFormat.format(t.getDate()));			
			
			rows.add(entityData);
		}
		
		// List of column names to pass to Table Model
		ArrayList<String> columnNames = new ArrayList<String>();
		columnNames.add("Tweet ID");
		columnNames.add("Name");
		columnNames.add("User Name");
		columnNames.add("Text");
		columnNames.add("Is Retweet");
		columnNames.add("Date");
		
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
		usersTable.getColumnModel().getColumn(1).setPreferredWidth(150);
		usersTable.getColumnModel().getColumn(1).setMaxWidth(150);
		usersTable.getColumnModel().getColumn(2).setPreferredWidth(150);
		usersTable.getColumnModel().getColumn(2).setMaxWidth(150);
		usersTable.getColumnModel().getColumn(3).setPreferredWidth(300);
		usersTable.getColumnModel().getColumn(4).setPreferredWidth(70);
		usersTable.getColumnModel().getColumn(4).setMaxWidth(70);
		usersTable.getColumnModel().getColumn(5).setPreferredWidth(100);
		usersTable.getColumnModel().getColumn(5).setMaxWidth(100);
		
		// Tweet ID column is added, then removed so that the data can stay in the TableModel,
		// while the column is removed from view.
		usersTable.getColumnModel().removeColumn(usersTable.getColumnModel().getColumn(0));
		
		// Initialize TextArea to show individual Tweet Info
		JTextArea textArea;
		if (rows.size() != 0){
			// DUMMY DATA for the time being
			textArea = new JTextArea(usersTable.getValueAt(0, 0) + "\n\n" + usersTable.getValueAt(0, 2) + "\n\n\n" + usersTable.getModel().getValueAt(0, 5));
		} else {
			textArea = new JTextArea("No Data");
		}
		textArea.setWrapStyleWord(true);
		textArea.setLineWrap(true);
		textArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
		textArea.setEditable(false);
		
		// Put Table and TextArea in a ScrollPane
		JScrollPane tableScrollPane = new JScrollPane(usersTable);
		JScrollPane textScrollPane = new JScrollPane(textArea);
		
		// Get a TwitterTab instance with our configured scrollpanes
		this.tab = new TabFactory().newTwitterTab(TabFactory.HORIZONTAL, tableScrollPane, textScrollPane, 0.8);
		
		// Add Listeners to tab's buttons (must traverse the component tree)
		Component[] tabComponents = tab.getComponents();
		for (int i = 0; i < tabComponents.length; i++) {
			if (tabComponents[i] instanceof Box) {
				
				Component[] boxComponents = ( (Box) tabComponents[i] ).getComponents(); 
				for (int j = 0; j < boxComponents.length; j++) {
					if (boxComponents[j] instanceof JButton) {
						
						( (JButton) boxComponents[j] ).addActionListener(this);
					} else if (boxComponents[j] instanceof JLabel) {
						// Add Listener to JLabel to change text
					}
				}
			}
		}
		
		return this.tab;
		
	}

	@Override
	public void actionPerformed(ActionEvent event) {
		JButton button = (JButton) event.getSource();
		
		// use event queue for UI update actions
		if ( TabFactory.PREVIOUS_TEXT.equals( button.getText() ) ) {
			// Get last 50 results from TweetDAO
			// Update JLabel to say correct result set
		} else if ( TabFactory.NEXT_TEXT.equals( button.getText() ) ) {
			// Get next 50 results from TweetDAO
			// Update JLabel to say correct result set
		} else if ( TabFactory.EXPORT_TEXT.equals( button.getText() ) ) {
			// Export to CSV
		}
		
	}

	public TweetDAO getTweetDAO() {
		return tweetDAO;
	}

	public void setTweetDAO(TweetDAO tweetDAO) {
		this.tweetDAO = tweetDAO;
	}

	
}
