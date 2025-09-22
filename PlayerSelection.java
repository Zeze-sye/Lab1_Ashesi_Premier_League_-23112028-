import java.util.Scanner;

public class PlayerSelection {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String name;
        int age;
        double height;
        double weight;
        int jerseyNum;

        System.out.println("PLAYER INFORMATION DETAILS");

        System.out.print("Hey there! What is your name: ");
        name = scanner.nextLine();

        System.out.print("How old are you? ");
        age = scanner.nextInt();

        System.out.print("Enter your height in meters: ");
        height = scanner.nextDouble();

        System.out.print("Enter your weight: ");
        weight = scanner.nextDouble();

        System.out.print("Enter your jersey number: ");
        jerseyNum = scanner.nextInt();

        // Data Conversion

        double pound = 0.45359237;
        int meter = 100;

        double  newWeight = weight * pound;
        double newHeight = height * meter;
        int newWeightInt = (int) (weight * pound);
        int newHeightInt = (int) (height * meter);

        //  Selection Statements
        String category;
        if( age < 20){
            category = "Rising Star";
        }
        else if (age >= 20 && age <30) {
            category = "Prime Player";
        }
        else{
            category = "Veteran";
        }

        // Position
        String position;
        switch (jerseyNum){
            case 2,5 : position = "Defender";break;
            case 6,8: position = "Midfielder";break;
            case 7, 11: position = "Winger";break;
            case 1: position = "Goalkeeper";break;
            case 9: position = "Striker";break;
            case 10: position = "Playmaker";break;
            default: position = "Player position not Known";
        }

        //Eligibility
        String eligibility = (age >=18 && age <= 30) ? "Eligible" :"Not Eligible";

        //Attacker
        String attacker = (jerseyNum == 7 || jerseyNum == 9 || jerseyNum == 11 ) ? "Yes" : "No";

        //Lineup Decision
        String Decision;
        if (age >=20 && age <30){
            if(newWeightInt < 80){
               Decision = "Starting lineup";
            }
            else{
                Decision = "Bench";
            }
        }
        else{
            Decision = "Not a prime player";
        }

        String finalDecision;
        switch (eligibility){
            case "Eligible" : finalDecision = "Play"; break;
            default: finalDecision = "Rest";
        }

        //Player Report
        System.out.println("\n  PLAYER REPORT   ");
        System.out.printf("Player: %s",name);
        System.out.printf("\nAge: %d( %s)",age,category);
        System.out.printf("\nHeight: %dcm", newHeightInt);
        System.out.printf("\nWeight: %dkg",newWeightInt);
        System.out.printf("\nJersey: %d",jerseyNum);
        System.out.printf("\nPosition: %s",position);
        System.out.printf("\nAttacker jersey: %s",attacker);
        System.out.printf("\nEligibility: %s",eligibility);
        System.out.printf("\nDecision: %s",Decision);
        System.out.printf("\nFinal Decision: %s",finalDecision);


        /*
        //Unwanted fall-through demo
        System.out.println("\n   Fall Through Demo  ");
        switch(jerseyNum){
            case 2: System.out.println("Defender");
            case 5: System.out.println("Defender"); // fall-through
            case 6: System.out.println("Midfielder");
            default: System.out.println("Position may fall through!");
            }
            */


        scanner.close();

    }
}
