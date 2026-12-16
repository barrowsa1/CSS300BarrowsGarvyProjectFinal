/*
 * I certify that the Java code I am submitting is all my own work.
 * None of the code is copied from any source or any person.
 * I did not use AI to generate the code for my program.
 * Signed: Ally Barrows and Jasi Garvey
 * Date: 12/15/2026
 */
/**
 * @author Ally Barrows and Jasi Garvey
 * Date: 12/15/2026
 * Class: CSS300
 * Assignment: Final Project
 * File Name: Main.java
 * Description:
 *
 * References: Zybooks, Programming in Java (Chapters 9, 12, & 13), W3Schools
 */

//Here the different outside classes that are going to be used are imported into the program.
import java.util.Scanner;
import java.util.ArrayList;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.io.File;
import java.io.FileNotFoundException;



public class Main{
    //Here the scanner variable of the Scanner class is initialized
    public static Scanner scanner = new Scanner(System.in);

    /**
     * Method Name: main()
     * Description: This is the main method of the program. It initializes
     * the teamPlayers array list and uses a while loop to display the menu
     * and call the appropriate methods based on the user's menu choice.
     *
     * No arguments are used in this program.
     */
    public static void main(String[] args){
        //Here the different variables in the program are initialized
        //(userChoice and arraylist mediaItems)
        ArrayList<BattleCharacter> teamPlayers = new ArrayList<>();
        int userChoice = 0;

        //Here a while loop  is used to make sure the program keeps running until the user enters 6,
        //which is the option to quit.
        while(userChoice != 6){

            //Here the displayMenu method is called
            displayMenu();

            //Here userChoice is set to the value returned from getMenuChoice
            userChoice = getMenuChoice();

            //If the user enters 1, the method displayItems is called
            if (userChoice == 1){
                displayTeam(teamPlayers);


            }

            //If the user enters 2, the method itemSearch is called
            else if (userChoice == 2){
                addCharacter(teamPlayers);

            }

            //If the user enters 3, the method itemInformation is called.
            else if (userChoice == 3){
                battleOpponent(teamPlayers);
            }

            //If the user enters 4, the method saveFile is called.
            else if (userChoice == 4){
                saveTeam(teamPlayers);
            }

            //If the user enters 5, the method loadFile is called.
            else if (userChoice == 5){
                loadTeam(teamPlayers);
            }
        }

        //If the user enters 6, they have broken out of the while loop and
        //the program displays this closing message before terminating
        System.out.println("Thank you for using the Monster Battle Arena!");
    }



    /**
     * Method Name: displayMenu()
     * Description: This method displays all of the different user options that the game can perform.
     *
     * @param There are no parameters for this method as it doesn't return anything.
     **/

    public static void displayMenu(){
        System.out.println("=================================");
        System.out.println("MONSTER BATTLE ARENA");
        System.out.println("=================================");
        System.out.println("1. View team");
        System.out.println("2. Add character");
        System.out.println("3. Battle opponent");
        System.out.println("4. Save team");
        System.out.println("5. Load team");
        System.out.println("6. Quit");
        System.out.println();
    }

    /**
     * Method Name: getMenuChoice()
     * Description: This method gets the users choice for what task they want to perform.
     * The different choices are shown via the displayMenu method, so that they know what
     * options are possible. Input validation is also used.
     *
     * @param no parameters are used as the scanner is static.
     * @return choice variable value is created in this method and returned.
     * This value is the users choice for which menu option they want to choose
     *
     */

    public static int getMenuChoice(){

        //Here the user's choice is taken in as an integer and stored in the variable choice
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        //Here a while loop is used to ensure a valid user value between 1 and 4 is entered
        while (choice < 1 || choice > 6){
            System.out.println("Please enter a valid number (1 - 6)");
            choice = scanner.nextInt();
            scanner.nextLine();
        }

        //Here choice is returned
        return choice;
    }

    /**
     * Method Name: displayTeam()
     * Description: This method displays all the characters held in the array list
     * mediaItems.
     *
     * @param teamPlayers array list. All of the items in the array list teamPlayers is printed out.
     * using Systemout.println and the toString.
     *
     */

    public static void displayTeam(ArrayList<BattleCharacter> teamPlayers){
        //Here an if else statement is used to determine what process the program should run.
        //If the size of the array list is less than 1, then there are no items in the collection
        //and a message indicating this is printed.
        if (teamPlayers.size() < 1){
            System.out.println("There are no players in the team yet. ");
            System.out.println("");
        }
        //Here the program runs if the array list is 1 or greater.
        else{

            //Here the for loop iterates through all of the java array teamPlayers and prints
            //the each of the items.
            for(int i = 0; i < teamPlayers.size(); i++){
                System.out.println(teamPlayers.get(i).toString());
            }
        }
    }

    /**
     * Method Name: addCharacter()
     * Description: This method gets all of the battle character information
     * from the user to generate the new teamPlayer object. It uses input validation
     * and creates the right class depending on if it
     * is a Warrior or a Mage.
     *
     * @param teamPlayers array list. Either
     * a Warrior character object or Mage character object is added on to the teamPlayers array
     * list using the correct corresponding class.
     *
     */

    public static void addCharacter(ArrayList<BattleCharacter> teamPlayers) {
        //Here the different variables used to hold the BattleCharacter
        // information are initialized.
        String type;
        String name;
        int health;
        int power;
        int defense;
        int mana;


        if (teamPlayers.size() < 10) {
            //Here the program asks the user for the character type.
            System.out.print("Enter the character type (WARRIOR or MAGE): ");
            type = scanner.nextLine();
            type = type.toUpperCase();

            //Here the program uses a while loop for input validation.
            while (!type.equals("WARRIOR") && !type.equals("MAGE")) {
                System.out.print("Please enter a valid character type. (WARRIOR or MAGE): ");
                type = scanner.nextLine();
                type = type.toUpperCase();
            }

            //Here the program asks the user for the character name.
            System.out.print("Enter the character name: ");
            name = scanner.nextLine();


            //Here the program uses a while loop for input validation.
            while (name.trim().isEmpty()) {
                System.out.print("Please enter a valid name (not empty space): ");
                name = scanner.nextLine();
            }

            //Here the program asks the user for the character's health level
            System.out.print("Enter the character's health level (0 - 120): ");

            //Here the program uses a try and catch statement for input validation.
            boolean validLevel = false;

            while (validLevel == false) {
                try {
                    health = scanner.nextInt();

                    if ((health > 0) && (health < 121)) {
                        validLevel = true;
                    } else {
                        System.out.print("Please enter a valid health level between (0 - 120): ");
                    }
                } catch (InputMismatchException exception) {
                    System.out.print("Please enter a valid health level between (0 - 120): ");
                    scanner.nextLine();
                }

            }

            scanner.nextLine();

            //Here the program asks the user for the character's health level
            System.out.print("Enter the character's attack power (0 - 120): ");

            //Here the program uses a try and catch statement for input validation.
            boolean validPower = false;

            while (validPower == false) {
                try {
                    power = scanner.nextInt();

                    if ((power > 0) && (power < 121)) {
                        validPower = true;
                    } else {
                        System.out.print("Please enter a valid attack power between (0 - 120): ");
                    }
                } catch (InputMismatchException exception) {
                    System.out.print("Please enter a valid attack power between (0 - 120): ");
                    scanner.nextLine();
                }

            }

            scanner.nextLine();


            //Here the program uses an if else statement to determine what additional
            // BattleCharacter type information needs to be gathered from the user that
            //will be added on to the teamPlayers array list.
            //This if statement runs if the type equals WARRIOR.
            if (type.equals("WARRIOR")) {
                System.out.print("Enter defense level (0 - 120): ");
                //Here the program uses a try and catch statement for input validation.
                boolean validDefense = false;

                while (validDefense == false) {
                    try {
                        defense = scanner.nextInt();

                        if ((defense > 0) && (defense < 121)) {
                            validDefense = true;
                        } else {
                            System.out.print("Please enter a valid defense level between (0 - 120): ");
                        }
                    } catch (InputMismatchException exception) {
                        System.out.print("Please enter a valid health level: ");
                        scanner.nextLine();
                    }

                }

                scanner.nextLine();

                //The program adds on a song array media item object because the type was equal
                //to SONG and specifically adds on the information of genre.
                teamPlayers.add(new Warrior(type, name, health, power, defense));

                //Here this print statement tells the user that their song was successfully
                //added to the mediaItems list.
                System.out.println("\n Warrior character added successfully! \n");
            }

            //Here the program runs if the type is MAGE because that is the only other
            //option due to input validation earlier in the program.
            else {
                //Here the program uses a try and catch statementfor input validation.
                System.out.print("Enter Mana level (0 - 120): ");


                boolean validMana = false;

                while (validMana == false) {
                    try {
                        mana = scanner.nextInt();

                        if ((mana > 0) && (mana < 120)) {
                            validMana = true;
                        } else {
                            System.out.print("Please enter a valid mana level (1 - 120): ");
                        }
                    } catch (InputMismatchException exception) {
                        System.out.print("Please enter a valid mana level (1 - 120): ");
                        scanner.nextLine();
                    }
                }


                scanner.nextLine();


                //The program adds on a album media item array object because the type
                // is technically equal to ALBUM and specifically adds on the information
                // of how many tracks are in the album .
                teamPlayers.add(new Mage(type, name, health, power, mana));

                //Here this print statement tells the user that their album media item
                // was successfully added to the media items list.
                System.out.println("\n Mage character added successfully! \n");


            }
        }
        else {
            System.out.println("Your team is full! You can only have 10 characters.");
        }
    }


    /**
     * Method Name: battleOpponent()
     * Description:
     *
     * @param teamPlayers array list.
     *
     */

    public static void battleOpponent(ArrayList<BattleCharacter> teamPlayers) {

    }



    /**
     * Method Name: saveTeam()
     * Description: This method saves all of the battle characters stored in the
     * teamPlayers array list into the collection.txt file. It uses a for loop
     * and if else statement to determine whether each item is a Warrior or Mage
     * and writes the information using the required file format.
     *
     * @param teamPlayers array list. The battle characters stored in this array list
     * are written into the collection.txt file.
     */
    public static void saveTeam(ArrayList<BattleCharacter> teamPlayers) {

        //Here a try statement is used to attempt to open the collection.txt file
        //so that the program can write the team player information into it
        try {
            //Here a PrintWriter and FileWriter are used to open the collection.txt file
            //so that the program can write the media item information into it
            PrintWriter output = new PrintWriter(new FileWriter("collection.txt"));

            //Here a for loop is used to iterate through all of the teamPlayers
            //stored in the mediaItems array list.
            for (int i = 0; i < teamPlayers.size(); i++) {

                //Here an if statement checks whether the current media item is a Song object.
                if (teamPlayers.get(i).getCharacterType().equals("WARRIOR")) {
                    //Here the current media item is converted into a Warrior object
                    //so that the program can access the warrior-specific information. This
                    //is an example of casting.
                    Warrior warrior = (Warrior) teamPlayers.get(i);

                    //Here the program writes the warrior information into the file using
                    //the required format of TYPE|Name|Health|Power|Defense.
                    output.println(warrior.getCharacterType() + "|" + warrior.getCharacterName() + "|" +
                            warrior.getCharacterHealth() + "|" + warrior.getCharacterPower() + "|" +
                            warrior.getCharacterDefense());

                }
                else {
                    //Here the current team player is converted into an Mage object
                    //so that the program can access the mage-specific information.
                    Mage mage = (Mage) teamPlayers.get(i);

                    //Here the program writes the mage information into the file using
                    //the required format of TYPE|Name|Health|Power|Mana.
                    output.println(mage.getCharacterType() + "|" + mage.getCharacterName() + "|" +
                            mage.getCharacterHealth() + "|" + mage.getCharacterPower() + "|" +
                            mage.getCharacterMana());
                }
            }
            System.out.println("File successfully saved!");

            //Here the PrintWriter is closed.
            output.close();
        }
        catch (IOException exception) {
            System.out.println("An error occurred while saving the team.");
        }
    }


    /**
     * Method Name: loadTeam()
     * Description: This method loads the saved team player information from
     * the collection.txt file and adds the items back into the team player
     * array list. It uses a while loop to read each line and an if else
     * statement to determine whether to create a Warrior or Mage object.
     *
     * @param teamPlayers array list. The Warrior and Mage objects created
     * from the information in the file are added to this array list.
     */
    public static void loadTeam(ArrayList<BattleCharacter> teamPlayers) {
        //Here a try statement is used to attempt to open the collection.txt file
        //so that the program can read the saved team player information.
        try {
            Scanner input = new Scanner(new File("collection.txt"));

            //Here a while loop reads each line from the collection.txt file
            //until there are no more lines to read.
            while (input.hasNextLine() && teamPlayers.size() < 10) {
                String line = input.nextLine();

                //Here the split() method separates the teamPlayer information
                //using the pipe character.
                String[] itemInfo = line.split("\\|");

                //Here an if statement checks whether the team player is a WARRIOR.
                if (itemInfo[0].equals("WARRIOR")) {
                    //Here a new Warrior object is created using the information
                    //that was read from the collection.txt file.
                    Warrior warrior = new Warrior(itemInfo[0], itemInfo[1], Integer.parseInt(itemInfo[2]),
                            Integer.parseInt(itemInfo[3]), Integer.parseInt(itemInfo[4]));
                    //Here the new Warrior object is added to the teamPlayers arrayList.
                    teamPlayers.add(warrior);

                }
                else {
                    //Here a new Mage object is created using the information
                    //that was read from the collection.txt file
                    Mage mage = new Mage(itemInfo[0], itemInfo[1], Integer.parseInt(itemInfo[2]),
                            Integer.parseInt(itemInfo[3]), Integer.parseInt(itemInfo[4]));

                    //Here the new Album object is added to the mediaItems ArrayList.
                    teamPlayers.add(mage);
                }

                if ((teamPlayers.size() == 10) && input.hasNextLine()){
                    System.out.println("Your team is full! Not all characters could be loaded.");
                }
            }

            System.out.println("File successfully loaded! \n");

            //Here the Scanner is closed
            input.close();

        }
        catch (FileNotFoundException exception) {
            System.out.println("The teamPlayers file information couldn't be loaded.");
        }
    }
}