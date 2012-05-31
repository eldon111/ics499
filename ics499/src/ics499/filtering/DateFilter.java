package ics499.filtering;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateFilter extends Filter {
	
	private Date startDate;
	private Date endDate;
	
	/*
	 * This is for conversion to the format derby stores timestamps in.
	 * This is needed for constructing queries.
	 */
	private SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	
	public DateFilter(Date date) {
		this(date, date);
	}
	
	/**
	 * filters for tweets from startDate to endDate, inclusive
	 */
	public DateFilter(Date startDate, Date endDate) {
		this.startDate = startDate;
		this.endDate = endDate;
	}

	@Override
	public String getHQLString() {
		String s = " date between " + timeFormat.format(startDate);
		s += " and " + timeFormat.format(endDate);
			
		return s;
	}

	@Override
	public String toString() {
		return "Date: between " + timeFormat.format(startDate) + " and " + timeFormat.format(endDate);
	}

}
