package uk.org.cricbase.models;

public class Delivery extends RunsComponent {
	private Wicket wicket;
	private Player batter;
	private Player bowler;
	private Player nonStriker;

	public Delivery(Player batter, Player bowler, Player nonStriker) {
		
	}

	public void swapEnds() {
		Player temp = this.batter;
		this.batter = this.nonStriker;
		this.nonStriker = temp;
	}

	public Wicket getWicket() {
		return wicket;
	}

	public void setWicket(Wicket wicket) {
		this.wicket = wicket;
	}

	public Player getBatter() {
		return batter;
	}

	public void setBatter(Player batter) {
		this.batter = batter;
	}

	public Player getBowler() {
		return bowler;
	}

	public void setBowler(Player bowler) {
		this.bowler = bowler;
	}

	public Player getNonStriker() {
		return nonStriker;
	}

	public void setNonStriker(Player nonStriker) {
		this.nonStriker = nonStriker;
	}

	
}
