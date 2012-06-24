package ics499.dataaccess;

/**
 * A table to represent the many-to-many relationship between keywords and tweets
 * @author Eldon
 *
 */
public class KeywordTweetEntity {

	private long KT_ID;
	private TweetEntity tweetId;
	private KeywordEntity keyword;

	public long getKT_ID() {
		return KT_ID;
	}

	public void setKT_ID(long kT_ID) {
		KT_ID = kT_ID;
	}

	public KeywordEntity getKeyword() {
		return keyword;
	}

	public void setKeyword(KeywordEntity keyword) {
		this.keyword = keyword;
	}

	public TweetEntity getTweetId() {
		return tweetId;
	}

	public void setTweetId(TweetEntity id) {
		this.tweetId = tweetId;
	}
}
