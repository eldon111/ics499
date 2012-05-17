package ics499;

import java.util.List;
import java.util.Properties;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import ics499.dataaccess.TweetEntity;
import ics499.dataaccess.TweetDAO;

import twitter4j.*;

public class ICS499 {

	/**
	 * @param args
	 * @throws TwitterException 
	 */
	public static void main(String[] args) throws TwitterException {
		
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
		
		JFrame frame = new JFrame();
		frame.setVisible(true);
	}

}
