package uk.org.cricbase.models;

import java.util.ArrayList;

public class Match {
	private ArrayList<Inning> innings = new ArrayList<>();
	private MatchSettings settings;
	private ArrayList<Team> teams = new ArrayList<>();
	private Toss toss;

	public Match() {
		this.settings = new MatchSettings(MatchFormat.T20);
		Team team1 = new Team();
		team1.addPlayer(new Player("A1"));
		team1.addPlayer(new Player("A2"));
		team1.addPlayer(new Player("A3"));
		team1.addPlayer(new Player("A4"));
		team1.addPlayer(new Player("A5"));
		team1.addPlayer(new Player("A6"));
		team1.addPlayer(new Player("A7"));
		team1.addPlayer(new Player("A8"));
		team1.addPlayer(new Player("A9"));
		team1.addPlayer(new Player("A10"));
		team1.addPlayer(new Player("A11"));

		Team team2 = new Team();
		team2.addPlayer(new Player("B1"));
		team2.addPlayer(new Player("B2"));
		team2.addPlayer(new Player("B3"));
		team2.addPlayer(new Player("B4"));
		team2.addPlayer(new Player("B5"));
		team2.addPlayer(new Player("B6"));
		team2.addPlayer(new Player("B7"));
		team2.addPlayer(new Player("B8"));
		team2.addPlayer(new Player("B9"));
		team2.addPlayer(new Player("B10"));
		team2.addPlayer(new Player("B11"));

		teams.add(team1);
		teams.add(team2);
		
		this.toss = new Toss(team1, true);
	}

	public ArrayList<Inning> getInnings() {
		return innings;
	}

	public void setInnings(ArrayList<Inning> innings) {
		this.innings = innings;
	}

	public MatchSettings getSettings() {
		return settings;
	}

	public void setSettings(MatchSettings settings) {
		this.settings = settings;
	}

	public ArrayList<Team> getTeams() {
		return teams;
	}

	public void setTeams(ArrayList<Team> teams) {
		this.teams = teams;
	}

	public Toss getToss() {
		return toss;
	}

	public void setToss(Toss toss) {
		this.toss = toss;
	}

}
