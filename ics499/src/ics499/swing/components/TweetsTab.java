package ics499.swing.components;

import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.TweetEntity;
import ics499.dataaccess.UserEntity;
import ics499.swing.tablemodel.ListTableModel;

import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 * Represents the Applications' Tweets Tab.  Note that this class does not extend JPanel,
 * but uses composition over inheritance to represent a tab.  A JPanel instance is
 * is accessed and returned via the getTab() method.  Also note that the instance is 
 * first wrapped in a Twitter Tab returned from the TabFactory.  Each tab in the 
 * Application should do the same.
 * 
 * @author Ryan Brooks
 */
public class TweetsTab implements ActionListener, ListSelectionListener {
	
	private JPanel tab;
	private JTable usersTable;
	private Image userImage;
	
	private TweetDAO tweetDAO;
	private Map<String, TweetEntity> tweetCache = new HashMap<String, TweetEntity>();

	// For use in UI
	private SimpleDateFormat digitFormat = new SimpleDateFormat("MM/dd/yyyy");

	// Make the TextArea uneditable
	@SuppressWarnings("serial")
	private JTextArea tweetTextArea = new JTextArea() {
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (userImage != null) {
				g.drawImage(userImage, 8, 8, this);
			}
		}
	};
	
	// Indexes for the columnModel, to be used when getting values
	public static final int TWEET_ID_INDEX = 0;
	public static final int REAL_NAME_INDEX = 1;
	public static final int USERNAME_INDEX = 2;
	public static final int TEXT_INDEX = 3;
	public static final int IS_RETWEET_INDEX = 4;
	public static final int DATE_INDEX = 5;
	
	
	
	
	@SuppressWarnings("serial")
	public JPanel getTab() {
		// Creation of tab happens here, instead of at construction to prevent
		// eager instantiation when Spring initializes the Application

		if (this.tab != null) {
			return this.tab;
		}
		

		// Get Tweets to initialize JTable
		// List<TweetEntity> tweets = tweetDAO.findAll();
		List<TweetEntity> tweets = tweetDAO.getTweets(0, 50);
		
		// Initialize tweetCache and create a 2-D List for Table Data Model
		@SuppressWarnings("rawtypes")
		ArrayList<List> rows = new ArrayList<List>();
		for (TweetEntity t : tweets) {
			tweetCache.put(t.getUserId().getUsername(), t);
			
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
		columnNames.add(TWEET_ID_INDEX,"Tweet ID");
		columnNames.add(REAL_NAME_INDEX, "Name");
		columnNames.add(USERNAME_INDEX, "User Name");
		columnNames.add(TEXT_INDEX, "Text");
		columnNames.add(IS_RETWEET_INDEX, "Is Retweet");
		columnNames.add(DATE_INDEX, "Date");
		
		// Create Tweets Table
		usersTable = new JTable() {
			
			@Override
			public boolean isCellEditable(int rowIndex, int colIndex) {
				return false;
			}
		};
		usersTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
		usersTable.setRowHeight(23);
		usersTable.setShowGrid(false);
		usersTable.setShowVerticalLines(true);
		usersTable.setShowHorizontalLines(true);
		usersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		usersTable.getSelectionModel().addListSelectionListener(this);
		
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
		
		this.tweetTextArea.setWrapStyleWord(true);
		this.tweetTextArea.setLineWrap(true);
		this.tweetTextArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
		this.tweetTextArea.setEditable(false);
		this.tweetTextArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

		// Initialize TextArea to show individual Tweet Info
		if (rows.size() > 0) {
			usersTable.changeSelection(0, 0, false, false);
		} else {
			this.tweetTextArea.setText("No Data");
		}
		
		
		// Put Table and TextArea in a ScrollPane
		JScrollPane tableScrollPane = new JScrollPane(usersTable);
		JScrollPane textScrollPane = new JScrollPane(tweetTextArea);
		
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
					} else if (boxComponents[j] instanceof JComboBox) {
						// add column names to list of options
					} else if (boxComponents[j] instanceof JTextField) {
						// add keydown listener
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

	@Override
	public void valueChanged(ListSelectionEvent event) {
		
		int rowIndex = usersTable.getSelectedRow();
		String username = (String) usersTable.getModel().getValueAt(rowIndex, USERNAME_INDEX);
		TweetEntity tweet = this.tweetCache.get(username);
		
		String userImageURL = tweet.getUserId().getProfileImageURL();
		try {
			userImage = ImageIO.read(new URL(userImageURL));
		} catch (Exception e) {
			System.out.println(e.getMessage());
			System.out.println(e.getStackTrace());
		}
		
		tweetTextArea.setText(formatText(tweet));
	}
	
	private String formatText(TweetEntity tweet) {
		UserEntity user = tweet.getUserId();
		return "               " + user.getRealName() + "\n               @" + user.getUsername() + "\n\n\n" + tweet.getText() + "\n\n\n" + digitFormat.format(tweet.getDate());
	}
	
	public void requestTableFocus() {
		this.usersTable.requestFocusInWindow();
	}
	
	public TweetDAO getTweetDAO() {
		return tweetDAO;
	}

	public void setTweetDAO(TweetDAO tweetDAO) {
		this.tweetDAO = tweetDAO;
	}
	
}
