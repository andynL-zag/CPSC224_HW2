package Lam_HW2;
import java.util.Scanner;

class game {
    Scanner input = new Scanner(System.in);
    Scanner input2 = new Scanner(System.in);
    int DICE_IN_PLAY = 5;
    int hand[];
    char playAgain = 'y';
    Dice dice = new Dice();
    Scoring scoring = new Scoring();
    String keep = "nnnnn"; // setup to roll all dice in the first roll
    int turn = 1;

    public void startGame(){
        while (playAgain == 'y'){
        rollingPhase();
        scoringPhase();
        }
    }

    public void rollDice(int DICE_IN_PLAY){
        for (int dieNumber = 0; dieNumber < DICE_IN_PLAY; dieNumber++)
            {
                if (keep.charAt(dieNumber) != 'y')
                    //dice.rollDie(dieNumber);
                    hand[dieNumber] = dice.rollDie(dieNumber);
            }
    }
    //*Rolls all dice. Changes the dice based on whether or not it was kept. */
    //main:
    public void rollingPhase(){
        keep = "nnnnn"; // setup to roll all dice in the first roll
        int turn = 1;
        while (turn < 4 && keep != "yyyyy")
        {
            // roll dice not kept
            for (int dieNumber = 0; dieNumber < DICE_IN_PLAY; dieNumber++)
            {
                if (keep.charAt(dieNumber) != 'y')
                    //dice.rollDie(dieNumber);
                    hand[dieNumber] = dice.rollDie(dieNumber);
            }
            // output roll
            System.out.print("Your roll was: ");
            /* 
            for (int dieNumber = 0; dieNumber < DICE_IN_PLAY; dieNumber++)
            {
                System.out.print(hand[dieNumber] + " ");
            }
            */
            //dice.printDie();
            System.out.println();
            // if not the last roll of the hand prompt the user for dice to keep
            if (turn < 3)
            {
                System.out.print("enter dice to keep (y or n) ");
                keep = input.nextLine();
            }
            turn++;
        }
    }
    
    public void scoringPhase(){
        // start scoring
        // hand needs to be sorted to check for straights
        dice.sortArray(hand, DICE_IN_PLAY);

        System.out.println("Here is your sorted hand: ");

        for (int dieNumber = 0; dieNumber < DICE_IN_PLAY; dieNumber++)
        {
            System.out.print(hand[dieNumber] + " ");
        }
        System.out.println();

        // upper scorecard
        for (int dieValue = 1; dieValue <= 6; dieValue++)
        {
            int currentCount = 0;
            for (int diePosition = 0; diePosition < 5; diePosition++)
            {
                if (hand[diePosition] == dieValue)
                    currentCount++;
            }
            //cout << "Score " << dieValue * currentCount << " on the ";\
            System.out.println("Score " + dieValue*currentCount + " on the ");
            //cout << dieValue << " line" << endl;
            System.out.println(dieValue + " line");
        }

        // lower scorecard
        if (scoring.maxOfAKindFound(hand) >= 3)
        {
            System.out.print("Score " + dice.totalAllDice(hand) + " on the ");
            //cout << "3 of a Kind line" << endl;
            System.out.println ("3 of a Kind line");
        }
        else
            System.out.println("Score 0 on the 3 of a Kind line");

        if (scoring.maxOfAKindFound(hand) >= 4)
        {
            System.out.print("Score " + dice.totalAllDice(hand) + " on the");
            System.out.println("4 of a Kind line");
        }
        else
            //cout << "Score 0 on the 4 of a Kind line" << endl;
            System.out.println("Score 0 on the 4 of a Kind line" );
        if (scoring.fullHouseFound(hand))
            //cout << "Score 25 on the Full House line" << endl;
            System.out.println("Score 25 on the Full House line");
        else
            //cout << "Score 0 on the Full House line" << endl;
            System.out.println("Score 0 on the Full House line");

        if (scoring.maxStraightFound(hand) >= 4)
            //cout << "Score 30 on the Small Straight line" << endl;
            System.out.println("Score 30 on the Small Straight line");
        else
            //cout << "Score 0 on the Small Straight line" << endl;
            System.out.println("Score 0 on the Small Straight line");

        if (scoring.maxStraightFound(hand) >= 5)
            //cout << "Score 40 on the Large Straight line" << endl;
            System.out.println("Score 40 on the Large Straight line");
        else
            //cout << "Score 0 on the Large Straight line" << endl;
            System.out.println("Score 0 on the Large Straight line");

        if (scoring.maxOfAKindFound(hand) >= 5)
            //cout << "Score 50 on the Yahtzee line" << endl;
            System.out.println("Score 50 on the Yahtzee line");
        else
            //cout << "Score 0 on the Yahtzee line" << endl;
            System.out.println("Score 0 on the Yahtzee line");

    /* 
        cout << "Score " << totalAllDice(hand) << " on the ";
        cout << "Chance line" << endl;
        cout << "\nEnter 'y' to play again ";
        cin >> playAgain;
    */
        System.out.print("Score " + dice.totalAllDice(hand) + " on the ");
        System.out.println("Chance line");
        System.out.print("Enter 'y' to play again ");
        String dummy = input2.nextLine();
        playAgain = dummy.charAt(0);
        //keep.charAt(dieNumber)
    }
}

