/**
 * Class to export data to file
 * @author Rie
 */

package ics499.export;

import ics499.dataaccess.TweetEntity;
import ics499.dataaccess.UserEntity;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class TwitterFileWriter {
	private static final char COLUMN_DELIMITER = ',';
	private static final char RECORD_DELIMITER = '\n';
	
	private static SessionFactory sessionFactory;
	
	/**
	 * Export all data in the Tweet table to CSV.
	 * @param fileName
	 */
	public void ExportAllToCSV(String fileName) {
		Session currentSession = sessionFactory.getCurrentSession();
		
		Transaction transaction = currentSession.beginTransaction();
		
		String queryStatement = "CALL SYSCS_UTIL.SYSCS_EXPORT_TABLE (null, 'TWEETS' , '/home/eldon/test.csv', null, null, null)";
		Query exportQuery = currentSession.createSQLQuery(queryStatement);
		exportQuery.executeUpdate();
		
		transaction.commit();
	}
	
	public void ExportToCSV(String fileName, String hqlQuery) {
		Session currentSession = sessionFactory.getCurrentSession();
		
		Transaction transaction = currentSession.beginTransaction();
		
		
		String queryStatement = "CALL SYSCS_UTIL.SYSCS_EXPORT_QUERY ('"+hqlQuery+"', 'TWEETS' , '"+fileName+"', null, null, null)";
		Query exportQuery = currentSession.createSQLQuery(queryStatement);
		exportQuery.executeUpdate();
		
		transaction.commit();		
		
	}
	
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public static void setSessionFactory(SessionFactory sessionFactory) {
		TwitterFileWriter.sessionFactory = sessionFactory;
	}

	/**
	 * Exports list of TweetEntities to CSV.
	 * @param tweetList
	 * @param fileName
	 */
	public void ExportToCSV(List<TweetEntity> tweetList, String fileName) {
		try {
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
			
		} catch (IOException ex) {
			// TODO: Handle IOException
		} catch (Exception ex) {
			// TODO: Handle other Exceptions
		}
	}
}
