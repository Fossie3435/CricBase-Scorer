package uk.org.cricbase.models;

import java.util.ArrayList;

public abstract class DeliveryCollector extends RunsComponent{
	private ArrayList<Delivery> deliveries;
	private int balls;
	private int fours;
	private int sixes;
	private int dots;
	private int wickets;
	private int wicketCount;

	public DeliveryCollector() {
		super();
		this.deliveries = new ArrayList<>();
	}

	public void addDelivery(Delivery delivery) {
		deliveries.add(delivery);
		updateCounters(delivery);
	}

	public void updateCounters(Delivery delivery) {
		mergeRuns(delivery);
		this.balls++;
		
		if(delivery.getRuns() == 4) {
			this.fours++;
		} else if (delivery.getRuns() == 6) {
			this.sixes++;
		} else if (delivery.getTotal() == 0) {
			this.dots++;
		}
	}

	public void resetTotals() {
		resetRunsComponent();
		this.fours = 0;
		this.balls = 0;
		this.sixes = 0;
		this.dots = 0;
		this.wicketCount = 0;
	}

	public void recalculateTotals() {
		resetTotals();
		for(Delivery d: this.deliveries) {
			updateCounters(d);
		}
	}

	public ArrayList<Delivery> getDeliveries() {
		return deliveries;
	}

	public int getBalls() {
		return balls;
	}

	public int getFours() {
		return fours;
	}

	public int getSixes() {
		return sixes;
	}

	public int getDots() {
		return dots;
	}

	public int getWickets() {
		return wickets;
	}

	public int getWicketCount() {
		return wicketCount;
	}
}
