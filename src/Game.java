public class Game {
    private int gameId;
    private String title;
    private String genre;
    private double price;

    //Constructor//
    public Game(int gameId, String title, String genre, double price) {
        this.gameId = gameId;
        this.title = title;
        this.genre = genre;
        this.price = price;
    }

    //Creates alle 'getters' //
    public int getGameId() {
        return gameId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public double getPrice() {
        return price;
    }

    //Creates alle setters //
    public int setGameId(int gameId) {
        this.gameId = gameId;
        return gameId;
    }

    public String setTitle(String title) {
        this.title = title;
        return title;
    }

    public String setGenre(String genre) {
        this.genre = genre;
        return genre;
    }

    public double setPrice(double price) {
        this.price = price;
        return price;
    }

    // Methode til at print details //
    public String toString() {
        return "GameId : " + gameId + " Title : " + title + "  Genre : " + genre + " Price : " + price;
    }
}
