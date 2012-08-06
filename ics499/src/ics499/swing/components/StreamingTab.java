package ics499.swing.components;

import ics499.dataaccess.*;
import ics499.streamingApi.*;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

/**
 * Representation of the Streaming tab.  Allows the User to enter keywords or
 * twitter user names to be tracked.  Displays what is being tracked in jtables
 * 
 * @author Andre Thibodeau
 */




public class StreamingTab {
	
	private JPanel tab;
	private TweetDAO tweetDAO;
	private JComboBox optionList;
	private JComboBox addorDelete;
	private JTextField textBox;
	private JButton startStream;
	private JButton endStream;
	private Streaming streaming;
	private AbstractStreamingTable keywords;
	private AbstractStreamingTable trackedUsersTable;
	
	public TweetDAO getTweetDAO() {
	
		return tweetDAO;
	}
	
	public void setTweetDAO(TweetDAO tweetDAO) {
	
		this.tweetDAO = tweetDAO;
	}
	
	public StreamingTab() {
	
	}
	
		
	public JPanel getTab() {
	
		if (this.tab != null) {
			return this.tab;
		}
		
		JPanel panel = new JPanel();
		
		String[] optionsAddorDelete = { "Track", "Untrack" };
		addorDelete = new JComboBox(optionsAddorDelete);
		addorDelete.setSelectedIndex(0);
		
		panel.add(addorDelete);
		
		String[] options = { "User Name", "Keyword" };
		optionList = new JComboBox(options);
		optionList.setSelectedIndex(0);
		
		panel.add(optionList);
		
		textBox = new JTextField("Enter your Keyword or UserName");
		textBox.setForeground(Color.blue);
		textBox.setColumns(20);
		panel.add(textBox);
		
		JButton enter = new JButton("Enter");
		enter.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
			
				enterEntry();
			}
		});		
		 
		panel.add(enter);
		
		startStream = new JButton("Start Stream");
		startStream.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
			
				startStream();
			}
		});
		
		panel.add(startStream);
		
		endStream = new JButton("End Stream");
		endStream.setEnabled(false);
		endStream.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
			
				endStream();
			}
		});
		
		panel.add(endStream);
		JPanel panel2 = new JPanel();
		
		keywords = new KeywordTable(tweetDAO, this);
		panel2.add(keywords);
		this.trackedUsersTable = new TrackedUserTable(tweetDAO, this);
		panel2.add(trackedUsersTable);
		this.tab = new TabFactory().newStreamingTab(TabFactory.HORIZONTAL,
				panel, panel2, 0d);
		return tab;
	}
	
	private void startStream() {
	
		startStream.setEnabled(false);
		endStream.setEnabled(true);
		streaming = new Streaming(tweetDAO);
		streaming.StartStream();
		
	}
	
	private void endStream() {
	
		startStream.setEnabled(true);
		endStream.setEnabled(false);
		streaming.endStreaming();
	}
	
	private void enterEntry() {
	
		if (textBox.getText() == null) {
			return;
		}
		
		String addorDeleteChoice = (String) this.addorDelete.getSelectedItem();
		String trackedChoice = (String) optionList.getSelectedItem();
		if (addorDeleteChoice.equals("Track")) {
			if (trackedChoice.equals("Keyword")) {
				saveKeywordInfo(textBox.getText(), true);
			} else if (trackedChoice.equals("User Name")) {
				saveUserInfo(textBox.getText(), true);
			} else {
				System.out
						.println("this else should never happen in the entryEntry 1.0");
			}
		} else if (addorDeleteChoice.equals("Untrack")) {
			if (trackedChoice.equals("Keyword")) {
				saveKeywordInfo(textBox.getText(), false);
			} else if (trackedChoice.equals("User Name")) {
				saveUserInfo(textBox.getText(), false);
			} else {
				System.out
						.println("this else should never happen in the entryEntry 2.0");
			}
		}
	}
/**
	public void saveUserInfo(String name, boolean isTracked) {		
	    Twitter twitter = new TwitterFactory().getInstance();
	    try {
	        User users = twitter.showUser(name);
	        if (users != null) {
	            UserEntity newUser = new UserEntity();
	            newUser.setUserId(users.getId());
	            newUser.setIsTracked(isTracked);
	            newUser.setRealName(users.getName());
	            newUser.setUsername(users.getScreenName());
	            tweetDAO.save(newUser);
	            
	            if (isTracked) {
	                this.trackedUsersTable.newTracked(users.getScreenName());
	            } else {
	                this.trackedUsersTable.setToFalse(users.getScreenName());
	            }
	        } else {
	            // todo print out user doesnt exist
	        }
	    } catch (TwitterException x) {
	        x.printStackTrace();
	    }
	}
**/
	public void saveUserInfo(String name, boolean isTracked) {
	    /**
		Twitter twitter = new TwitterFactory().getInstance();
		try {
			User users = twitter.showUser(name);
			if (users != null) {
				UserEntity newUser = new UserEntity();
				newUser.setUserId(users.getId());
				newUser.setIsTracked(isTracked);
				newUser.setRealName(users.getName());
				newUser.setUsername(users.getScreenName());
				newUser.setDescription(users.getDescription());
				newUser.setProfileImageURL(users.getProfileImageURL()
						.toString());
				newUser.setCreated(users.getCreatedAt());
				tweetDAO.save(newUser);
				
				if (isTracked) {
					this.trackedUsersTable.newTracked(name);
				} else {
					this.trackedUsersTable.setToFalse(name);
				}
			} else {
				// todo print out user doesnt exist
			}
		} catch (TwitterException x) {
			x.printStackTrace();
		}
		**/
	    
	    boolean isUser = tweetDAO.saveUser(name, isTracked);
	    
	    if (!isUser) {
	        return;
	    }
	    
	    if (isTracked) {
	        this.trackedUsersTable.newTracked(name);
	    } else {
	        this.trackedUsersTable.setToFalse(name);
	    }	  	    
	}
	
	public void saveKeywordInfo(String keyword, boolean isTracked) {
	/**
		KeywordEntity keywordSave = new KeywordEntity();
		keywordSave.setKeyword(keyword.toLowerCase());
		keywordSave.setIsTracked(isTracked);
		tweetDAO.save(keywordSave);
		**/
	    tweetDAO.saveKeyword(keyword, isTracked);
		if (isTracked) {
			keywords.newTracked(keyword);
		} else {
			this.keywords.setToFalse(keyword);
		}
	}
}
