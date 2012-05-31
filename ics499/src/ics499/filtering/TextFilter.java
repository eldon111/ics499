package ics499.filtering;

public class TextFilter extends Filter {
	
	private String filterText = "";
	private boolean caseSensitive = false;
	
	public TextFilter(String filterText) {
		this(filterText, false);
	}
	
	public TextFilter(String filterText, boolean caseSensitive) {
		this.caseSensitive = caseSensitive;
		
		if (!caseSensitive) {
			this.filterText = filterText.toLowerCase();
		} else {
			this.filterText = filterText;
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
	public String toString() {
		return "Text: " + filterText;
	}
}
