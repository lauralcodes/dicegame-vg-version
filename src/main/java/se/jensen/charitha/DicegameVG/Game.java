package se.jensen.charitha.DicegameVG;

import java.util.Scanner;

public class Game {

    public void startGame (){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Dice Game!");

        Player player1 = new Player();
        Player player2 = new Player();

        System.out.println("Player 1");

        System.out.println("Enter your first name:");
        while (true) {
            String p1FirstName = scanner.nextLine();
            try {
                player1.setFirstName(p1FirstName);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("First name can not be empty. Please enter the name again");
            }
        }

        System.out.println("Enter your last name:");
        while (true) {
            String p1LastName = scanner.nextLine();
            try {
                player1.setLastName(p1LastName);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Last name can not be empty. Please enter the name again");
            }
        }

        System.out.println("Player 2");
        System.out.println("Enter your first name:");
        while (true) {
            String p2FirstName = scanner.nextLine();
            try {
                player2.setFirstName(p2FirstName);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("First name can not be empty. Please enter the name again");
            }
        }

        System.out.println("Enter your last name:");
        while (true) {
            String p2LastName = scanner.nextLine();
            try {
                player2.setLastName(p2LastName);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Last name can not be empty. Please enter the name again");
            }
        }

        Dice dice = new Dice();

        while (true) {
            System.out.println("Do you want to PLAY or QUIT?");
            String answer = scanner.nextLine();

            if (answer.trim().equalsIgnoreCase ("PLAY")) {

                System.out.println("Player 1 first roll");
                int p1FirstRoll =  dice.rollTheDice();
                System.out.println(p1FirstRoll);
                player1.addToScore(p1FirstRoll);

                System.out.println("Player 1 second roll");
                int p1SecondRoll =  dice.rollTheDice();
                System.out.println(p1SecondRoll);
                player1.addToScore(p1SecondRoll);

                System.out.println("Player 2 first roll");
                int p2FirstRoll = dice.rollTheDice();
                System.out.println(p2FirstRoll);
                player2.addToScore(p2FirstRoll);

                System.out.println("Player 2 second roll");
                int p2SecondRoll = dice.rollTheDice();
                System.out.println(p2SecondRoll);
                player2.addToScore(p2SecondRoll);

                System.out.println(player1.getFullName() +" Final Score: "  +player1.getScore());
                System.out.println(player2.getFullName() + " Final Score: "  + player2.getScore());

                if (player1.getScore() > player2.getScore()) {
                    System.out.println(player1.getFullName() + " won the dice game!");
                } else if (player1.getScore() == player2.getScore()) {
                    System.out.println("The match ended with equal scores");
                } else  {
                    System.out.println(player2.getFullName() + " won the dice game!");
                }


            } else if (answer.trim().equalsIgnoreCase("QUIT")){
                System.out.println(" You Quit The Game!");
                break;
            } else {
                System.out.println("Invalid input!");
            }

        }

    }

}
