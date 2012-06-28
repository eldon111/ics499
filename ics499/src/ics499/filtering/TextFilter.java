package ics499.filtering;

import org.hibernate.Criteria;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Restrictions;

/**
 * This filter accepts a space delimited list of words which will be processed
 * using the SQL OR operator. To get the functionality of the AND operator, use
 * multiple TextFilter instances.
 * 
 * example: To achieve: "(a OR b) and (c OR d OR e)"
 * tf.addFilter(new TextFilter("a b");
 * tf.addFilter(new TextFilter("c d e");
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
		 * parse filter text
		 */
		String delims = "[ ]+";
		terms = filterText.split(delims);
		// this.filterText = "%" + filterText + "%";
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
		return "";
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
		// if (caseSensitive) {
		// crit.add(Restrictions.like("text", filterText));
		// } else {
		// crit.add(Restrictions.like("text", filterText).ignoreCase());
		// }
	}
}
