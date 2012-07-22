package ics499.swing.components;

import ics499.dataaccess.TweetEntity;
import ics499.filtering.TweetFilterer;
import ics499.filtering.UserFilter;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;

public class UsersTableMenu extends JPopupMenu implements ActionListener,
		MouseListener {
	
	private static final long serialVersionUID = -7481556435520512865L;
	
	JMenuItem mViewTweets;
	JMenuItem mTrackUser;
	
	JTabbedPane pane;
	Component component;
	
	UsersTab usersTab;
	
	JPanel tweetsTab;
	JPanel streamingTab;
	
	boolean pressed = false;
	
	public UsersTableMenu(UsersTab usersTab) {
	
		this.usersTab = usersTab;
		
		// add menu items
		mViewTweets = new JMenuItem("View User's Tweets");
		mTrackUser = new JMenuItem("Track This User");
		
		add(mViewTweets);
		add(mTrackUser);
		
		// add listeners to each menu item
		for (Component item : this.getComponents()) {
			if (item instanceof JMenuItem) {
				((JMenuItem) item).addActionListener(this);
			}
		}
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
	
		// find tabbed pane ancestor (if one exists)
		if (pane == null) {
			component = usersTab.getTab();
			while (component.getParent() != null) {
				if (component.getParent() instanceof JTabbedPane) {
					pane = (JTabbedPane) component.getParent();
					break;
				}
				component = component.getParent();
			}
		}
		
		for (int i = 0; i < pane.getTabCount(); i++) {
			if (pane.getTitleAt(i).equals(" Tweets ")) {
				tweetsTab = (JPanel) pane.getComponentAt(i);
			}
			if (pane.getTitleAt(i).equals(" Streaming ")) {
				streamingTab = (JPanel) pane.getComponentAt(i);
			}
		}
		
		// User clicked 'View Users's Tweets'
		if (e.getSource() == mViewTweets) {
			// switch to Tweets Tab (JPanel)
			pane.setSelectedComponent(tweetsTab);
			
			// find the TweetsTab class
			TweetsTab tt = null;
			List<TweetEntity> tweets;
			
			for (Component c : tweetsTab.getComponents()) {
				if (c instanceof Box) {
					
					Component[] boxComponents = ((Box) c).getComponents();
					for (Component bc : boxComponents) {
						if (bc instanceof JButton) {
							ActionListener[] als = bc
									.getListeners(ActionListener.class);
							tt = (TweetsTab) als[0];
							break;
						}
					}
					
					if (tt != null) {
						break;
					}
				}
			}
			
			// get Filterer ready with userId
			TweetFilterer tf = tt.getTweetFilterer();
			tf.clearFilters();
			int row = usersTab.getUsersTable().getSelectedRow();
			int col = 1; // User ID column
			long id = (Long) usersTab.getUsersTable().getModel()
					.getValueAt(row, col);
			tf.addFilter(new UserFilter(id));
			
			// for (Component c : tweetsTab.getComponents()) {
			// if (c instanceof JButton) {
			// ActionListener[] als = c.getListeners(ActionListener.class);
			// tt = (TweetsTab) als[0];
			// break;
			// }
			// }
			
			tt.refreshTable();
		}
	}
	
	private void processClick(MouseEvent e) {
	
		// if (e.isPopupTrigger()) {
		if (SwingUtilities.isRightMouseButton(e) && pressed) {
			
			pressed = false;
			
			JTable usersTable = usersTab.getUsersTable();
			int row = usersTable.rowAtPoint(e.getPoint());
			if (row >= 0) {
				usersTable.setRowSelectionInterval(row, row);
			}
		}
	}
	
	@Override
	public void mousePressed(MouseEvent e) {
	
		System.out.println("mouse pressed");
		pressed = true;
		processClick(e);
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
	
		System.out.println("mouse released");
		pressed = false;
		processClick(e);
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
	
	}
	
	@Override
	public void mouseEntered(MouseEvent e) {
	
	}
	
	@Override
	public void mouseExited(MouseEvent e) {
	
	}
	
}
