import java.util.Random;

public class BattleManager {

    // Instance variables
    private BattleCharacter character;
    private BattleCharacter opponentCharacter;

    // Constructor
    public BattleManager() {

    }

    /**
     * Method Name: battle()
     * Description: This method manages the battle between the selected team
     * character and the randomly generated opponent.
     */
    public void battle() {
        int playerAttackStrength = 0;
        int opponentAttackStrength = 0;

        //Here one if else statement handles all four possible character combinations.
        if (character instanceof Warrior && opponentCharacter instanceof Warrior) {
            Warrior playerWarrior = (Warrior) character;
            Warrior opponentWarrior = (Warrior) opponentCharacter;

            Attackable playerAttacker = (Attackable) playerWarrior;
            Attackable opponentAttacker = (Attackable) opponentWarrior;

            playerAttackStrength = playerAttacker.attack();
            opponentAttackStrength = opponentAttacker.attack();

            playerAttackStrength = playerAttackStrength - opponentWarrior.getCharacterDefense();
            opponentAttackStrength = opponentAttackStrength - playerWarrior.getCharacterDefense();
        }
        else if (character instanceof Warrior && opponentCharacter instanceof Mage) {
            Warrior playerWarrior = (Warrior) character;
            Mage opponentMage = (Mage) opponentCharacter;

            Attackable playerAttacker = (Attackable) playerWarrior;
            Attackable opponentAttacker = (Attackable) opponentMage;

            playerAttackStrength = playerAttacker.attack();
            opponentAttackStrength = opponentAttacker.attack();

            opponentAttackStrength = opponentAttackStrength - playerWarrior.getCharacterDefense();
        }
        else if (character instanceof Mage && opponentCharacter instanceof Warrior) {
            Mage playerMage = (Mage) character;
            Warrior opponentWarrior = (Warrior) opponentCharacter;

            Attackable playerAttacker = (Attackable) playerMage;
            Attackable opponentAttacker = (Attackable) opponentWarrior;

            playerAttackStrength = playerAttacker.attack();
            opponentAttackStrength = opponentAttacker.attack();

            playerAttackStrength = playerAttackStrength - opponentWarrior.getCharacterDefense();
        }
        else if (character instanceof Mage && opponentCharacter instanceof Mage) {
            Mage playerMage = (Mage) character;
            Mage opponentMage = (Mage) opponentCharacter;

            Attackable playerAttacker = (Attackable) playerMage;
            Attackable opponentAttacker = (Attackable) opponentMage;

            playerAttackStrength = playerAttacker.attack();
            opponentAttackStrength = opponentAttacker.attack();
        }

        //Here the final attack strengths are compared one time.
        System.out.println(character.getCharacterName() + "'s final attack strength: " +
                playerAttackStrength);
        System.out.println(opponentCharacter.getCharacterName() + "'s final attack strength: " +
                opponentAttackStrength);

        if (playerAttackStrength > opponentAttackStrength) {
            System.out.println(character.getCharacterName() + " wins the battle!");
        }
        else if (opponentAttackStrength > playerAttackStrength) {
            System.out.println(opponentCharacter.getCharacterName() + " wins the battle!");
        }
        else {
            System.out.println("The battle is a tie!");
        }
    }

    /**
     * Method Name: createOpponent()
     * Description: This method randomly creates either a Warrior or a Mage
     * as the computer-controlled opponent.
     * @return opponentCharacter which is the generated battle character.
     */
    public BattleCharacter createOpponent() {
        Random random = new Random();
        String[] opponentNames = {"Peter", "Wanda", "Tony", "Steve", "Natasha"};
        int nameIndex = random.nextInt(opponentNames.length);
        String opponentName = opponentNames[nameIndex];
        int opponentType = random.nextInt(2);
        int opponentHealth = random.nextInt(71) + 50;
        int opponentPower = random.nextInt(41) + 20;

        if (opponentType == 0) {
            int opponentDefense = random.nextInt(31) + 10;
            opponentCharacter = new Warrior("WARRIOR", opponentName,
                    opponentHealth, opponentPower, opponentDefense);
        }
        else {
            int opponentMana = random.nextInt(41) + 10;
            opponentCharacter = new Mage("MAGE", opponentName,
                    opponentHealth, opponentPower, opponentMana);
        }

        return opponentCharacter;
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