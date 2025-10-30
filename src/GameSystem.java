public class GameSystem {
    private Game[] games;
    private Player[] players;
    private int gameCount;
    private int playerCount;

    public GameSystem(int maxGames, int maxPlayers) {
        games = new Game[maxGames];
        players = new Player[maxPlayers];
    }

    public void addGame(Game game) {
        if (gameCount < games.length) {
            games[gameCount] = game;
            gameCount ++;
        }
    }

    public void addPlayer(Player player) {
        if (playerCount < players.length) {
            players[playerCount] = player;
            playerCount++;
        }
    }

    public void displayAllGame() {
        for (int i = 0; i < games.length; i++) {
            System.out.println(games[i]);
        }
    }

    public void displayAllPlayer() {
        for (int i = 0; i < playerCount; i++) {
            System.out.println(players[i]);
        }
    }


    public void updatePlayerScore(int playerId, double newScore) {
        for (int i = 0; i < players.length; i++){
            if (playerId == players[i].getPlayerId()){
                players[i].updateScore(newScore);
                boolean scoreUpdated = true;
                return;
            }
        }
    }

    //Vi finder gameById//
    public Game findGameById(int gameId) {
        for (int i = 0; i < games.length; i++) {
            if (games[i].getGameId() == gameId) {
                return games[i];
            }
        }
        return null;
    }

    //Vi finder playerById
    public Player findPlayerById(int playerId) {
        for (int i = 0; i < playerCount; i++) {
            if (players[i].getPlayerId() == playerId) {
                return players[i];
            }
        }
        return null;
    }

    //Methode for at beregne totalRevenue //
    public double calculateTotalRevenue(Game[] games) {
        double totalRevenue = 0;
        for (int i = 0; i < games.length; i++) {
            totalRevenue += games[i].getPrice();
        }
        return totalRevenue;
    }

    //Vi finder topScore//
    public Player findTopScoringPlayer(Player[] players) {
        Player topPlayer = players[0];
        for (int i = 0; i < players.length; i++) {
            if (players[i].getScore() > topPlayer.getScore()) {
                topPlayer = players[i];
            }
        }
        return topPlayer;
    }
}
