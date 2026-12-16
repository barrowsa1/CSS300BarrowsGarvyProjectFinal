/**
 * Class Name: Mage
 * Description: This class extends the class BattleCharacter. It stores and organizes
 * the information specific to the Mage type, which is the information about
 * their mana.
 */
public class Mage extends BattleCharacter implements Attackable{

    private int characterMana;

    /**
     * Method Name: Warrior()
     * Description: This method in the BattleCharacter class creates a Mage type character
     * and assigns the mana level of the Mage.
     * It also takes the information from the BattleCharacter
     * class using the super.
     *
     * @param characterMana is mana level of the Mage.
     *
     **/
    public Mage(String characterType, String characterName, int characterHealth, int characterPower, int characterMana){
        super(characterType, characterName, characterHealth, characterPower);

        this.characterMana = characterMana;
    }


    /**
     * Method Name: toString()
     * Description: this method returns all of the Mage information as a string. It
     * uses super to get the formatted information from the BattleCharacter class.
     *
     **/
    @Override
    public String toString() {
        return super.toString() + "\n Mana: " + characterMana + "\n";
    }


    /**
     * Method Name: displayDetails()
     * Description: This method displays all of the Mage battle character information
     * by calling the toString() method.
     */
    @Override
    public void displayDetails() {
        System.out.println(toString());
    }


    /**
     * Method Name: attack()
     * Description: This method combines the mage's character power and mana
     * and stores the result before returning the mage's attack strength.
     * @return mageAttackStrength which is the mage's combined attack strength.
     */
    @Override
    public int attack(){
        int mageAttackStrength = getCharacterPower() + getCharacterMana();
        return mageAttackStrength;
    }


    /**
     * Method name: getCharacterMana()
     * Description: This method returns the mana level for the Mage.
     * @return characterMana which is the mana level for the Mage.
     */
    public int getCharacterMana() {
        return characterMana;
    }
}