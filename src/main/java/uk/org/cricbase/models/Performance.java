package uk.org.cricbase.models;

public abstract class Performance extends DeliveryCollector {
	private Player player;

	public Performance(Player player) {
		super();
		this.player = player;
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}
}
