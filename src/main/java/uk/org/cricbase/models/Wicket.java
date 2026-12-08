package uk.org.cricbase.models;

import java.util.List;

public class Wicket {
	private DismissalType dismissalType;
	private List<Player> fielders;

	public Wicket(DismissalType dismissalType, List<Player> fielders) {
		this.dismissalType = dismissalType;
		this.fielders = fielders;
	}

	public DismissalType getDismissalType() {
		return dismissalType;
	}

	public void setDismissalType(DismissalType dismissalType) {
		this.dismissalType = dismissalType;
	}

	public List<Player> getFielders() {
		return fielders;
	}

	public void setFielders(List<Player> fielders) {
		this.fielders = fielders;
	}
}
