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
        
    public void newTracked (String tracked) {        
        Iterator<String> iterator = nameList.iterator();
        while (iterator.hasNext()) {
            if(iterator.next().equals(tracked)) {
                return;
            }
        }
        nameList.add(tracked);
        String[] keywordArray = { tracked, "true" };
        tableModel.addRow(keywordArray);        
    }    
    
    public void setToFalse(String tracked) {
        for (int i = 0; i < nameList.size(); i++) {
            if (nameList.get(i).equalsIgnoreCase(tracked)) {
                if (columnName[0].equals("UserName")) {
                    tableModel.removeRow(i);
                    nameList.remove(i);
                } else {
                    tableModel.setValueAt("false", i, 1);
                }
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
