public class Player {
    private int playerId;
    private String name;
    private int age;
    private double score;

    //Constructor
    public Player(int playerId, String name, int age, double score) {
        if (playerId < 0) {
            playerId = 0;
        }
        if (name == null) {
            name = "Unnamed";
        }
        if (age < 13) {
            age = 13;
        }
        if (score < 0) {
            score = 0;
        }
        this.playerId = playerId;
        this.name = name;
        this.age = age;
        this.score = score;
    }

    //getter af player Id
    public int getPlayerId() {
        return playerId;
    }

    //setter af player Id
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    //getter af name
    public String getName() {
        return name;
    }

    //setter af name
    public void setName(String name) {
        this.name = name;
    }

    //getter af age
    public int getAge() {
        return age;
    }

    //setter af age
    public void setAge(int age) {
        this.age = age;
    }

    //getter af score
    public double getScore() {
        return score;
    }

    //setter af score
    public void setScore(double score) {
        this.score = score;
    }

    //display af spiller
    public String toString() {
        return "Player ID: " + playerId + " Name: " + name + " Age: " + age + " Score: " + score;
    }

    //setter af ny score
    public void updateScore(double newScore) {
        this.score = newScore;
    }
}
