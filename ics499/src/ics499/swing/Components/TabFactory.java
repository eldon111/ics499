package ics499.swing.Components;

import ics499.swing.ApplicationWindow;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class TabFactory {

	public static final int HORIZONTAL = 0;
	public static final int VERTICAL = 1;
	
	public JPanel newTwitterTab(int orientation, JComponent firstPanel, JComponent secondPanel, Double resizeWeight) {
		if (
		!(firstPanel instanceof JPanel) && !(firstPanel instanceof JScrollPane) ||
		!(secondPanel instanceof JPanel) && !(secondPanel instanceof JScrollPane)) {
			
			throw new RuntimeException("Twitter Tabs may only be instantiated with JTable or JScrollPane instances");
		}
		
		// Main Tab to return
		JPanel tab = new JPanel();

		// SET TAB PROPERTIES
		tab.setBorder(new LineBorder(new Color(51, 153, 255)));
		tab.setLayout(new BorderLayout(0, 0));
		
		// SET SPLITPANE PROPERTIES
		JSplitPane splitPane = new JSplitPane();
		splitPane.setResizeWeight(resizeWeight);
		
		if (orientation == HORIZONTAL){
			splitPane.setTopComponent(firstPanel);
			splitPane.setBottomComponent(secondPanel);
			
		} else {
			splitPane.setLeftComponent(firstPanel);
			splitPane.setRightComponent(secondPanel);
		}
		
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
		
		JButton exportButton = new JButton("Export to CSV");
		exportButton.setIcon(new ImageIcon(ApplicationWindow.class.getResource("/ics499/swing/images/exportSmall.png")));
		horizontalBoxNorth.add(exportButton);
		
		Component rigidAreaNorthBox_2 = Box.createRigidArea(new Dimension(10, 20));
		horizontalBoxNorth.add(rigidAreaNorthBox_2);
		

		// south horizontal box to hold pagination buttons
		Box horizontalBoxSouth = Box.createHorizontalBox();
		horizontalBoxSouth.setPreferredSize(new Dimension(0, 40));
		
		Component rigidAreaSouthBox = Box.createRigidArea(new Dimension(13, 20));
		horizontalBoxSouth.add(rigidAreaSouthBox);
		tab.add(horizontalBoxSouth, BorderLayout.SOUTH);
		
		JLabel recordCountLabel = new JLabel("Showing 1 - 50  of  128");
		recordCountLabel.setAlignmentY(0.8f);
		recordCountLabel.setVerticalAlignment(SwingConstants.TOP);
		horizontalBoxSouth.add(recordCountLabel);
		
		Component horizontalGlueSouthBox = Box.createHorizontalGlue();
		horizontalBoxSouth.add(horizontalGlueSouthBox);
		
		JButton previousButton = new JButton("previous 50");
		horizontalBoxSouth.add(previousButton);
		previousButton.setIcon(new ImageIcon(ApplicationWindow.class.getResource("/ics499/swing/images/previous3.png")));
		
		JButton nextButton = new JButton("    next 50    ");
		horizontalBoxSouth.add(nextButton);
		nextButton.setIcon(new ImageIcon(ApplicationWindow.class.getResource("/ics499/swing/images/next3.png")));
		
		Component rigidAreaSouthBox_2 = Box.createRigidArea(new Dimension(10, 20));
		horizontalBoxSouth.add(rigidAreaSouthBox_2);
		
		
		return tab;
	}

}
