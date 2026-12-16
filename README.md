# Monster Battle Arena

Monster Battle Arena is a console-based Java game for creating a team of
Warriors and Mages and battling randomly generated opponents.

**Course:** CSS 300 – Programming II (Java)  
**Authors:** Ally Barrows and Jasmine (Jasi) Garvey

## Features

- View, add, and remove characters from a team of up to 10.
- Battle a computer-generated Warrior or Mage with a selected team member.
- Save the current team to a text file and load characters from the starter
  collection.
- Validate menu input and character statistics.

Characters share an abstract `BattleCharacter` superclass. `Warrior` and `Mage`
extend it and implement the `Attackable` interface. Warriors have a defense
stat; Mages have mana, which contributes to their attack strength.

## Requirements

- Java Development Kit (JDK)
- IntelliJ IDEA (optional; command-line instructions are also provided)

## Run the Program

### IntelliJ IDEA

1. Clone or download this repository and open the project folder in IntelliJ
   IDEA.
2. In the project settings, select an installed JDK.
3. Open `src/TeamManager.java` and run its `main` method.
4. Ensure the program's working directory is the project root. The game reads
   and writes files under `characterData/`.

### Command line

From the project root, compile the source files and start the menu:

```shell
javac -d out src/Attackable.java src/BattleCharacter.java src/BattleManager.java src/Mage.java src/TeamManager.java src/Warrior.java
java -cp out TeamManager
```

## Menu

| Option | Action |
|---|---|
| 1 | View the current team |
| 2 | Add a Warrior or Mage |
| 3 | Battle an opponent using a team character |
| 4 | Save the current team |
| 5 | Load characters from the collection file |
| 6 | Remove a character by name |
| 7 | Quit |

The team starts empty each time the program is launched. Add a character or
load the collection before viewing or battling. Character names are used to
select a battle participant and to remove a team member.

## Character Data Files

The loader reads `characterData/collection.txt`. Saving writes the current team
to `characterData/updatedCollection.txt`; it does not overwrite the collection
file used for loading.

Each record is a single pipe-separated line with five fields:

```text
TYPE|Name|Health|AttackPower|Extra
```

| Field | Description |
|---|---|
| `TYPE` | `WARRIOR` or `MAGE` (uppercase) |
| `Name` | Character name |
| `Health` | Whole number from 1 to 120 |
| `AttackPower` | Whole number from 1 to 120 |
| `Extra` | Warrior defense or Mage mana; whole number from 1 to 120 |

Example:

```text
WARRIOR|Ava|120|25|10
MAGE|Thomas|100|30|15
MAGE|Jake|98|20|37
```

Records with an invalid field count, type, or numeric value are reported and
skipped. Loading adds valid records to the current team and stops when the team
reaches 10 characters.

## Testing

No automated test suite is included. To check the program manually, try each
menu option, enter invalid menu and statistic values, add more than 10
characters, load valid and invalid records, and run a battle with each
character type.

## Team Responsibilities

- **Jasmine (Jasi) Garvey:** Program entry point and menu flow, user input,
  team display, and the character hierarchy.
- **Ally Barrows:** Battle system, file input/output, team management, and
  exception handling.

Both team members contributed to project design, testing, documentation, and
GitHub collaboration.