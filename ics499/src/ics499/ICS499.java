package ics499;

import java.util.List;

import twitter4j.*;

public class ICS499 {

	/**
	 * @param args
	 * @throws TwitterException 
	 */
	public static void main(String[] args) throws TwitterException {

	    Twitter twitter = new TwitterFactory().getInstance();
	    List<Status> statuses = twitter.getPublicTimeline();
	    
	    System.out.println("Showing 20 recent timeline from twitter.");
	    
	    for (Status status : statuses) {
	        System.out.println(status.getUser().getName() + ":" +
	                           status.getText());
	    }

	}

}
