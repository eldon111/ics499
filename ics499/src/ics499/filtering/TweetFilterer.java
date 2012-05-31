package ics499.filtering;

import ics499.dataaccess.TweetEntity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TweetFilterer {
	
	private Set<Filter> filterList = new HashSet<Filter>();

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
	
	public List<TweetEntity> getFilteredData() {
		return null;
	}
}
