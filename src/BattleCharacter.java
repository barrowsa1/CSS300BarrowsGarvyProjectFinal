/**
 * Class Name: BattleCharacter
 * Description: This class stores and organizes the general information for each of the
 * battle characters in the array list.
 */

public abstract class BattleCharacter {
    //Here the different private strings are initialized that will be used
    //to set values for the array teamPlayers.
    private String characterType;
    private String characterName;
    private int characterHealth;
    private int characterPower;


    /**
     * Method Name: BattleCharacter()
     * Description: This method in the BattleCharacter class creates a character and assigns the
     * character type, character name, character health, and character power.
     *
     * @param characterType is the type entered for the battle character.
     * @param characterName is the name entered for the battle character.
     * @param characterHealth is the health stat entered for the battle character.
     * @param characterPower is the power entered for the battle character.
     *
     **/
    public BattleCharacter(String characterType, String characterName, int characterHealth, int characterPower){
        this.characterType = characterType;
        this.characterName = characterName;
        this.characterHealth = characterHealth;
        this.characterPower = characterPower;
    }

    /**
     * Method Name: displayDetails()
     * Description: This abstract method requires the subclasses Song
     * and Album to provide their own implementation for displaying
     * the specific details of each media item.
     */
    public abstract void displayDetails();

    /**
     * Method Name: toString()
     * Description: this method returns all of the BattleCharacter information as a string.
     *
     **/
    @Override
    public String toString(){
        return ("\n" + characterType +
                "\n Name: " + characterName +
                "\n Health: " + characterHealth +
                "\n Power: " + characterPower);
    }


    /**
     * Method name: getCharacterType()
     * Description: This method returns the character type.
     * @return characterType which is the character type.
     */

    public String getCharacterType(){
        return characterType;
    }

    /**
     * Method name: getCharacterName()
     * Description: This method returns the character name.
     * @return characterName which is the character's name.
     */

    public String getCharacterName(){
        return characterName;
    }


    /**
     * Method name: getCharacterHealth()
     * Description: This method returns the character's health stat.
     * @return characterHealth which is the character's health stat.
     */

    public int getCharacterHealth(){
        return characterHealth;
    }


    /**
     * Method name: getCharacterPower()
     * Description: This method returns the character's power stat.
     * @return characterPower which is the character's power stat.
     */

    public int getCharacterPower(){
        return characterPower;
    }

    /**
     * Method name: setCharacterHealth()
     * Description: This method changes the character's health after a battle
     * turn or after the character has been defeated.
     * @param characterHealth is the new health value for the battle character.
     */
    public void setCharacterHealth(int characterHealth){
        this.characterHealth = characterHealth;
    }

}