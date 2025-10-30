import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Opretter game objekter//
        Game minecraft = new Game (1, "Minecraft", "Chill", 12.99);
        Game csgo = new Game (2,"CSGO","Competitive",19.99);
        Game battlefield = new Game (3,"Battlefield","War",59.99);

        Game[] games = {minecraft, csgo, battlefield};

        //Opretter player objekter//
        Player patrick = new Player (1,"Patrick",27,0);
        Player tobias = new Player(2,"Tobias",21,0);
        Player christian = new Player(3,"Christian",22,0);

        Player[] players = {patrick, tobias, christian};

        GameSystem system = new GameSystem(games.length, players.length);

        system.addPlayer(patrick);
        system.addPlayer(tobias);
        system.addPlayer(christian);

        system.addGame(minecraft);
        system.addGame(csgo);
        system.addGame(battlefield);

        double totalRevenue = system.calculateTotalRevenue(games);
        System.out.println("Total pris på alle games : " + totalRevenue);

        System.out.println("Hvilken bruger ID er du?");
        int userUserId = input.nextInt();

        while (userUserId > players.length || userUserId < 0) {
            System.out.println("ID findes ikke, prøv igen");
            userUserId = input.nextInt();
        }

        System.out.println("Hvad er din nye score?");
        int userScore = input.nextInt();

        system.updatePlayerScore(userUserId, userScore);

        Player top = system.findTopScoringPlayer(players);
        System.out.println("Player med highest score : " + top);

    }
}