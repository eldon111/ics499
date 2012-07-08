package ics499.swing;

import ics499.swing.components.TrendsTab;
import ics499.swing.components.TweetsTab;
import ics499.swing.components.UsersTab;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.border.LineBorder;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Main Window for the TwitterWatch Application 
 * 
 * @author Ryan Brooks
 */
public class ApplicationWindow {	
	
	private JFrame frame;
	private TweetsTab tweetsTab;
	private TrendsTab trendsTab;
	private UsersTab usersTab;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				// Start ApplicationContext and initialize Main Window
				ApplicationContext context = new ClassPathXmlApplicationContext("ics499/application-context.xml");
				ApplicationWindow window = (ApplicationWindow)context.getBean("applicationWindow");
				window.initialize();
				window.frame.setVisible(true);
				window.tweetsTab.requestTableFocus();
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
		    try {
				UIManager.setLookAndFeel(
						"javax.swing.plaf.metal.MetalLookAndFeel");
			} catch (Exception e1) {
				System.err.println("Could not instantiate Look and Feel for UI");
				e1.printStackTrace();
			}
		}
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
		// Create main JFrame
		frame = new JFrame("TwitterWatch");
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		frame.setBounds(50, 50, (int)screenSize.getWidth() - 150, (int)screenSize.getHeight() - 150);
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(ApplicationWindow.class.getResource("images/twitSmallpng.png")));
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
		lblNewLabel.setIcon(new ImageIcon(ApplicationWindow.class.getResource("images/logo7.png")));
		imagePanel.add(lblNewLabel);
		
		// Add logo panel to main JFrame
		frame.getContentPane().add(imagePanel, BorderLayout.NORTH);
		
		// Create main JTabbedPane to hold all tabs, add to frame
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBorder(new LineBorder(new Color(51, 153, 255), 2));
		frame.getContentPane().add(tabbedPane, BorderLayout.CENTER);

		
		// Create Tabs and add them to JTabbedPane
		JPanel tweetsTabInstance = tweetsTab.getTab();
		tabbedPane.addTab("Tweets", null, tweetsTabInstance, null);
	
		JPanel usersTabInstance = usersTab.getTab();
		tabbedPane.addTab(" Users ", null, usersTabInstance, null);
		

		JPanel trendsTabInstance = trendsTab.getTab();
		tabbedPane.addTab("Trends", null, trendsTabInstance, null);


		JPanel searchTabInstance = new JPanel();
		tabbedPane.addTab("Search", null, searchTabInstance, null);

		
		JPanel maintenanceTabInstance = new JPanel();
		tabbedPane.addTab(" Tools ", null, maintenanceTabInstance, null);
		
	}

	public TweetsTab getTweetsTab() {
		return tweetsTab;
	}

	public void setTweetsTab(TweetsTab tweetsTab) {
		this.tweetsTab = tweetsTab;
	}


	public TrendsTab getTrendsTab() {
		return trendsTab;
	}

	public void setTrendsTab(TrendsTab trendsTab) {
		this.trendsTab = trendsTab;
	}	
	

	public UsersTab getUsersTab() {
		return usersTab;
	}

	public void setUsersTab(UsersTab usersTab) {
		this.usersTab = usersTab;
	}


}
