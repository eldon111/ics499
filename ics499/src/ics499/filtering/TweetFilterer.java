package ics499.filtering;

import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.TweetEntity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TweetFilterer {
	
	private Set<Filter> filterList = new HashSet<Filter>();
	
	private ApplicationContext context;
	private TweetDAO tweetDAO;
	private Session session;
	
	public TweetFilterer() {
		context = new ClassPathXmlApplicationContext("ics499/application-context.xml");
		tweetDAO = (TweetDAO)context.getBean("tweetDAO");
		session = tweetDAO.getSessionFactory().getCurrentSession();
	}

	/**
	 * Adds a new filter to the list of filters.
	 * @param filter
	 * @return The filterId of the new filter
	 */
	public int addFilter(Filter filter) {
		if (filter == null)
			return -1;
		
		generateFilterId(filter);
		filterList.add(filter);
		
		return filter.getFilterId();
	}
	
	public void clearFilters() {
		filterList.clear();
	}
	
	public Set<Filter> getFilters() {
		return filterList;
	}
	
	/**
	 * Removes filter with specified id from the filter list.
	 * @param filterId
	 */
	public void removeFilter(int filterId) {
		for (Filter filter : filterList) {
			if (filter.getFilterId() == filterId) {
				filterList.remove(filter);
			}
		}
	}
	
	private void generateFilterId(Filter filter) {
		filter.setFilterId(filter.getHQLString().hashCode());
	}
	
	@SuppressWarnings("unchecked")
	public List<TweetEntity> getFilteredData() {
		session.beginTransaction();
		Criteria crit = session.createCriteria(TweetEntity.class);
		for (Filter filter : filterList) {
			filter.addRestrictionTo(crit);
		}
		return crit.list();
	}
}
