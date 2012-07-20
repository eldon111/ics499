package ics499.swing.components;

import ics499.dataaccess.*;
import ics499.streamingApi.*;

import java.awt.event.*;

import javax.swing.*;

import twitter4j.*;

public class StreamingTab {

	private JPanel tab;
	private TweetDAO tweetDAO;
	private JComboBox optionList;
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

		String[] options = { "User Name", "Keyword" };
		optionList = new JComboBox(options);
		optionList.setSelectedIndex(0);

		panel.add(optionList);

		textBox = new JTextField("Enter your Keyword or UserName");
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
		
		keywords = new KeywordTable(tweetDAO);
		panel2.add(keywords);
		this.trackedUsersTable = new TrackedUserTable(tweetDAO);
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

		String choice = (String) optionList.getSelectedItem();
		if (choice.equals("Keyword")) {
			saveKeywordToTrue(textBox.getText());
		} else if (choice.equals("User Name")) {
			saveUserToTrue(textBox.getText());
		} else {
			System.out.println("this else should never happen in the entryEntry");
		}
	}

	public void saveUserToTrue(String name) {		
	    Twitter twitter = new TwitterFactory().getInstance();
	    try {
	        User users = twitter.showUser(name);
	        if (users != null) {
	            UserEntity newUser = new UserEntity();
	            newUser.setUserId(users.getId());
	            newUser.setIsTracked(true);
	            newUser.setRealName(users.getName());
	            newUser.setUsername(users.getScreenName());
	            tweetDAO.save(newUser);
	            this.trackedUsersTable.newTracked(name);
	        } else {
	            // todo print out user doesnt exist
	        }
	    } catch (TwitterException x) {
	        x.printStackTrace();
	    }
	}
	
	public void saveKeywordToTrue(String keyword) {
	    KeywordEntity keywordSave = new KeywordEntity();
        keywordSave.setKeyword(keyword);
        keywordSave.setIsTracked(true);
        tweetDAO.save(keywordSave);
        keywords.newTracked(keyword);
	}
}

