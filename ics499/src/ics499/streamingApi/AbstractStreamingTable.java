package ics499.streamingApi;

import ics499.dataaccess.*;
import ics499.swing.components.*;

import java.awt.*;
import java.awt.event.*;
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
    protected StreamingTab streamingTab;
    private AbstractStreamingTable thisTable;
    
    public void newTracked (String tracked) {        
        
        for (int i = 0; i < nameList.size(); i++) {
            if (nameList.get(i).equalsIgnoreCase(tracked)) {
                if (this instanceof KeywordTable){
                    tableModel.setValueAt("true", i, 1);
                } else {
                    System.out.println("Unreachable else in AbstractStreamingTable 2.0");
                }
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
                if (this instanceof TrackedUserTable  /** columnName[0].equals("UserName")**/) {
                    tableModel.removeRow(i);
                    nameList.remove(i);
                } else if (this instanceof KeywordTable){
                    tableModel.setValueAt("false", i, 1);
                } else {
                    System.out.println("Unreachable else in AbstractStreamingTable 1.0");
                }
                return;
                
            }
        }
        //todo print that this element was not being tracked
    } 
    
    public void setupJPanel() { 
        thisTable = this;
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
        keywordTable.addMouseListener( new MouseAdapter()
        {
            public void mouseClicked( MouseEvent e )
            {
                // Left mouse click
                if ( SwingUtilities.isLeftMouseButton( e ) )
                {
                    // Do something
                }
                // Right mouse click
                else if ( SwingUtilities.isRightMouseButton( e ))
                {
                    // get the coordinates of the mouse click
                    Point p = e.getPoint();
         
                    // get the row index that contains that coordinate
                    int rowNumber = keywordTable.rowAtPoint( p );
         
                    // Get the ListSelectionModel of the JTable
                    ListSelectionModel model = keywordTable.getSelectionModel();
         
                    // set the selected interval of rows. Using the "rowNumber"
                    // variable for the beginning and end selects only that one row.
                    model.setSelectionInterval( rowNumber, rowNumber );
                                    
                    PopUpDemo menu = new PopUpDemo(rowNumber);
                    menu.show(e.getComponent(), e.getX(), e.getY());

                    
                }
            }
        });
        
        this.add(new JScrollPane(keywordTable));
    }

class PopUpDemo extends JPopupMenu {
    JMenuItem anItem;
    String keyword;
    boolean isTrue;
    
    public PopUpDemo(int rowNumber){
        keyword = (String)keywordTable.getValueAt(rowNumber, 0);
        String isTrueString = (String)keywordTable.getValueAt(rowNumber, 1);
        if (isTrueString.equalsIgnoreCase("true")) {
            anItem = new JMenuItem("false");
            isTrue = false;
        } else {
            anItem = new JMenuItem("true");
            isTrue = true;
        }      
        
        add(anItem);
        
        anItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                 changeMenu();           
            }
        });
    }
    
    private void changeMenu() {
        if (thisTable instanceof KeywordTable) {
            streamingTab.saveKeywordInfo(keyword, isTrue);
        } else if (thisTable instanceof TrackedUserTable) {
            streamingTab.saveUserInfo(keyword, isTrue);
        }
    }
}
}
