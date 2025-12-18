import java.util.ArrayList;
import Droid.BlankDroid;
import java.util.Scanner;


public class BattleManager {

    protected String panicString = "PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK PANIC ATTACK";
    protected int choiceVar;
    protected int battleType;// 1 - 1vs1, 2 - team vs team
    protected int team1size;
    protected int team2size;
    ArrayList<BlankDroid> team1 = new ArrayList<BlankDroid>();
    ArrayList<BlankDroid> team2 = new ArrayList<BlankDroid>();
    Scanner scan = new Scanner(System.in);



    public BattleManager(int battleType, ArrayList<BlankDroid> team1, ArrayList<BlankDroid> team2, int team1size,int team2size) {
        this.battleType = battleType;
        this.team1 = team1;
        this.team2 = team2;
        this.team1size =team1size;
        this.team2size=team2size;
    }

    public BattleManager(int battleType, ArrayList<BlankDroid> team1, ArrayList<BlankDroid> team2) {
        this.battleType = battleType;
        this.team1 = team1;
        this.team2 = team2;

    }

    public void battleStart() {
        if (battleType == 1) {
            while (team1.getFirst().getHealth() > 0 && team2.getFirst().getHealth() > 0) {

                battleMenu1vs1(team1,team2);
                if((team1.getFirst().getHealth() > 0) && team2.getFirst().getHealth()>0){
                    battleMenu1vs1(team2,team1);
                }else{
                    break;
                }



                //team1.getFirst().attack(team2.getFirst());
            }

        } else if (battleType == 2) {
            while ( isTeamAlive(team1) && isTeamAlive(team2)) {

                battleMenuTeamVsTeam(team1,team2);
                if (isTeamAlive(team1) && isTeamAlive(team2)) {
                    battleMenuTeamVsTeam(team2, team1);
                } else {
                    break;
                }

            }

            }

    }

    int skill;

    public void battleMenuTeamVsTeam(ArrayList<BlankDroid> aggressor, ArrayList<BlankDroid> target){
        System.out.println("choose action");
        for(int counter=0;counter<aggressor.size();counter++){
            System.out.println("What should " + aggressor.get(counter).getName()+" do?");
            System.out.println("Choose: \n 1 Attack \n 2 " + skill + "\n3 surrender \n 4 panic");
            choiceVar = scan.nextInt();
            switch (choiceVar) {
                case 1: {
                    System.out.println("U chose 1 Attack!\n Who will u attack?");
                    for( int targetCounter=0;targetCounter<target.size();targetCounter++){
                        System.out.println("option "+targetCounter+target.get(targetCounter)+"press"+targetCounter);
                    }
                    choiceVar = scan.nextInt();
                    aggressor.get(counter).attack(target.get(choiceVar));
                    break;
                }
                case 2: {
                    System.out.println("Skill");
                    break;
                }

                case 3:{

                    aggressor.get(counter).setHealth(0);
                    System.out.println( aggressor.getFirst().getType()+ aggressor.getFirst().getName()+"Surrended");
                    break;
                }

                case 4: {
                    for(int panicCounter= 10000; panicCounter>1;panicCounter-- ){
                        System.out.println(panicString);
                    }
                    System.exit(0);
                    break;
                }
                default: {
                    for(int panicCounter= 1000; panicCounter>1;panicCounter-- ){
                        System.out.println(panicString);
                    }
                    System.exit(0);
                    break;
                }


            }

        }
    }

    public void battleMenu1vs1(ArrayList<BlankDroid> aggressor, ArrayList<BlankDroid> target) {
        System.out.println("Chose your action: \n 1 Attack \n 2 " + skill + "\n3 surrender \n 4 panic");
        choiceVar = scan.nextInt();
        switch (choiceVar) {
            case 1: {
                System.out.println("U chose 1 Attack!");
                aggressor.getFirst().attack(target.getFirst());
                break;
            }
            case 2: {
            System.out.println("Skill");
                break;
            }

            case 3:{
                aggressor.getFirst().setHealth(0);
                System.out.println( aggressor.getFirst().getType()+ aggressor.getFirst().getName()+"Surrended");
                break;
            }

            case 4: {
                for(int panicCounter= 10000; panicCounter>1;panicCounter-- ){
                    System.out.println(panicString);
                }
                System.exit(0);
                break;
            }
            default: {
                for(int panicCounter= 1000; panicCounter>1;panicCounter-- ){
                    System.out.println(panicString);
                }
                System.exit(0);
                break;
            }


        }
    }
    public boolean isTeamAlive(ArrayList<BlankDroid> team) {
        // Loop through every droid
        for (BlankDroid droid : team) {
            // If we find even ONE droid alive, the team is still in the fight
            if (droid.getHealth() > 0) {
                return true;
            }
        }
        // If no one was found alive, the team is defeated
        return false;
    }
}


// System.out.println("something something")