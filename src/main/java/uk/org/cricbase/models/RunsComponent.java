package uk.org.cricbase.models;

public abstract class RunsComponent {
	private int runs;
	private int noBalls;
	private int wides;
	private int byes;
	private int legByes;
	private int penaltyRuns;

	public RunsComponent() {
		this.resetRunsComponent();
	}

	protected void resetRunsComponent() {
		this.runs = 0;
		this.noBalls = 0;
		this.wides = 0;
		this.byes = 0;
		this.legByes = 0;
		this.penaltyRuns = 0;
	}

	public void mergeRuns(RunsComponent runsComponent) {
		this.runs += runsComponent.runs;
		this.noBalls += runsComponent.noBalls;
		this.wides += runsComponent.wides;
		this.byes += runsComponent.byes;
		this.legByes += runsComponent.legByes;
		this.penaltyRuns += runsComponent.penaltyRuns;
	}

	public int getTotal() {
		return (runs + noBalls + wides + byes + legByes + penaltyRuns);
	}

	public int getRuns() {
		return runs;
	}

	public int getNoBalls() {
		return noBalls;
	}

	public int getWides() {
		return wides;
	}

	public int getByes() {
		return byes;
	}

	public int getLegByes() {
		return legByes;
	}

	public int getPenaltyRuns() {
		return penaltyRuns;
	}
}
