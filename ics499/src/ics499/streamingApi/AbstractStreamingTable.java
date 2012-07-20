package ics499.streamingApi;

import ics499.dataaccess.*;

import java.awt.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.table.*;

public abstract class AbstractStreamingTable extends JPanel{
    protected List<String> nameList;
    private DefaultTableModel tableModel;
    protected String[] columnName;
    protected String[][] name;
    protected TweetDAO tweetDAO;
    protected JTable keywordTable; 
    
    public void newTracked (String keyword) {        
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
    
    public void setupJPanel() {       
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
}
