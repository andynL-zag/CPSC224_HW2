package Lam_HW2;
import java.util.Random;
/* 
int rollDie();
int maxOfAKindFound(int[]);
int maxStraightFound(int[]);
bool fullHouseFound(int[]);
int totalAllDice(int[]);
void sortArray(int[], int);
*/

class Scoring{
    int maxOfAKindFound(int[]hand){
        int maxCount = 0;
        int currentCount;
        for (int dieValue = 1; dieValue <= 6; dieValue++)
        {
            currentCount = 0;
            for (int diePosition = 0; diePosition < 5; diePosition++)
            {
                if (hand[diePosition] == dieValue)
                    currentCount++;
            }
            if (currentCount > maxCount)
                maxCount = currentCount;
        }
        return maxCount;
    }
    int maxStraightFound(int[] hand){
        int maxLength = 1;
        int curLength = 1;
        for (int counter = 0; counter < 4; counter++)
        {
            if (hand[counter] + 1 == hand[counter + 1]) // jump of 1
                curLength++;
            else if (hand[counter] + 1 < hand[counter + 1]) // jump of >= 2
                curLength = 1;
            if (curLength > maxLength)
                maxLength = curLength;
        }
        return maxLength;
        }
    boolean fullHouseFound(int[] hand){
        boolean foundFH = false;
        boolean found3K = false;
        boolean found2K = false;
        int currentCount;
        for (int dieValue = 1; dieValue <= 6; dieValue++)
        {
            currentCount = 0;
            for (int diePosition = 0; diePosition < 5; diePosition++)
            {
                if (hand[diePosition] == dieValue)
                    currentCount++;
            }
            if (currentCount == 2)
                found2K = true;
            if (currentCount == 3)
                found3K = true;
        }
        if (found2K && found3K)
            foundFH = true;
        return foundFH;
    }
}

class Dice{
    private int hand[];
    private int DICE_IN_PLAY = 5;
    void Dice(){
        DICE_IN_PLAY = 5;
        int hand[] = new int[DICE_IN_PLAY];
    }
    public int totalAllDice(int[] hand){
        int total = 0;
        for (int diePosition = 0; diePosition < 5; diePosition++)
        {
            total += hand[diePosition];
        }
        return total;
    }
    public int rollDie(int dieNumber)
    // this function simulates the rolling of a single die
    {   
        Random r = new Random();   
        int roll = r.nextInt(5) + 1;
        hand[dieNumber] = roll;
        return roll;
    }
    public void printDie(){
        System.out.print("Your roll was: ");
            for (int dieNumber = 0; dieNumber < DICE_IN_PLAY; dieNumber++)
            {
                System.out.print(hand[dieNumber] + " ");
            }
    }
    public void sortArray(int array[], int size)
// bubble sort from Gaddis chapter 8
    {
        boolean swap;
        int temp;
        do
        {
            swap = false;
            for (int count = 0; count < (size - 1); count++)
            {
                if (array[count] > array[count + 1])
                {
                    temp = array[count];
                    array[count] = array[count + 1];
                    array[count + 1] = temp;
                    swap = true;
                }
            }
        } while (swap);
    }
    }