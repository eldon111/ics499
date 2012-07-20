package ics499.streamingApi;

import ics499.dataaccess.*;

import java.util.*;

public class KeywordTable extends AbstractStreamingTable{
    
    public KeywordTable (TweetDAO tweetDAO) {
        this.tweetDAO = tweetDAO;
        accessDAO();
        this.setupJPanel();
    }
 
    private void accessDAO (){  
        nameList = new ArrayList<String>();
        List<KeywordEntity> keywords = tweetDAO.findAllKeywords();
        name = new String[keywords.size()][2];
        for (int i = 0; i < keywords.size(); i ++) {
            name[i][0] = keywords.get(i).getKeyword();
            name[i][1] = "" + keywords.get(i).getIsTracked();
            nameList.add(keywords.get(i).getKeyword());
            }
        
        String[] columnNameTemp = {"Keyword", "isTracked"};
        columnName = columnNameTemp;
    }
    
    
    /**
    private String[][] name;
    private List<String> nameList;
    private Boolean[] isTracked;
    private JTable keywordTable; 
    private TweetDAO tweetDAO;
    private DefaultTableModel tableModel;
    
    public KeywordTable(TweetDAO tweetDAO) {
        nameList = new ArrayList<String>();
        this.tweetDAO = tweetDAO;
        List<KeywordEntity> keywords = tweetDAO.findAllKeywords();
        name = new String[keywords.size()][2];
        for (int i = 0; i < keywords.size(); i ++) {
            name[i][0] = keywords.get(i).getKeyword();
            name[i][1] = "" + keywords.get(i).getIsTracked();
            nameList.add(keywords.get(i).getKeyword());
            }
        
        String[] columnName = {"Keyword", "isTracked"};
        
        tableModel = new DefaultTableModel(name, columnName);
        keywordTable = new JTable(tableModel) {
            
            @Override
            public boolean isCellEditable(int rowIndex, int colIndex) {
                return false;
            }
        };
        
        keywordTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        keywordTable.setRowHeight(23);
        keywordTable.setShowGrid(false);
        keywordTable.setShowVerticalLines(true);
        keywordTable.setShowHorizontalLines(true);
        keywordTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.add(new JScrollPane(keywordTable));    
    }
    
    public JPanel getPanel() {
        return this;
    }
    
    public void newKeyword (String keyword) {        
        Iterator<String> iterator = nameList.iterator();
        while (iterator.hasNext()) {
            if(iterator.next().equals(keyword)) {
                return;
            }
        }
        nameList.add(keyword);
        String[] keywordArray = { keyword, "true" };
        tableModel.addRow(keywordArray);        
    }    
    
    public void setToFalse(String keyword) {
        for (int i = 0; i < nameList.size(); i++) {
            if (nameList.get(i).equals(keyword)) {
                tableModel.setValueAt("false", i, 1);
                return;
            }
        }
        //todo print that this element was not being tracked
    }
    
    private void accessDAO (){       
    }
    
    **/
}
