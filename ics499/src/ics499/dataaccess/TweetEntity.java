package ics499.dataaccess;

/**
 * Represents a tweet database entity (for testing purposes only)
 * @author Ryan
 *
 */
public class TweetEntity {
	
	private int id;
	private String text;
	private String userName;
	private Boolean isRetweet;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public Boolean getIsRetweet() {
		return isRetweet;
	}
	public void setIsRetweet(Boolean isRetweet) {
		this.isRetweet = isRetweet;
	}
	
}
