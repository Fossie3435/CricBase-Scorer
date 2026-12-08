package uk.org.cricbase.models;

public class Over extends DeliveryCollector {
	private Player bowler;

	public Over(Player bowler) {
		super();
		this.bowler = bowler;
	}

	public Player getBowler() {
		return bowler;
	}

	public void setBowler(Player bowler) {
		this.bowler = bowler;
	}
}
