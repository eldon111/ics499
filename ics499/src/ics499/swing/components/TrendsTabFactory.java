package ics499.swing.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.Box;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.border.LineBorder;

/**
 * Factory for TrendsTab.  All trend tabs in the application will have get
 * their main layout from here
 * 
 * @author Felix Maina
 */
public class TrendsTabFactory {
	
	public static final String REFRESH_TEXT = "Refresh";
	
	public JPanel newTwitterTab(int orientation, JComponent firstPanel, JComponent secondPanel) {
		if (
		!(firstPanel instanceof JPanel) && !(firstPanel instanceof JScrollPane)||
		!(secondPanel instanceof JPanel) && !(secondPanel instanceof JScrollPane) ){
			
			throw new RuntimeException("Twitter Tabs may only be instantiated with JTable or JScrollPane instances");
		}
		
		// Main Tab to return
		JPanel tab = new JPanel();

		// SET TAB PROPERTIES
		tab.setBorder(new LineBorder(new Color(51, 153, 255)));
		tab.setLayout(new BorderLayout(0, 0));
		
		// SET SPLITPANE PROPERTIES
		JSplitPane splitPane = new JSplitPane();
		splitPane.setResizeWeight(0.5);		
		splitPane.setLeftComponent(firstPanel);
		splitPane.setRightComponent(secondPanel);		
		
		tab.add(splitPane);		
		
		// padding on East and West
		Component rigidAreaEast = Box.createRigidArea(new Dimension(8, 20));
		tab.add(rigidAreaEast, BorderLayout.EAST);
		
		Component rigidAreaWest = Box.createRigidArea(new Dimension(8, 20));
		tab.add(rigidAreaWest, BorderLayout.WEST);
		
		
		// North Horizontal Box to hold export button
		Box horizontalBoxNorth = Box.createHorizontalBox();
		tab.add(horizontalBoxNorth, BorderLayout.NORTH);
		
		Component rigidAreaNorthBox = Box.createRigidArea(new Dimension(10, 20));
		horizontalBoxNorth.add(rigidAreaNorthBox);
		
		Component horizontalGlueNorthBox = Box.createHorizontalGlue();
		horizontalBoxNorth.add(horizontalGlueNorthBox);
		
		
		Component rigidAreaNorthBox_2 = Box.createRigidArea(new Dimension(10, 20));
		horizontalBoxNorth.add(rigidAreaNorthBox_2);
		

		// south horizontal box to hold pagination buttons
		Box horizontalBoxSouth = Box.createHorizontalBox();
		horizontalBoxSouth.setPreferredSize(new Dimension(0, 40));
		
		Component rigidAreaSouthBox = Box.createRigidArea(new Dimension(13, 20));
		horizontalBoxSouth.add(rigidAreaSouthBox);
		tab.add(horizontalBoxSouth, BorderLayout.SOUTH);
		
		
		Component horizontalGlueSouthBox = Box.createHorizontalGlue();
		horizontalBoxSouth.add(horizontalGlueSouthBox);
		
				
		Component rigidAreaSouthBox_2 = Box.createRigidArea(new Dimension(10, 20));
		horizontalBoxSouth.add(rigidAreaSouthBox_2);
		
		
		return tab;
	}

}
