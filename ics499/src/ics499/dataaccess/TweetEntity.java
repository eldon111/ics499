package ics499.dataaccess;

import java.util.Date;

/**
 * Represents a tweet database entity (for testing purposes only)
 * @author Ryan
 *
 */
public class TweetEntity {
	
	private long id;
	private UserEntity userId;
	private String text;
	private Date date;
	private Boolean isRetweet;
	private long retweetCount;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public Boolean getIsRetweet() {
		return isRetweet;
	}
	public void setIsRetweet(Boolean isRetweet) {
		this.isRetweet = isRetweet;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public long getRetweetCount() {
		return retweetCount;
	}
	public void setRetweetCount(long retweetCount) {
		this.retweetCount = retweetCount;
	}
	public UserEntity getUserId() {
		return userId;
	}
	public void setUserId(UserEntity userId) {
		this.userId = userId;
	}	
}
