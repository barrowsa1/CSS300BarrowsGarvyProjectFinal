public class BattleManager {

    // Instance variables
    private BattleCharacter character;
    private BattleCharacter opponentCharacter;

    // Constructor
    public BattleManager() {

    }

    // Starts and manages the battle
    public void battle() {

    }

    // Creates the computer-controlled opponent
    public BattleCharacter createOpponent() {

        return null;
    }

    // Returns the player's selected character
    public BattleCharacter getPlayerCharacter() {

        return character;
    }

    // Sets the player's selected character
    public void setPlayerCharacter(BattleCharacter character) {

        this.character = character;
    }

    // Returns the opponent character
    public BattleCharacter getOpponentCharacter() {

        return opponentCharacter;
    }

    // Sets the opponent character
    public void setOpponentCharacter(BattleCharacter opponentCharacter) {

        this.opponentCharacter = opponentCharacter;
    }
}