package RacecarTournamentSimulation;

public class RacecarTournament {
	private RacecarTeam team1;
	private RacecarTeam team2;
	
	//precondition: arguments can't be null
	public RacecarTournament (RacecarTeam team1, RacecarTeam team2) {
		this.team1 = team1;
		this.team2 = team2;
	}
	
	public String simulateRace() {
		Racecar car1 = team1.getCurrCar();
		Racecar car2 = team2.getCurrCar();
		if (car1 == null || car2 == null) {
			return "One or both of the teams don't have a car to race with.";
		}
		car1.incrementMaintenanceFee();
		car2.incrementMaintenanceFee();
		if (car1.getSpeed() > car2.getSpeed()) {
			team1.setMoney(team1.getMoney() + 100000);
			return team1.getTeamName() + " wins!";
		} else if (car1.getSpeed() < car2.getSpeed()) {
			team2.setMoney(team2.getMoney() + 100000);
			return team2.getTeamName() + " wins!";
		} else {
			team1.setMoney(team1.getMoney() + 50000);
			team2.setMoney(team2.getMoney() + 50000);
			return "It's a tie!";
		}
	}
}
