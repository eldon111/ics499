package ics499.swing;

import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.TweetEntity;
import ics499.swing.Components.TabFactory;
import ics499.swing.tablemodel.ListTableModel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.border.LineBorder;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ApplicationWindow {
	
	
	
			/////////////////////////////////////////////////////////////////////////////////
			/////////     PLEASE DONT EDIT THIS FILE YET, STILL REFACTORING      ////////////
			/////////////////////////////////////////////////////////////////////////////////
	
	
	
	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ApplicationWindow window = new ApplicationWindow();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ApplicationWindow() {
		try {
		    for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
		        if ("Nimbus".equals(info.getName())) {
		            UIManager.setLookAndFeel(info.getClassName());
		            break;
		        }
		    }
		} catch (Exception e) {
		    // If Nimbus is not available, you can set the GUI to another look and feel.
		}
		
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	@SuppressWarnings("unchecked")
	private void initialize() {
		ApplicationContext context = new ClassPathXmlApplicationContext("ics499/application-context.xml");
		TweetDAO tweetDAO = (TweetDAO) context.getBean("tweetDAO");
		List<TweetEntity> tweets = tweetDAO.findAll();
		
		SimpleDateFormat digitFormat = new SimpleDateFormat("MM/dd/yyyy");
		@SuppressWarnings("rawtypes")
		ArrayList<List> rows = new ArrayList<List>();
		for (TweetEntity t : tweets) {
			ArrayList<Object> entityData = new ArrayList<Object>();
			entityData.add(t.getId());
			entityData.add(t.getUserId().getRealName());
			entityData.add(t.getUserId().getUsername());
			entityData.add(t.getText());
			entityData.add(t.getIsRetweet());
			entityData.add(digitFormat.format(t.getDate()));			
			
			rows.add(entityData);
		}
		
		ArrayList<String> columnNames = new ArrayList<String>();
		columnNames.add("Tweet ID");
		columnNames.add("Name");
		columnNames.add("User Name");
		columnNames.add("Text");
		columnNames.add("Is Retweet");
		columnNames.add("Date");
		
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		
		// Create main JFrame
		frame = new JFrame("TwitterWatch");
		frame.setBounds(50, 50, (int)screenSize.getWidth() - 150, (int)screenSize.getHeight() - 150);
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(ApplicationWindow.class.getResource("/ics499/swing/images/twitSmallpng.png")));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Create the JPanel for the logo
		JPanel imagePanel = new JPanel();
		imagePanel.setBorder(new LineBorder(new Color(51, 153, 255), 2));
		imagePanel.setBackground(Color.WHITE);
		imagePanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
		
		// Create 2 JLabels to hold logo images
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBackground(Color.WHITE);
		lblNewLabel.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel.setIcon(new ImageIcon(ApplicationWindow.class.getResource("/ics499/swing/images/logo7.png")));
		imagePanel.add(lblNewLabel);
		
		// Add logo panel to main JFrame
		frame.getContentPane().add(imagePanel, BorderLayout.NORTH);
		
		// Create main JTabbedPane to hold all tabs, add to frame
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBorder(new LineBorder(new Color(51, 153, 255), 2));
		frame.getContentPane().add(tabbedPane, BorderLayout.CENTER);
		

	
		
		JTable usersTable = new JTable();
		usersTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
		usersTable.setRowHeight(23);
		usersTable.setShowGrid(false);
		usersTable.setShowVerticalLines(true);
		usersTable.setShowHorizontalLines(true);
		
		usersTable.setModel(new ListTableModel(rows, columnNames));

		usersTable.getColumnModel().getColumn(1).setPreferredWidth(150);
		usersTable.getColumnModel().getColumn(1).setMaxWidth(150);
		usersTable.getColumnModel().getColumn(2).setPreferredWidth(150);
		usersTable.getColumnModel().getColumn(2).setMaxWidth(150);
		usersTable.getColumnModel().getColumn(3).setPreferredWidth(300);
		usersTable.getColumnModel().getColumn(4).setPreferredWidth(70);
		usersTable.getColumnModel().getColumn(4).setMaxWidth(70);
		usersTable.getColumnModel().getColumn(5).setPreferredWidth(100);
		usersTable.getColumnModel().getColumn(5).setMaxWidth(100);
		
		// Tweet ID column is added, then removed so that the data can stay in the TableModel,
		// while the column is removed from view.
		usersTable.getColumnModel().removeColumn(usersTable.getColumnModel().getColumn(0));
		
		JTextArea textArea;
		if (rows.size() != 0){
			textArea = new JTextArea(usersTable.getValueAt(0, 0) + "\n\n" + usersTable.getValueAt(0, 2) + "\n\n\n" + usersTable.getModel().getValueAt(0, 5));
		} else {
			textArea = new JTextArea("No Data");
		}
		textArea.setWrapStyleWord(true);
		textArea.setLineWrap(true);
		textArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
		textArea.setEditable(false);
		
		JScrollPane tableScrollPane = new JScrollPane(usersTable);
		JScrollPane textScrollPane = new JScrollPane(textArea);
		
		JPanel tweetsTab = new TabFactory().newTwitterTab(TabFactory.HORIZONTAL, tableScrollPane, textScrollPane, 0.8);
		
		tabbedPane.addTab("Tweets", null, tweetsTab, null);
			
		
	
		JPanel usersTab = new JPanel();
		tabbedPane.addTab(" Users ", null, usersTab, null);
		
		JPanel trendsTab = new JPanel();
		tabbedPane.addTab("Trends", null, trendsTab, null);
		
		JPanel searchTab = new JPanel();
		tabbedPane.addTab("Search", null, searchTab, null);
		
		JPanel maintenanceTab = new JPanel();
		tabbedPane.addTab(" Tools ", null, maintenanceTab, null);
		
	}

}
