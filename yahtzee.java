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
public class yahtzee {
    public static void main(String[] args) {
        
    }
}

class Game{
    class output{
        
    }
}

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
    int totalAllDice(int[] hand){
        int total = 0;
        for (int diePosition = 0; diePosition < 5; diePosition++)
        {
            total += hand[diePosition];
        }
        return total;
    }
    int rollDie()
    // this function simulates the rolling of a single die
    {   
        Random r = new Random();   
        int roll = r.nextInt(5) + 1;
        return roll;
    }
    void sortArray(int array[], int size)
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