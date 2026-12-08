package uk.org.cricbase.models;

public class BattingPerformance extends Performance {
	private Wicket wicket;

	public BattingPerformance(Player player) {
		super(player);
	}

	public Wicket getWicket() {
		return wicket;
	}

	public void setWicket(Wicket wicket) {
		this.wicket = wicket;
	}
}
