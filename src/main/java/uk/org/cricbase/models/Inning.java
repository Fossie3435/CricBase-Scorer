package uk.org.cricbase.models;

import java.util.ArrayList;
import java.util.HashMap;

public class Inning extends DeliveryCollector {
	private ArrayList<Over> overs;
	private HashMap<String, BattingPerformance> battingPerformances;
	private HashMap<String, BowlingPerformance> bowlingPerformances;
	private Team battingTeam;
	private Team bowlingTeam;

	public Inning(Team battingTeam, Team bowlingTeam) {
		super();
		this.battingTeam = battingTeam;
		this.bowlingTeam = bowlingTeam;
		this.overs = new ArrayList<>();
		this.battingPerformances = new HashMap<>();
		this.bowlingPerformances = new HashMap<>();
	}

	@Override
	public void addDelivery(Delivery delivery) {
		// add delivery to over
		// current batters
		// current bowlers
	}
}
