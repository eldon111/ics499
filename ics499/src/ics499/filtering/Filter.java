package ics499.filtering;

public abstract class Filter {
	
	protected int filterId = -1;
	
	public void setFilterId(int filterId) {
		this.filterId = filterId;
	}

	public int getFilterId() {
		return filterId;
	}
	
	public abstract String getHQLString();
	public abstract String toString();
}
