import Droid.BlankDroid;
import Droid.SnakeDroid;

import java.util.ArrayList;
import java.util.Scanner;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.io.FileNotFoundException;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.stream.Stream;
import javafx.embed.swing.JFXPanel;

public class MainActions {


    ArrayList<BlankDroid> droidArray = new ArrayList<BlankDroid>();
    ArrayList<BlankDroid> CreatedDroidsArray = new ArrayList<BlankDroid>();
    ArrayList<BlankDroid> team1 = new ArrayList<BlankDroid>();
    ArrayList<BlankDroid> team2 = new ArrayList<BlankDroid>();;
    protected int battleType;
    protected int chooseDroidBattle;
    protected boolean inputValid;
    protected int retryBattleCreation=1;
    protected int teamCreationCounter;
    protected int maxsize = 4;
    protected int teamsize=0;
    protected int[] teamsizes=new int[2];
    //
    protected int chooseDroidCreate;
    protected String giveDroidName;
    //
    protected int mainMenuSwitch=1;
    protected String logPath = "C:\\Users\\Printec\\Desktop\\battle_log.txt";
    protected String backgroundOST = "C:\\Users\\Printec\\Downloads\\alex-productions-underwater-city.mp3";
    //region





    Scanner scan = new Scanner(System.in);
    final JFXPanel fxPanel = new JFXPanel();
    public void DroidOptionsCreation(){

        droidArray.add(new BlankDroid("name"));
        droidArray.add(new SnakeDroid("name"));

    }

    public void createDroid(){
        BlankDroid newDroid;
        System.out.println("Creation was started, choose a droid to create");
        for (int counter = 0; counter < droidArray.size(); counter++) {
            System.out.println("Option " + counter + " press " + counter + " for:" + "\n" + droidArray.get(counter));
        }
        chooseDroidCreate=scan.nextInt();
        scan.nextLine();
        System.out.println("Give it a name");
        giveDroidName = scan.nextLine();
        switch (chooseDroidCreate){
           case 0:{
               newDroid= new BlankDroid(giveDroidName);
               CreatedDroidsArray.add(newDroid);
               System.out.println("U created "+ newDroid);
               break;
           }
            case 1:{
                newDroid= new SnakeDroid(giveDroidName);
                CreatedDroidsArray.add(newDroid);
                System.out.println("U created "+ newDroid);
                break;
            }
             default:{
                 System.out.println("This is wrong, creation canceled");
                 break;
             }
        }


    };


    public void mainMenu(){
        AudioManager ost = new AudioManager();
        AudioManager soundEfect = new AudioManager();
        ost.playBackgroundMusic(backgroundOST);

while(!(mainMenuSwitch ==0)) {
    System.out.println(  "Main menu   \nPress 1 battle \nPress 2 Read the log \nPress 3 Exit \nPress 4 Music on \nPress 5 music off\nPress 6 create droids  ");
    mainMenuSwitch = scan.nextInt();
    switch (mainMenuSwitch) {
        case 1: {
            PrintStream originalOut = System.out;
            FileOutputStream fileOutput = null;
            PrintStream fileStream = null;

            try {
                // --- SETUP THE LOGGER ---

                fileOutput = new FileOutputStream(logPath);
                fileStream = new PrintStream(fileOutput);

                TeePrintStream teeStream = new TeePrintStream(originalOut, fileStream);
                System.setOut(teeStream); // All 'System.out' calls now go to both console and file

                System.out.println("Log file setup complete.");

                // 2. Move createBattle() *inside* the try block.
                //    This ensures its output is logged and that 'finally'
                //    will run even if createBattle() throws an error.
                createBattle();

            } catch (FileNotFoundException e) {
                // If setup fails, print error to the *original* console
                originalOut.println("Error setting up log file: " + e.getMessage());
            } finally {
                System.out.println("...Closing log file.");

                // 3. Restore the original System.out *first*.
                //    This ensures all following messages (even errors) go to the console.
                System.setOut(originalOut);

                // 4. Safely close the streams (wrapper stream first)
                //    We check for null in case the setup failed before they were assigned.
                if (fileStream != null) {
                    fileStream.close();
                }
                if (fileOutput != null) {
                    try {
                        fileOutput.close();
                    } catch (java.io.IOException e) {
                        System.out.println("Error closing file output stream: " + e.getMessage());
                    }
                }
                System.out.println("Log file closed.");

            }
            break;
        }
        case 2: {


// The 'try-with-resources' statement automatically closes the 'stream'
            try (Stream<String> stream = Files.lines(Paths.get(logPath))) {

                System.out.println("--- Reading from battle_log.txt ---");

                // This loops through every line in the file and prints it
                stream.forEach(System.out::println);

                System.out.println("--- End of log ---");

            } catch (IOException e) {
                System.err.println("Error reading the log file: " + e.getMessage());
            }
            break;
        }
        case 3: {
            System.out.println("U chose exit");
            System.exit(0);
        }
        case 4: {
            ost.playBackgroundMusic(backgroundOST);
            break;
        }
        case 5: {
            ost.stopBackgroundMusic();
            break;
        }
        case 6:{
            createDroid();
            break;
        }
        default: {
            System.out.println("Wrong input");
            break;
        }
    }
}


        /*System.out.println("MAIN MENU\n pres 1 for battle");
        createDroid();
        createDroid();
        createBattle();*/
    }

public void createBattle(){
    while(retryBattleCreation ==1)
    {

        System.out.println("Start battle \n option 1 1vs1 \n option 2 team vs team");

        battleType = scan.nextInt();
        switch (battleType)
        {
            case 1:
                System.out.println("U chose 1vs1");
                //чого 3 в лічильнику?бо я так схотів
                for(teamCreationCounter=0 ;teamCreationCounter<2; teamCreationCounter++) {
                    System.out.println("Choose 1 droid for the team " + teamCreationCounter);
                    for (int counter = 0; counter < CreatedDroidsArray.size(); counter++) {
                        System.out.println("Option " + counter + " press " + counter + " for:" + "\n" + CreatedDroidsArray.get(counter));
                    }
                    inputValid=false;
                    do {
                        chooseDroidBattle = scan.nextInt();
                        if (chooseDroidBattle >= 0 && chooseDroidBattle < CreatedDroidsArray.size()) {
                            if (teamCreationCounter == 0) {
                                team1.add(CreatedDroidsArray.get(chooseDroidBattle));
                            } else {
                                team2.add(CreatedDroidsArray.get(chooseDroidBattle));
                            }
                            inputValid = true;
                        } else {
                            System.out.println("invalid option");
                            inputValid = false;
                        }
                        teamsizes[teamCreationCounter]=teamsize;
                    } while (!inputValid);



                }

                BattleManager battle1vs1 = new BattleManager(battleType, team1, team2);
                //battle1vs1.
                battle1vs1.battleStart();
                team1.clear();
                team2.clear();



                retryBattleCreation=0;
             break;



            case 2:
                System.out.println("U chose team vs team");
                //why 3?
                for(teamCreationCounter=1 ;teamCreationCounter<3; teamCreationCounter++) {
                    ArrayList<BlankDroid> currentTeam = (teamCreationCounter == 1) ? team1 : team2;
                    System.out.println("Choose minimal of 2 or maximal of "+maxsize+" droids for the team " + teamCreationCounter);
                    System.out.println("to stop pres -1");
                    for (int counter = 0; counter < CreatedDroidsArray.size(); counter++) {
                        System.out.println("Option " + counter + " press " + counter + " for:" + "\n" + CreatedDroidsArray.get(counter));

                    }
                    teamsize=0;
                    inputValid=false;
                    do {

                        chooseDroidBattle = scan.nextInt();
                        if (chooseDroidBattle == -1) {
                            if (teamsize >= 2) {
                                inputValid = true;
                            } else {
                                System.out.println("You need at least 2 droids!");
                                inputValid = false;
                            }
                        } else if (chooseDroidBattle >= 0 && chooseDroidBattle < CreatedDroidsArray.size()) {
                            currentTeam.add(CreatedDroidsArray.get(chooseDroidBattle));
                            teamsize++;
                            inputValid = (teamsize >= maxsize); // Auto-finish if max reached
                        } else {
                            System.out.println("invalid option");
                            inputValid = false;
                        }

                    } while (!inputValid);

                    //BattleManager battle1vs1 = new BattleManager(battleType);
                    //battle1vs1.

                }
                BattleManager battleTeamVsTeam = new BattleManager(battleType, team1, team2,teamsizes[0],teamsizes[1]);
                battleTeamVsTeam.battleStart();

                team1.clear();
                team2.clear();
                retryBattleCreation=0;
                break;
            default:
                System.out.println("try again");
                break;
        }


    }
}
}
