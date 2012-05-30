package ics499.filtering;

public class TextFilter extends Filter {
	
	private String filterText = "";
	
	public TextFilter(String filterText) {
		this.filterText = filterText;
	}

	@Override
	public String getHQLString() {
		String s = "where text like '%" + filterText + "%'";
		return s;
	}
}
