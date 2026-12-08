package uk.org.cricbase.models;

import java.util.ArrayList;
import java.util.List;

public class Team {
	private ArrayList<Player> players;

	public Team() {

	}

	public void addPlayer(Player player) {
		this.players.add(player);
	}

	public List<Player> getPlayers() {
		return players;
	}
}
