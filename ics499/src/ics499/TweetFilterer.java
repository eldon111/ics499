package ics499;

import java.util.LinkedList;
import java.util.List;

public class TweetFilterer {
	
	List<Filter> filterList = new LinkedList<Filter>();

	/**
	 * Adds a new filter to the list of filters.
	 * @param filter
	 * @return The filterId of the new filter
	 */
	public int addFilter(Filter filter) {
		return -1;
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
	
	static class Filter {
		int filterId;
		String filterKey;
		String filterValue;
		
		public void setFilterId(int id) {
			
		}
		
		public int getFilterId() {
			return 0;
		}
		
		public String getHQLString() {
			return null;
		}
	}
	
	/*static class DateFilter implements Filter {
		
	}
	
	static class UsernameFilter implements Filter {
		
	}
	
	static class GroupFilter implements Filter {
		
	}
	
	static class KeywordFilter implements Filter {
		
	}*/
}
