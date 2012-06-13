package ics499.streamingApi;

import ics499.dataaccess.*;

import java.io.*;

import twitter4j.*;
import twitter4j.auth.*;


public class Streaming {
    private StatusListener listener;
    private FilterQuery filterQuery;
    private TwitterStream twitterStream;
    
    //unnecessary change for git to seem like its different
    
    public Streaming(long[] ids) {
        filterQuery = new FilterQuery();      
        filterQuery.follow(ids);
        StartStream();
    }
    
    public Streaming (String[] keyWords) {
        filterQuery = new FilterQuery();
        filterQuery.track(keyWords);  
        StartStream();
    }
    
    public Streaming (long[] ids, String[] keyWords) {
        filterQuery = new FilterQuery();
        filterQuery.track(keyWords);
        filterQuery.follow(ids);
        StartStream();
    }
    
    private void StartStream() {
        listener = new Listener();
        twitterStream = new TwitterStreamFactory().getInstance();
        twitterStream.setOAuthConsumer("qnPopimAW5QlVDbQePHwg", "kucxzsSaFRp5hEW3LHr0PG0v70PHqgLa8SYSJl5XY");
        AccessToken accessToken = new AccessToken("511290664-icwOTWh98PYqUCgoSsuYpkr1tmTxuxLJ5Ax72uwv", "LY84Y8qHrzVNtWDMCWu8MxqnmffqYf415gTAkwKlQk");
        twitterStream.setOAuthAccessToken(accessToken);
        twitterStream.addListener(listener);
        twitterStream.filter(filterQuery);
    }
    
    public static void main(String[] args) throws TwitterException, IOException{
        String[] string = {"Obama", "Romney"};
        Streaming stream = new Streaming(string);
    }
     
    private class Listener implements StatusListener {

        @Override
        public void onException(Exception arg0) {
        }

        @Override
        public void onDeletionNotice(StatusDeletionNotice arg0) {
        }

        @Override
        public void onScrubGeo(long arg0, long arg1) {
        }

        @Override
        public void onStatus(Status status) {           
            System.out.println(status.getUser().getName() + " : " + status.getText() +status.getCreatedAt());        
            converter(status);           
        }

        @Override
        public void onTrackLimitationNotice(int arg0) {
        }
        
        private void converter(Status status) {
            UserEntity user = new UserEntity();
            user.setRealName(status.getUser().getName());
            user.setUsername(status.getUser().getScreenName());
            user.setUserId(status.getUser().getId());
            TweetEntity tweet = new TweetEntity();
            tweet.setTweetId(status.getId());
            tweet.setUserId(user);
            tweet.setText(status.getText());
            tweet.setDate(status.getCreatedAt());
            tweet.setIsRetweet(status.isRetweet());
            tweet.setRetweetCount(status.getRetweetCount());
            TweetDAO database = new TweetDAO();
            database.save(tweet);
        }
    }
}
