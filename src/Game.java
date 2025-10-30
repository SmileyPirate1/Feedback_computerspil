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

    //Opretter alle 'getters' //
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

    //Opretter alle setters //
    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Methode til at print details //
    public String toString() {
        return "GameId : " + gameId + " Title : " + title + "  Genre : " + genre + " Price : " + price;
    }
}
