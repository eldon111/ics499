package ics499;

import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.TweetEntity;
import ics499.dataaccess.UserEntity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import twitter4j.Paging;
import twitter4j.Query;
import twitter4j.QueryResult;
import twitter4j.Status;
import twitter4j.Tweet;
import twitter4j.Twitter;
import twitter4j.TwitterException;
import twitter4j.TwitterFactory;

public class TwitterManager {
	
	Twitter twitter;
	Query query;
	private String searchStatement;
		
	
	
	public TwitterManager() {
		twitter = new TwitterFactory().getInstance();		
				
	}
	
	public void setQueryStatement(){
		query  = new Query(searchStatement);
	}
	
	public void setTweetsPerPage(int tweetsPerPage){		
		query.setRpp(tweetsPerPage);		
	}
	
	public void setPagesToReturn(int pagesWithTweets){
		query.setPage(pagesWithTweets);
	}
	
	public void setSince(String since){
		query.setSince(since);
	}
	
	public void setUntil(String until){
		query.setUntil(until);
	}
	
	public int querySize(){
		QueryResult result = null;
		try {
			result = twitter.search(query);
		} catch (TwitterException e) {
			e.printStackTrace();
		}
		return result.getTweets().size() ;
	}
	
	public void queryResult(){
		
		QueryResult result = null;
		try {
			result = twitter.search(query);
		} catch (TwitterException e) {
			e.printStackTrace();
		}
		
		for (Tweet tweet : result.getTweets()) {
		System.out.println("text : " + tweet.getText());
		//return tweet.getText();
		}
		
		//return null;
		
	}
	
	public void setSearchWithHash(String st){
		String str = "#"+st;
		setSearchStatement(str);
	}
	
	public void setSearchWithAt(String st){
		String str = "@"+st;
		setSearchStatement(str);
	}
	
	
	public void setSearchFrom(String st){
		String str = "from:"+st;
		setSearchStatement(str);
	}
	
	public void setSearchTo(String st){
		String str = "to:"+st;
		setSearchStatement(str);
	}
	
	public void setSearchNear(String st,String place){
		String str = st+"near:"+place;
		setSearchStatement(str);
	}	
	
	
	
	public void requestLogin(String username, String password) {
		twitter.setOAuthConsumer(username, password);
	}
	
	
	
	public List<Status> getAllTweetsFrom(String tweeter) {
		List<Status> list = new ArrayList<Status>();
		//Twitter twitter = new TwitterFactory().getInstance();
		int numOfTweets = 0;
		int numPerPage = 200; // arbitrary, but apparently capped at 200
		
		Paging paging = new Paging();
		paging.setCount(numPerPage);
		
		try {
			numOfTweets = twitter.showUser(tweeter).getStatusesCount();
			System.out.println(numOfTweets);
			//list = twitter.getUserTimeline(tweeter, paging);
			
			List<Status> tmp;
			while ((tmp = twitter.getUserTimeline(tweeter, paging)).size() > 1) {
				System.out.print("Calls remaining: " + twitter.getRateLimitStatus().getRemainingHits());
				System.out.print(" / " + twitter.getRateLimitStatus().getHourlyLimit());
				System.out.println(" - Reset time: " + twitter.getRateLimitStatus().getResetTime());
				
				if (paging.getMaxId() > 0)
					tmp.remove(0); // get rid of first returned tweet (duplicate because of max_id)
				
				list.addAll(tmp);
				//paging.setMaxId(tmp.get(tmp.size() - 1).getId());
				//paging = new Paging();
				if (tmp.size() > 0)
					paging.setMaxId(tmp.get(tmp.size() - 1).getId());
				//paging.setPage(-1);
			}
		} catch (TwitterException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	public String searchApi(String queryString, Boolean englishOnly) {
		Query query = new Query(queryString);
		
		if (englishOnly) {
			query.setLang("en");
		}
		query.setPage(1);
		query.setRpp(100);
		
	    QueryResult result = null;
	    String tweetString = "";
	    int count = 0;
	    
		try { 
			while (((result = twitter.search(query) ).getTweets().size() > 0) && count < 1500){
				
				List<Tweet> tweets = result.getTweets();
				for (Tweet tweet : tweets) {
					count++;
					tweetString += count + ".  " + tweet.getCreatedAt() + " - " + tweet.getFromUser()  + " - " + tweet.getText() + "\n";
				}

				query.setPage(query.getPage() + 1);
				
			}
		} catch (TwitterException e) {
			e.printStackTrace();
		}
		
	    return tweetString;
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
	        
	        UserEntity userEntity = new UserEntity();
	        userEntity.setUserId(status.getUser().getId());
	        userEntity.setRealName(status.getUser().getName());
	        userEntity.setUsername(status.getUser().getScreenName());
	        
	        // Test Hibernate connectivity
	        TweetEntity tweetEntity = new TweetEntity();
	        tweetEntity.setId(status.getId());
	        tweetEntity.setUserId(userEntity);
	        tweetEntity.setDate(status.getCreatedAt());
	        tweetEntity.setText(status.getText());
	        tweetEntity.setIsRetweet(status.isRetweet());
	        tweetEntity.setRetweetCount(status.getRetweetCount());
	        
	        userEntity.addTweet(tweetEntity);
	        
	        tweetDAO.save(userEntity);
	        tweetDAO.save(tweetEntity);
	    }
	}
	
	/**
	 * Calls the Twitter API to see how close we are to our limit
	 * @return The number of hits we have left this hour
	 */
	private int checkAPILimit() {
		int hitsLeft = 0;
		Date resetTime = new Date();
		
		try {
			hitsLeft = twitter.getRateLimitStatus().getRemainingHits();
			resetTime = twitter.getRateLimitStatus().getResetTime();
		} catch (TwitterException e) {
			e.printStackTrace();
		}
		
		System.out.print("Hits left: " + hitsLeft);
		System.out.println(" - Reset time: " + resetTime);
				
		return hitsLeft;
	}

	public String getSearchStatement() {
		return searchStatement;
	}

	public void setSearchStatement(String searchStatement) {
		this.searchStatement = searchStatement;
	}
	
	private void saveToDb(List<Status> statuses) {
		for (Status status : statuses) {
			saveToDb(status);
		}
	}
	
	private void saveToDb(Status status) {
		// Start Spring Context and instantiate DAOs
		ApplicationContext context = new ClassPathXmlApplicationContext("ics499/application-context.xml");
		TweetDAO tweetDAO = (TweetDAO)context.getBean("tweetDAO");
				
		UserEntity userEntity = new UserEntity();
        userEntity.setUserId(status.getUser().getId());
        userEntity.setRealName(status.getUser().getName());
        userEntity.setUsername(status.getUser().getScreenName());
        
        // Test Hibernate connectivity
        TweetEntity tweetEntity = new TweetEntity();
        tweetEntity.setId(status.getId());
        tweetEntity.setUserId(userEntity);
        tweetEntity.setDate(status.getCreatedAt());
        tweetEntity.setText(status.getText());
        tweetEntity.setIsRetweet(status.isRetweet());
        tweetEntity.setRetweetCount(status.getRetweetCount());
        
        userEntity.addTweet(tweetEntity);
        
        tweetDAO.save(userEntity);
        tweetDAO.save(tweetEntity);
	}
	
	public static void main(String[] args) {
		
		TwitterManager ar = new TwitterManager();
		
		
		ar.setSearchWithHash("vegas");
		ar.setQueryStatement();
		ar.setTweetsPerPage(100);
		ar.setPagesToReturn(3);
		
		System.out.println(""+ar.querySize());
		ar.queryResult();
		
		}
}
