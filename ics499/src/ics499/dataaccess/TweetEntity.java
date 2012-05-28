package ics499.dataaccess;

import java.util.Date;

/**
 * Represents a tweet database entity (for testing purposes only)
 * @author Ryan
 *
 */
public class TweetEntity {
	
	private long id;
	private String text;
	private Date date;
	private String username;
	private Boolean isRetweet;
	
	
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
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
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
	
}
