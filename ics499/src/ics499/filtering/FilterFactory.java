package ics499.filtering;

import java.util.Calendar;
import java.util.Date;

public class FilterFactory {
	public static Filter createDateFilter(Date date) {
		return createDateFilter(date, date);
	}
	
	public static Filter createDateFilter(Date startDate, Date endDate) {
		Filter filter = new DateFilter(startDate, endDate);
		
		return filter;
	}
}
