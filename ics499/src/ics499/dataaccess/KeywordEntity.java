package ics499.dataaccess;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a tracked keyword database entry
 * @author Eldon
 *
 */
public class KeywordEntity {

	private String keyword;
	private Set<KeywordTweetEntity> keywordTweets;

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public Set<KeywordTweetEntity> getKeywordTweets() {
		return keywordTweets;
	}

	public void setKeywordTweets(Set<KeywordTweetEntity> keywordTweets) {
		this.keywordTweets = keywordTweets;
	}
	
	public void addKeywordTweet(KeywordTweetEntity keywordTweet) {
		if (keywordTweets == null)
			keywordTweets = new HashSet<KeywordTweetEntity>();
		keywordTweets.add(keywordTweet);
	}
}
