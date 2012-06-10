package ics499.filtering;

import ics499.dataaccess.TweetDAO;
import ics499.dataaccess.TweetEntity;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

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
	public void addRestrictionTo(Criteria crit) {
		crit.add(Restrictions.between("date", timeFormat.format(startDate), timeFormat.format(endDate)));
	}

	@Override
	public String toString() {
		return "Date filter: between " + timeFormat.format(startDate) + " and " + timeFormat.format(endDate);
	}

}
