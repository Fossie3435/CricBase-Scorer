package uk.org.cricbase.models;

import java.util.ArrayList;

public class BowlingPerformance extends Performance {
	private ArrayList<Wicket> wickets;

	public BowlingPerformance(Player player) {
		super(player);
	}
	
}
