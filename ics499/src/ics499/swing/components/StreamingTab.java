package ics499.swing.components;

import ics499.dataaccess.KeywordEntity;
import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.UserEntity;
import ics499.streamingApi.Streaming;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import twitter4j.Status;
import twitter4j.Twitter;
import twitter4j.TwitterException;
import twitter4j.TwitterFactory;
import twitter4j.User;

public class StreamingTab {

	private JPanel tab;
	private TweetDAO tweetDAO;
	private JComboBox<String> optionList;
	private JTextField textBox;
	private JButton startStream;
	private JButton endStream;
	private Streaming streaming;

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
		optionList = new JComboBox<String>(options);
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

		this.tab = new TabFactory().newStreamingTab(TabFactory.HORIZONTAL,
				panel, new JPanel(), 0d);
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
			KeywordEntity keyword = new KeywordEntity();
			keyword.setKeyword(textBox.getText());
			keyword.setIsTracked(true);
			tweetDAO.save(keyword);
		} else if (choice.equals("User Name")) {
			choiceUserName();

		} else {
			System.out
					.println("this else should never happen in the entryEntry");
		}
	}

	private void choiceUserName() {
		List<UserEntity> user = tweetDAO.findUser(textBox.getText());

		if (user.size() != 0) {
			UserEntity tempUser = new UserEntity();
			tempUser = user.get(0);
			tempUser.setIsTracked(true);
			tweetDAO.save(tempUser);
		} else {
			Twitter twitter = new TwitterFactory().getInstance();
			List<Status> statuses;
			try {
				User users = twitter.showUser(textBox.getText());
				if (users != null) {
					UserEntity newUser = new UserEntity();
					newUser.setUserId(users.getId());
					newUser.setIsTracked(true);
					newUser.setRealName(users.getName());
					newUser.setUsername(users.getScreenName());
					tweetDAO.save(newUser);
				} else {
					// todo print out user doesnt exist
				}
			} catch (TwitterException x) {
				x.printStackTrace();
			}
		}

	}
}
