import java.util.Random;

public class RPS_Player {
    //  map paper to 0, scissors to 1, rock to 2
    private static final int PAPER = 0;
    private static final int SCISSORS = 1;
    private static final int ROCK = 2;
    private final Random random;

    private int numberOfGamesWon;
    private int numberOfGamesPlayed;
    private int choice;
    private String name;

    public RPS_Player(String name) {
        this.name = name;
        this.random = new Random();
        this.numberOfGamesWon = 0;
        this.numberOfGamesPlayed = 0;
        this.choice = random.nextInt(3);
    }

    public String getName() {
        return name;
    }

    /**
     * Returns the number of games played since a clear() was issued.
     *
     * @return returns the number of games played.
     */
    public int getNumberOfGamesPlayed() {
        return numberOfGamesPlayed;
    }

    /**
     * Returns the number of games won since a clear() was issued.
     *
     * @return returns the number of games won.
     */
    public int getNumberOfGamesWon() {
        return numberOfGamesWon;
    }

    /**
     * Returns the win percentage as number between 0 and 1.
     *
     * @return win percentage as a double.
     */
    public double getWinPercentage() {
        if (numberOfGamesPlayed == 0) {
            return 0.0;
        } else {
            return (double) numberOfGamesWon / numberOfGamesPlayed;
        }
    }

    /**
     * Starts a new game.
     */
    public void clear() {
        numberOfGamesPlayed = 0;
        numberOfGamesWon = 0;
    }

    /**
     * This player challenges anotherPlayer whereby both players make a
     * random choice of rock, paper, scissors.  A reference to the winning
     * player is returned or null if there is a draw.
     *
     * @param anotherPlayer an RPS_Player that this player is challenging.
     * @return Reference to the RPS_Player that won or a null if there is a draw
     */
    public RPS_Player challenge(RPS_Player anotherPlayer) {
        this.choice = random.nextInt(3);
        anotherPlayer.choice = anotherPlayer.random.nextInt(3);

        this.numberOfGamesPlayed++;
        anotherPlayer.numberOfGamesPlayed++;

        if (this.choice == anotherPlayer.choice) { // tie
            return null;

        } else { // no tie
            if ((this.choice == 0 && anotherPlayer.choice == 2) ||
                    (this.choice == 1 && anotherPlayer.choice == 0) ||
                    (this.choice == 2 && anotherPlayer.choice == 1)) { // this player wins

                this.numberOfGamesWon += 1;
                return this;

            } else { // anotherPlayer wins
                anotherPlayer.numberOfGamesWon += 1;
                return anotherPlayer;
            }
        }
    }

    /**
     * This player challenges anotherPlayer whereby this player uses the previous
     * choice made and anotherPlayer makes a random choice of rock, paper, scissors.
     * A reference to the winning player is returned or null if there is a draw.
     *
     * @param anotherPlayer an RPS_Player that this player is challenging.
     * @return Reference to the RPS_Player that won or a null if there is a draw
     */
    public RPS_Player keepAndChallenge(RPS_Player anotherPlayer) {
        anotherPlayer.choice = anotherPlayer.random.nextInt(3);

        this.numberOfGamesPlayed++;
        anotherPlayer.numberOfGamesPlayed++;

        if (this.choice == anotherPlayer.choice) { // tie
            return null;

        } else { // no tie
            if ((this.choice == 0 && anotherPlayer.choice == 2) ||
                    (this.choice == 1 && anotherPlayer.choice == 0) ||
                    (this.choice == 2 && anotherPlayer.choice == 1)) { // this player wins

                this.numberOfGamesWon += 1;
                return this;

            } else { // anotherPlayer wins
                anotherPlayer.numberOfGamesWon += 1;
                return anotherPlayer;
            }
        }
    }
}
