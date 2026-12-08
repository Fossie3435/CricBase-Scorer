package uk.org.cricbase.models;

public class Toss {
	private Team winner;
	private boolean isBattingFirst;

	public Toss(Team winner, boolean isBattingFirst) {
		this.winner = winner;
		this.isBattingFirst = isBattingFirst;
	}

	public Team getWinner() {
		return winner;
	}

	public boolean isBattingFirst() {
		return isBattingFirst;
	}
}
