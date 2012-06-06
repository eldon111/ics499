package ics499.filtering;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

public class TextFilter extends Filter {
	
	private String filterText = "";
	private boolean caseSensitive = false;
	
	public TextFilter(String filterText) {
		this(filterText, false);
	}
	
	public TextFilter(String filterText, boolean caseSensitive) {
		this.caseSensitive = caseSensitive;
		
		//if (!caseSensitive) {
		//	this.filterText = filterText.toLowerCase();
		//} else {
			this.filterText = "%" + filterText + "%";
		//}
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
	public String toString() {
		return "Text: " + filterText;
	}

	@Override
	public void addRestrictionTo(Criteria crit) {
		if (caseSensitive) {
			crit.add(Restrictions.like("text", filterText));
		} else {
			//crit.add(Restrictions.ilike("text", filterText));
			crit.add(Restrictions.like("text", filterText).ignoreCase());
		}
	}
}
