import Droid.BlankDroid;
import Droid.SnakeDroid;


import java.util.ArrayList;
import java.util.Scanner;


// Add these imports for logging
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.io.FileNotFoundException;
import javafx.embed.swing.JFXPanel;




//"C:\Users\Printec\Downloads\alex-productions-underwater-city.mp3"
public class Main {


    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String startSoundOst = "C:\\Users\\Printec\\Downloads\\sound-effects-library-impact.mp3";
        final JFXPanel fxPanel = new JFXPanel();
        try {
            // --- 1. SETUP THE LOGGER ---

            // This is the original console output
            PrintStream originalOut = System.out;

            // This is the file we want to write to
            FileOutputStream fileOutput = new FileOutputStream("C:\\Users\\Printec\\Desktop\\battle_log.txt");
            PrintStream fileStream = new PrintStream(fileOutput);

            // --- 2. CREATE THE TEE STREAM ---
            // This combines the console and the file
            TeePrintStream teeStream = new TeePrintStream(originalOut, fileStream);

            // --- 3. HIJACK SYSTEM.OUT ---
            // Tell Java to use our special stream for all System.out calls
            System.setOut(teeStream);

        } catch (FileNotFoundException e) {
            // Handle error if the file can't be created
            System.out.println("Error setting up log file: " + e.getMessage());
        }

        System.out.println("FIRST TEST");

            AudioManager ost = new AudioManager();
            AudioManager startSound = new AudioManager();
            ost.playBackgroundMusic(startSoundOst);
        MainActions menu = new MainActions();
        menu.DroidOptionsCreation();








        ArtManager.printArtSlowly(ArtManager.title, 10);
        System.out.println("▄▄▄▄▄▄                                                                                                                                                                                           ██                                  \n" +
                " ██▀▀▀▀█▄                                                                          ██                                      ██                                                          ██         ▀▀                                  \n" +
                " ██    ██   ██▄████   ▄████▄   ▄▄█████▄  ▄▄█████▄             ▄████▄   ██▄████▄  ███████    ▄████▄    ██▄████            ███████    ▄████▄              ▄█████▄   ▄████▄   ██▄████▄  ███████    ████     ██▄████▄  ██    ██   ▄████▄  \n" +
                " ██████▀    ██▀      ██▄▄▄▄██  ██▄▄▄▄ ▀  ██▄▄▄▄ ▀            ██▄▄▄▄██  ██▀   ██    ██      ██▄▄▄▄██   ██▀                  ██      ██▀  ▀██            ██▀    ▀  ██▀  ▀██  ██▀   ██    ██         ██     ██▀   ██  ██    ██  ██▄▄▄▄██ \n" +
                " ██         ██       ██▀▀▀▀▀▀   ▀▀▀▀██▄   ▀▀▀▀██▄            ██▀▀▀▀▀▀  ██    ██    ██      ██▀▀▀▀▀▀   ██                   ██      ██    ██            ██        ██    ██  ██    ██    ██         ██     ██    ██  ██    ██  ██▀▀▀▀▀▀ \n" +
                " ██         ██       ▀██▄▄▄▄█  █▄▄▄▄▄██  █▄▄▄▄▄██            ▀██▄▄▄▄█  ██    ██    ██▄▄▄   ▀██▄▄▄▄█   ██                   ██▄▄▄   ▀██▄▄██▀            ▀██▄▄▄▄█  ▀██▄▄██▀  ██    ██    ██▄▄▄   ▄▄▄██▄▄▄  ██    ██  ██▄▄▄███  ▀██▄▄▄▄█ \n" +
                " ▀▀         ▀▀         ▀▀▀▀▀    ▀▀▀▀▀▀    ▀▀▀▀▀▀               ▀▀▀▀▀   ▀▀    ▀▀     ▀▀▀▀     ▀▀▀▀▀    ▀▀                    ▀▀▀▀     ▀▀▀▀                ▀▀▀▀▀     ▀▀▀▀    ▀▀    ▀▀     ▀▀▀▀   ▀▀▀▀▀▀▀▀  ▀▀    ▀▀   ▀▀▀▀ ▀▀    ▀▀▀▀▀ ");
        scan.nextLine();
        ost.stopBackgroundMusic();


        menu.mainMenu();

    }
}
