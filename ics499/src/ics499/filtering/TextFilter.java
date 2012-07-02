package ics499.filtering;

import org.hibernate.Criteria;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Restrictions;

/**
 * This filter accepts a space delimited list of words which will be processed
 * using the SQL OR operator. To get the functionality of the AND operator, use
 * multiple TextFilter instances.
 * 
 * example: To achieve: "(a OR b) and (c OR d OR e)" tf.addFilter(new
 * TextFilter("a b"); tf.addFilter(new TextFilter("c d e");
 * 
 * @author Eldon Mathias
 */
public class TextFilter extends Filter {
	
	private String filterText = "";
	private String[] terms;
	private boolean caseSensitive = false;
	
	public TextFilter(String filterText) {
	
		this(filterText, false);
	}
	
	public TextFilter(String filterText, boolean caseSensitive) {
	
		this.caseSensitive = caseSensitive;
		
		/*
		 * parse filter text and add wildcards
		 */
		String delims = "[ ]+";
		terms = filterText.split(delims);
		for (int i = 0; i < terms.length; i++) {
			terms[i] = "%" + terms[i] + "%";
		}
	}
	
	@Override
	public String getHQLString() {
	
		String s;
		
		if (caseSensitive) {
			s = " text like '%" + filterText + "%'";
		} else {
			s = " lower(text) like '%" + filterText + "%'";
		}
		
		return s;
	}
	
	@Override
	public String getSQLString() {
	
		String query = "(";
		for (String term : terms) {
			if (caseSensitive) {
				query += "Text LIKE '" + term + "' OR ";
			} else {
				query += "LCASE(Text) LIKE '" + term.toLowerCase() + "' OR ";
			}
		}
		query = query.substring(0, query.length() - 4) + ")";
		return query;
	}
	
	@Override
	public String toString() {
	
		return "Text filter: " + filterText;
	}
	
	@Override
	public void addRestrictionTo(Criteria crit) {
	
		Disjunction disjunction = Restrictions.disjunction();
		for (String term : terms) {
			if (caseSensitive) {
				disjunction.add(Restrictions.like("text", term));
			} else {
				disjunction.add(Restrictions.like("text", term).ignoreCase());
			}
		}
		crit.add(disjunction);
	}
}
