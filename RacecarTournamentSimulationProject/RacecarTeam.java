package RacecarTournamentSimulation;

import java.util.*;



public class RacecarTeam {

	private double money;

	private String teamName;

	private Racecar currCar;

	

	public RacecarTeam (String racecarTeamName) {

		money = 1000000;

		

		teamName = racecarTeamName;

	}

	

	public void createRaceCar() {

		String response = "";

		currCar = null;

		while (currCar == null) {

			currCar = new Racecar();

					

			System.out.println(currCar.toString() + "\n Do you want this car (Y or N or something else to stop)? NOTE: Even if you say no, you will lose money.");

			System.out.println("If you say anything else to stop or 'N', you will lose your previous racecar. If you say 'N', you will be prompted to pick a race car again");

			Scanner input = new Scanner(System.in);

			

			response = input.nextLine();

			

			money-=currCar.getPrice();

			

			if (response.equalsIgnoreCase("y")) {

				System.out.println("You have successfully created a race car!");

			}

			else if (response.equalsIgnoreCase("n")) {

				currCar = null;

			}

			else {

				currCar = null;

				break;

			}

			

			input.close();

		}

	}

	

	public double getMoney () {

		return money;

	}

	

	protected void setMoney(double add) {

		money += add;

	}

	

	public String getTeamName () {

		return teamName;

	}

	

	public Racecar getCurrCar () {

		return currCar;

	}

	

	public String toString() {

		return "Your race car team name is: " + teamName + ". Your balance is " + money;

	}

}