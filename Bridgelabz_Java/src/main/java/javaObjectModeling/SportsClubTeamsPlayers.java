package javaObjectModeling;

import java.util.ArrayList;

/**
 * Problem 10: Sports Club, Teams, and Players
 *
 * Demonstrates relationships between a club, its teams,
 * and the players assigned to each team.
 *
 * Author : Hemang
 * Date : 01-10-2026
 */
public class SportsClubTeamsPlayers {

    static class Player {
        String playerName;
        String position;

        Player(String playerName, String position) {
            this.playerName = playerName;
            this.position = position;
        }
    }

    static class Team {
        String teamName;
        ArrayList<Player> players = new ArrayList<>();

        Team(String teamName) {
            this.teamName = teamName;
        }

        void addPlayer(Player player) {
            players.add(player);
        }

        void displayRoster() {
            System.out.println(teamName + " roster:");
            for (Player player : players) {
                System.out.println("- " + player.playerName + " (" + player.position + ")");
            }
        }
    }

    static class SportsClub {
        String clubName;
        ArrayList<Team> teams = new ArrayList<>();

        SportsClub(String clubName) {
            this.clubName = clubName;
        }

        void addTeam(Team team) {
            teams.add(team);
        }

        void displayTeams() {
            System.out.println("Teams at " + clubName + ":");
            for (Team team : teams) {
                team.displayRoster();
            }
        }
    }

    public static void main(String[] args) {
        // Create players and assign them to a team.
        Player goalkeeper = new Player("Milan", "Goalkeeper");
        Player defender = new Player("Riya", "Defender");
        Team cityTeam = new Team("City FC");
        cityTeam.addPlayer(goalkeeper);
        cityTeam.addPlayer(defender);

        // Add the team to a club and display the connected objects.
        SportsClub club = new SportsClub("Community Sports Club");
        club.addTeam(cityTeam);
        club.displayTeams();
    }
}
