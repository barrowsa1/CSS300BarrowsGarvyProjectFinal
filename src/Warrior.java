/**
 * Class Name: Warrior
 * Description: This class extends the class BattleCharacter. It stores and organizes
 * the information specific to the warrior type, which is the information about
 * their defense strength.
 */
public class Warrior extends BattleCharacter implements Attackable{

    private int characterDefense;

    /**
     * Method Name: Warrior()
     * Description: This method in the BattleCharacter class creates a Warrior type character
     * and assigns the defense strength of the warrior.
     * It also takes the information from the BattleCharacter
     * class using the super.
     *
     * @param characterDefense is defense strength of the warrior.
     *
     **/
    public Warrior(String characterType, String characterName, int characterHealth, int characterPower, int characterDefense){
        super(characterType, characterName, characterHealth, characterPower);

        this.characterDefense = characterDefense;
    }


    /**
     * Method Name: toString()
     * Description: this method returns all of the Warrior information as a string. It
     * uses super to get the formatted information from the BattleCharacter class.
     *
     **/
    @Override
    public String toString() {
        return super.toString() + "\n Defense: " + characterDefense + "\n";
    }


    /**
     * Method Name: displayDetails()
     * Description: This method displays all of the Warriro battle character information
     * by calling the toString() method.
     */
    @Override
    public void displayDetails() {
        System.out.println(toString());
    }


    /**
     * Method Name: attack()
     * Description: This method returns the warrior's attack strength,
     * which is based on the warrior's character power.
     * @return characterPower which is the warrior's attack strength.
     */
    @Override
    public int attack(){
        return getCharacterPower();
    }


    /**
     * Method name: getCharacterDefense()
     * Description: This method returns the defense stat for the warrior.
     * @return characterDefense which is defense stat for the warrior.
     */
    public int getCharacterDefense() {
        return characterDefense;
    }
}