package uk.org.cricbase.models;


public class MatchSettings {
	private int ballsPerOver;
	private int inningsPerTeam;
	private Integer inningOverLimit;
	private Integer bowlerOverLimit;

	public MatchSettings(MatchFormat format) {
		switch (format) {
			case T20:
				this.ballsPerOver = 6;
				this.inningsPerTeam = 1;
				this.inningOverLimit = 20;
				this.bowlerOverLimit = 4;
				break;
			case LISTA:
				this.ballsPerOver = 6;
				this.inningsPerTeam = 1;
				this.inningOverLimit = 50;
				this.bowlerOverLimit = 10;
				break;
			case FIRSTCLASS:
				this.ballsPerOver = 6;
				this.inningsPerTeam = 2;
				this.inningOverLimit = null;
				this.bowlerOverLimit = null;
				break;
			case HUNDRED:
				this.ballsPerOver = 5;
				this.inningsPerTeam = 1;
				this.inningOverLimit = 20;
				this.bowlerOverLimit = 4;
				break;
		}
	}

	public MatchSettings() {
		this(MatchFormat.T20);
	}
}
