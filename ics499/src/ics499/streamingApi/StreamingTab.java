package ics499.streamingApi;

import ics499.dataaccess.*;
import ics499.swing.components.*;

import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import twitter4j.*;

public class StreamingTab {

    private JPanel tab;   
    private TweetDAO tweetDAO;
    private JComboBox optionList;
    private JTextField textBox;
    private JButton startStream;
    private JButton endStream;
    private Streaming streaming;
    
    public TweetDAO getTweetDAO() {
        return tweetDAO;
    }


    public void setTweetDAO(TweetDAO tweetDAO) {
        this.tweetDAO = tweetDAO;
    }

    
    public StreamingTab () {
        
    }
    
    public JPanel getTab() {
        JPanel panel = new JPanel();
        
        String[] options = { "User Name", "Keyword"};
        optionList = new JComboBox(options);
        optionList.setSelectedIndex(0);       
                
        panel.add(optionList);
        
        textBox = new JTextField("Enter your Keyword or UserName");
        textBox.setColumns(20);
        panel.add(textBox);
        
        JButton enter = new JButton("Enter");
        enter.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                enterEntry();
            }
        });
        
        panel.add(enter);
        
        startStream = new JButton("Start Stream");
        startStream.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                startStream();
            }
        });
        
        panel.add(startStream);
        
        endStream = new JButton("End Stream");
        endStream.setEnabled(false);
        endStream.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                endStream();
            }
        });
        
        panel.add(endStream);
        
        
        
        List<KeywordEntity> keywords = tweetDAO.findAllTrackedKeywords();
        String[][] keywordArray = new String[keywords.size()][1];
        int i = 0;
        for (KeywordEntity keyword: keywords) {
            keywordArray[i][0] = keyword.getKeyword();
            i++;
        }
        String [] names = {"Keywords"};
        JTable table = new JTable (keywordArray, names);
        
        
        
        
        
      
        JPanel tablePanel = new JPanel();
        tablePanel.add(table);
        this.tab = new TabFactory().newTwitterTab(TabFactory.HORIZONTAL, panel, tablePanel, 0.8);
        return tab;
    }
    
    
    private void startStream() {
        startStream.setEnabled(false);
        endStream.setEnabled(true);
        streaming = new Streaming(tweetDAO);        
        streaming.StartStream();
        
    }
    
    private void endStream() {
        startStream.setEnabled(true);
        endStream.setEnabled(false);
        streaming.endStreaming();
    }
    
    private void enterEntry() {
        
        if (textBox.getText() == null) {
            return;
        }        
        
        String choice = (String) optionList.getSelectedItem();
        if (choice.equals("Keyword")) {
            KeywordEntity keyword = new KeywordEntity();
            keyword.setKeyword(textBox.getText());  
            keyword.setIsTracked(true);
            tweetDAO.save(keyword);
        } else if (choice.equals("User Name")){
            choiceUserName();
                       
        } else {
            System.out.println("this else should never happen in the entryEntry");
        }
    }
    
    private void choiceUserName() {
        List<UserEntity> user = tweetDAO.findUser(textBox.getText());
        
        if (user.size() != 0) {
            UserEntity tempUser = new UserEntity();
            tempUser = user.get(0);
            tempUser.setIsTracked(true);
            tweetDAO.save(tempUser);
        } else {
            Twitter twitter = new TwitterFactory().getInstance();
            List<Status> statuses;
            try {
                User users = twitter.showUser(textBox.getText());              
                if( users != null) {
                    UserEntity newUser = new UserEntity();
                    newUser.setUserId(users.getId());
                    newUser.setIsTracked(true);
                    newUser.setRealName(users.getName());
                    newUser.setUsername(users.getScreenName());
                    tweetDAO.save(newUser);
                } else {
                    //todo print out user doesnt exist
                }
            } catch ( TwitterException x ) {
                x.printStackTrace();
            }
        }   
    }
}
