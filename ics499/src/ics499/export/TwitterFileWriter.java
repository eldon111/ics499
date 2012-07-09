/**
 * Class to export data to file
 * @author Rie
 */

package ics499.export;

import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.TweetEntity;
import ics499.dataaccess.UserEntity;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TwitterFileWriter {
	private static final char COLUMN_DELIMITER = ',';
	private static final char RECORD_DELIMITER = '\n';
	
	private static ApplicationContext context;
	private static TweetDAO tweetDAO;
	private static Session session;
	
	/**
	 * Export all data in the Tweet table to CSV.
	 * @param fileName
	 */
	public static void ExportAllToCSV(String fileName) {
		// FIXME: Need to initialize sessionFactory
		/*Session currentSession = sessionFactory.getCurrentSession();
		
		Transaction transaction = currentSession.beginTransaction();
		
		String queryStatement = "CALL SYSCS_UTIL.SYSCS_EXPORT_TABLE (null, %s , %s, null, null, null)";
		Query exportQuery = currentSession.createQuery(String.format(queryStatement, TweetEntity.class.getSimpleName(), fileName));		
		exportQuery.executeUpdate();
		
		transaction.commit();*/
		System.out.println("Exporting to CSV...");
		
		try{
			context = new ClassPathXmlApplicationContext("ics499/application-context.xml");
			tweetDAO = (TweetDAO)context.getBean("tweetDAO");
			
			List<TweetEntity> tweetList = tweetDAO.findAll();
			TwitterFileWriter.ExportToCSV(tweetList, fileName);
			System.out.println("Success");
		} catch (Exception ex) {
			System.out.println("Error: " + ex.getMessage());	
		}
	}
	
	/**
	 * Exports list of TweetEntities to CSV.
	 * @param tweetList
	 * @param fileName
	 */
	public static void ExportToCSV(List<TweetEntity> tweetList, String fileName) {
		try {
			System.out.println("Start ExportToCSV");
			FileWriter writer = new FileWriter(fileName);
			
			for(int i = 0; i < tweetList.size(); i++) {
				TweetEntity tweet = tweetList.get(i);
				UserEntity user = tweet.getUserId();
				
				writer.append(String.valueOf(tweet.getTweetId()));
				writer.append(COLUMN_DELIMITER);
				writer.append(user.getUsername());
				writer.append(COLUMN_DELIMITER);
				writer.append(tweet.getText());
				writer.append(COLUMN_DELIMITER);
				writer.append(tweet.getDate().toString());
				writer.append(RECORD_DELIMITER);
			}
			
			writer.close();
			writer.flush();
			System.out.println("Success");
		} catch (IOException ex) {
			// TODO: Handle IOException
			System.out.println("IO Exception in TwitterFileWriter.ExportToCSV");
			System.out.println(ex.getMessage());
		} catch (Exception ex) {
			// TODO: Handle other Exceptions
			System.out.println("General Exception in TwitterFileWriter.ExportToCSV");
		}
	}
	
	
}
