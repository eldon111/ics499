package ics499;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.LayoutManager;
import java.awt.LayoutManager2;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Properties;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import ics499.dataaccess.TweetEntity;
import ics499.dataaccess.TweetDAO;

import twitter4j.*;

public class ICS499 implements ActionListener {
	
	JFrame frame;
	JButton button;
	JButton btnOldTweets;
	JLabel label;
	JTextField text;
	JTextArea area;
	JScrollPane scroll;

	/**
	 * @param args
	 * @throws TwitterException 
	 * 
	 */
	public static void main(String[] args) {
	    ICS499 ics = new ICS499();
	}
	
	public ICS499() {
		try {
		    for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
		        if ("Nimbus".equals(info.getName())) {
		            UIManager.setLookAndFeel(info.getClassName());
		            break;
		        }
		    }
		} catch (Exception e) {
		    // If Nimbus is not available, you can set the GUI to another look and feel.
		}
		
		frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(800, 500);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new FlowLayout());
		frame.setResizable(false);
		
		button = new JButton("Show 20 recent tweets");
		button.addActionListener(this);
		frame.add(button);
		
		btnOldTweets = new JButton("Show 200 tweets from specific tweeter");
		btnOldTweets.addActionListener(this);
		frame.add(btnOldTweets);
		
		label = new JLabel("Tweeter:");
		frame.add(label);
		
		text = new JTextField("nathanfillion");
		frame.add(text);
		
		area = new JTextArea();
		scroll = new JScrollPane(area);
		scroll.setPreferredSize(new Dimension(750, 400));
		frame.add(scroll);
		
		frame.setVisible(true);
		
		try {
			printTweets();
		} catch (TwitterException e) {
			e.printStackTrace();
		}
	}
	
	public String getOldTweetsAsString(String tweeter, int page, int numPerPage) {
		if (numPerPage > 200) {
			numPerPage = 200;
		}
		
		Twitter twitter = new TwitterFactory().getInstance();
	    List<Status> statuses = null;
	    
	    Paging paging = new Paging(page, numPerPage);
	    
		try {
			statuses = twitter.getUserTimeline(tweeter, paging);
			//statuses = twitter.getPublicTimeline();
		} catch (TwitterException e) {
			e.printStackTrace();
		}
		
	    String tweets = "";
	    String tweeterName = statuses.get(0).getUser().getName();
	    int i = (paging.getPage() - 1) * 200 + 1;
	    for (Status status : statuses) {
	        tweets += i++ + " " + status.getText() + "\n";
	    }
	    
	    return (tweets.equals("") ? "No results found" : tweeterName + "\n\n" + tweets);
	}
	
	public String getTweetsAsString() {
		// Test Twitter API 
		Twitter twitter = new TwitterFactory().getInstance();
	    List<Status> statuses = null;
	    
		try {
			statuses = twitter.getPublicTimeline();
		} catch (TwitterException e) {
			e.printStackTrace();
		}
		
	    String tweets = "";
	    for (Status status : statuses) {
	        tweets += status.getUser().getName() + ":  " +status.getText() + "\n";
	    }
	    
	    return tweets;
	}
	
	public void printTweets() throws TwitterException{
		// Start Spring Context and instantiate DAOs
		ApplicationContext context = new ClassPathXmlApplicationContext("ics499/application-context.xml");
		TweetDAO tweetDAO = (TweetDAO)context.getBean("tweetDAO");

		// Test Twitter API 
		Twitter twitter = new TwitterFactory().getInstance();
	    List<Status> statuses = twitter.getPublicTimeline();
	    
	    System.out.println("Showing 20 recent timeline from twitter.");
	    
	    for (Status status : statuses) {
	        System.out.println(status.getUser().getName() + ":" +
	                           status.getText());
	        
	        // Test Hibernate connectivity
	        TweetEntity tweetEntity = new TweetEntity();
	        tweetEntity.setText(status.getText());
	        tweetEntity.setUserName(status.getUser().getName());
	        tweetEntity.setIsRetweet(status.isRetweet());
	        
	        tweetDAO.save(tweetEntity);
	    }
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == button) {
			area.setText(getTweetsAsString());
		}
		
		if (e.getSource() == btnOldTweets) {
			area.setText(getOldTweetsAsString(text.getText(), 1, 200));
		}
	}

}
