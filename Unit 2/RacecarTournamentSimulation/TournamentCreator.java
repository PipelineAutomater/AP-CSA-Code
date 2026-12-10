package RacecarTournamentSimulation;

public class TournamentCreator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RacecarTeam team1 = new RacecarTeam("Team1");
		RacecarTeam team2 = new RacecarTeam("Team2");
		
		team1.createRaceCar();
		team2.createRaceCar();
		
		RacecarTournament tournament = new RacecarTournament(team1, team2);
		System.out.println(tournament.simulateRace());
	}

}
