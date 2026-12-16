/*
 * I certify that the Java code I am submitting is all my own work.
 * None of the code is copied from any source or any person.
 * Signed: Ally Barrows and Jasi Garvey
 * Date: 12/15/2026
 */
/**
 * @author Ally Barrows and Jasi Garvey
 * Date: 12/15/2026
 * Class: CSS300
 * Assignment: Final Project
 * File Name: TeamManager.java
 * Description: This class manages the Monster Battle Arena menu and team.
 *
 * References: Zybooks, Programming in Java (Chapters 9, 12, and 13), W3Schools
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.io.File;
import java.io.FileNotFoundException;

public class TeamManager {
    //Here the scanner variable of the Scanner class is initialized.
    public static Scanner scanner = new Scanner(System.in);

    /**
     * Method Name: main()
     * Description: This method initializes teamPlayers and displays the menu
     * until the user chooses to quit.
     *
     * @param args are command-line arguments.
     */
    public static void main(String[] args) {
        ArrayList<BattleCharacter> teamPlayers = new ArrayList<BattleCharacter>();
        int userChoice = 0;

        //Here a while loop keeps the program running until the user enters 7.
        while (userChoice != 7) {
            displayMenu();
            userChoice = getMenuChoice();

            if (userChoice == 1) {
                displayTeam(teamPlayers);
            }
            else if (userChoice == 2) {
                addCharacter(teamPlayers);
            }
            else if (userChoice == 3) {
                battleOpponent(teamPlayers);
            }
            else if (userChoice == 4) {
                saveTeam(teamPlayers);
            }
            else if (userChoice == 5) {
                loadTeam(teamPlayers);
            }
            else if (userChoice == 6) {
                removeCharacter(teamPlayers);
            }
        }

        System.out.println("Thank you for using the Monster Battle Arena!");
    }

    /**
     * Method Name: displayMenu()
     * Description: This method displays all menu options.
     */
    public static void displayMenu() {
        System.out.println("=================================");
        System.out.println("MONSTER BATTLE ARENA");
        System.out.println("=================================");
        System.out.println("1. View team");
        System.out.println("2. Add character");
        System.out.println("3. Battle opponent");
        System.out.println("4. Save team");
        System.out.println("5. Load team");
        System.out.println("6. Remove character");
        System.out.println("7. Quit");
        System.out.println();
    }

    /**
     * Method Name: getMenuChoice()
     * Description: This method validates the user's menu choice.
     * @return choice is the valid menu number entered by the user.
     */
    public static int getMenuChoice() {
        int choice = 0;
        boolean validChoice = false;

        while (validChoice == false) {
            try {
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                if (choice >= 1 && choice <= 7) {
                    validChoice = true;
                }
                else {
                    System.out.println("Please enter a valid number (1 - 7)");
                }
            }
            catch (InputMismatchException exception) {
                System.out.println("Please enter a valid number (1 - 7)");
                scanner.nextLine();
            }
        }

        return choice;
    }

    /**
     * Method Name: displayTeam()
     * Description: This method displays all battle characters in teamPlayers.
     * @param teamPlayers array list. The characters in this list are displayed.
     */
    public static void displayTeam(ArrayList<BattleCharacter> teamPlayers) {
        if (teamPlayers.size() < 1) {
            System.out.println("There are no players in the team yet.");
            System.out.println();
        }
        else {
            for (int i = 0; i < teamPlayers.size(); i++) {
                System.out.println(teamPlayers.get(i).toString());
            }
        }
    }

    /**
     * Method Name: addCharacter()
     * Description: This method collects information and adds a Warrior or Mage.
     * @param teamPlayers array list. The new character is added to this list.
     */
    public static void addCharacter(ArrayList<BattleCharacter> teamPlayers) {
        String type;
        String name;
        int health = 0;
        int power = 0;
        int defense = 0;
        int mana = 0;

        if (teamPlayers.size() < 10) {
            System.out.print("Enter the character type (WARRIOR or MAGE): ");
            type = scanner.nextLine();
            type = type.toUpperCase();

            while (!type.equals("WARRIOR") && !type.equals("MAGE")) {
                System.out.print("Please enter a valid character type (WARRIOR or MAGE): ");
                type = scanner.nextLine();
                type = type.toUpperCase();
            }

            System.out.print("Enter the character name: ");
            name = scanner.nextLine();

            while (name.trim().isEmpty()) {
                System.out.print("Please enter a valid name (not empty space): ");
                name = scanner.nextLine();
            }

            System.out.print("Enter the character's health level (1 - 120): ");
            boolean validLevel = false;
            while (validLevel == false) {
                try {
                    health = scanner.nextInt();
                    if (health > 0 && health < 121) {
                        validLevel = true;
                    }
                    else {
                        System.out.print("Please enter a valid health level between (1 - 120): ");
                    }
                }
                catch (InputMismatchException exception) {
                    System.out.print("Please enter a valid health level between (1 - 120): ");
                    scanner.nextLine();
                }
            }
            scanner.nextLine();

            System.out.print("Enter the character's attack power (1 - 120): ");
            boolean validPower = false;
            while (validPower == false) {
                try {
                    power = scanner.nextInt();
                    if (power > 0 && power < 121) {
                        validPower = true;
                    }
                    else {
                        System.out.print("Please enter a valid attack power between (1 - 120): ");
                    }
                }
                catch (InputMismatchException exception) {
                    System.out.print("Please enter a valid attack power between (1 - 120): ");
                    scanner.nextLine();
                }
            }
            scanner.nextLine();

            if (type.equals("WARRIOR")) {
                System.out.print("Enter defense level (1 - 120): ");
                boolean validDefense = false;

                while (validDefense == false) {
                    try {
                        defense = scanner.nextInt();
                        if (defense > 0 && defense < 121) {
                            validDefense = true;
                        }
                        else {
                            System.out.print("Please enter a valid defense level between (1 - 120): ");
                        }
                    }
                    catch (InputMismatchException exception) {
                        System.out.print("Please enter a valid defense level between (1 - 120): ");
                        scanner.nextLine();
                    }
                }
                scanner.nextLine();

                teamPlayers.add(new Warrior(type, name, health, power, defense));
                System.out.println("\nWarrior character added successfully!\n");
            }
            else {
                System.out.print("Enter Mana level (1 - 120): ");
                boolean validMana = false;

                while (validMana == false) {
                    try {
                        mana = scanner.nextInt();
                        if (mana > 0 && mana < 121) {
                            validMana = true;
                        }
                        else {
                            System.out.print("Please enter a valid mana level (1 - 120): ");
                        }
                    }
                    catch (InputMismatchException exception) {
                        System.out.print("Please enter a valid mana level (1 - 120): ");
                        scanner.nextLine();
                    }
                }
                scanner.nextLine();

                teamPlayers.add(new Mage(type, name, health, power, mana));
                System.out.println("\nMage character added successfully!\n");
            }
        }
        else {
            System.out.println("Your team is full! You can only have 10 characters.");
        }
    }

    /**
     * Method Name: battleOpponent()
     * Description: This method finds a selected team character and starts a battle.
     * @param teamPlayers array list. The selected character comes from this list.
     */
    public static void battleOpponent(ArrayList<BattleCharacter> teamPlayers) {
        if (teamPlayers.size() < 1) {
            System.out.println("You need to add a character before battling.");
            System.out.println();
        }
        else {
            System.out.print("Enter the name of the character you want to battle with: ");
            String userSearch = scanner.nextLine();

            while (userSearch.trim().isEmpty()) {
                System.out.print("Please enter a valid name (not empty space): ");
                userSearch = scanner.nextLine();
            }

            boolean found = false;
            BattleCharacter selectedCharacter = null;

            for (int i = 0; i < teamPlayers.size(); i++) {
                if (teamPlayers.get(i).getCharacterName().equalsIgnoreCase(userSearch)) {
                    selectedCharacter = teamPlayers.get(i);
                    found = true;
                    break;
                }
            }

            if (found == true) {
                System.out.println("Selected character:");
                System.out.println(selectedCharacter.toString());

                BattleManager battleManager = new BattleManager();
                battleManager.setPlayerCharacter(selectedCharacter);
                battleManager.createOpponent();
                battleManager.battle();
            }
            else {
                System.out.println("The battle character could not be found.");
            }
        }
    }

    /**
     * Method Name: removeCharacter()
     * Description: This method searches teamPlayers and removes a matching character.
     * @param teamPlayers array list. The matching character is removed from this list.
     */
    public static void removeCharacter(ArrayList<BattleCharacter> teamPlayers) {
        if (teamPlayers.size() < 1) {
            System.out.println("There are no characters in the team to remove.");
            System.out.println();
        }
        else {
            System.out.print("Enter the name of the character you want to remove: ");
            String userSearch = scanner.nextLine();

            while (userSearch.trim().isEmpty()) {
                System.out.print("Please enter a valid name (not empty space): ");
                userSearch = scanner.nextLine();
            }

            boolean found = false;

            for (int i = 0; i < teamPlayers.size(); i++) {
                if (teamPlayers.get(i).getCharacterName().equalsIgnoreCase(userSearch)) {
                    System.out.println(teamPlayers.get(i).getCharacterName() +
                            " was removed from the team.");
                    teamPlayers.remove(i);
                    found = true;
                    break;
                }
            }

            if (found == false) {
                System.out.println("The battle character could not be found.");
            }
        }
    }

    /**
     * Method Name: saveTeam()
     * Description: This method saves teamPlayers into collection.txt.
     * @param teamPlayers array list. The characters in this list are saved.
     */
    public static void saveTeam(ArrayList<BattleCharacter> teamPlayers) {
        try {
            PrintWriter output = new PrintWriter(new FileWriter("characterData/updatedCollection.txt"));

            for (int i = 0; i < teamPlayers.size(); i++) {
                if (teamPlayers.get(i) instanceof Warrior) {
                    Warrior warrior = (Warrior) teamPlayers.get(i);
                    output.println(warrior.getCharacterType() + "|" + warrior.getCharacterName() + "|" +
                            warrior.getCharacterHealth() + "|" + warrior.getCharacterPower() + "|" +
                            warrior.getCharacterDefense());
                }
                else if (teamPlayers.get(i) instanceof Mage) {
                    Mage mage = (Mage) teamPlayers.get(i);
                    output.println(mage.getCharacterType() + "|" + mage.getCharacterName() + "|" +
                            mage.getCharacterHealth() + "|" + mage.getCharacterPower() + "|" +
                            mage.getCharacterMana());
                }
            }

            output.close();
            System.out.println("File successfully saved!");
        }
        catch (IOException exception) {
            System.out.println("An error occurred while saving the team.");
        }
    }

    /**
     * Method Name: loadTeam()
     * Description: This method loads saved characters and reports invalid records.
     * @param teamPlayers array list. Valid loaded characters are added to this list.
     */
    public static void loadTeam(ArrayList<BattleCharacter> teamPlayers) {
        try {
            Scanner input = new Scanner(new File("characterData/collection.txt"));

            while (input.hasNextLine() && teamPlayers.size() < 10) {
                String line = input.nextLine();
                String[] itemInfo = line.split("\\|");
                boolean validLine = false;

                if (itemInfo.length == 5) {
                    if (itemInfo[0].equals("WARRIOR") || itemInfo[0].equals("MAGE")) {
                        validLine = true;
                    }
                }

                if (validLine == true) {
                    try {
                        int health = Integer.parseInt(itemInfo[2]);
                        int power = Integer.parseInt(itemInfo[3]);
                        int special = Integer.parseInt(itemInfo[4]);

                        if (health > 0 && health <= 120 && power > 0 &&
                                power <= 120 && special > 0 && special <= 120) {
                            if (itemInfo[0].equals("WARRIOR")) {
                                teamPlayers.add(new Warrior(itemInfo[0], itemInfo[1],
                                        health, power, special));
                            }
                            else {
                                teamPlayers.add(new Mage(itemInfo[0], itemInfo[1],
                                        health, power, special));
                            }
                        }
                        else {
                            System.out.println("Invalid file information: " + line);
                        }
                    }
                    catch (NumberFormatException exception) {
                        System.out.println("Invalid file information: " + line);
                    }
                }
                else {
                    System.out.println("Invalid file information: " + line);
                }

                if (teamPlayers.size() == 10 && input.hasNextLine()) {
                    System.out.println("Your team is full! Not all characters could be loaded.");
                }
            }

            input.close();
            System.out.println("File successfully loaded!");
            System.out.println();
        }
        catch (FileNotFoundException exception) {
            System.out.println("The teamPlayers file information couldn't be loaded.");
        }
    }
}
