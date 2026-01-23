import java.util.ArrayList;
import java.util.List;

/**
 * Tower of Hanoi Lab
 * 
 * @author Christopher Markham
 */
public class TowerOfHanoi {

    // Part 3: Move counter
    private static int moveCount = 0;

    // Towers
    private static List<Integer> towerA = new ArrayList<>();
    private static List<Integer> towerB = new ArrayList<>();
    private static List<Integer> towerC = new ArrayList<>();

    public static void moveDisks(int n, char source, char destination, char auxiliary) {
        if (n == 1) {
            moveSingleDisk(source, destination);
            return;
        }
        moveDisks(n - 1, source, auxiliary, destination);
        moveSingleDisk(source, destination);
        moveDisks(n - 1, auxiliary, destination, source);
    }

    private static void moveSingleDisk(char source, char destination) {
        List<Integer> from = getTower(source);
        List<Integer> to = getTower(destination);

        int disk = from.remove(from.size() - 1);
        to.add(disk);
        moveCount++;
        System.out.println("Move " + moveCount + ": " + source + " -> " + destination);
        displayTowers();
    }

    public static void displayTowers() {
        System.out.println("---Tower State---");
        System.out.println("A: " + towerA);
        System.out.println("B: " + towerB);
        System.out.println("C: " + towerC);
        System.out.println();
    }

    public static void printStatistics(int n) {
        System.out.println("\n=== Statistics ===");
        System.out.println("Number of disks: " + n);
        System.out.println("Total moves: " + moveCount);
        int minMoves = (int) Math.pow(2, n) - 1;
        System.out.println("Minimum possible moves: " + minMoves);
        if (moveCount == minMoves) {
            System.out.println("SUCCESS! Optimal solution.");
        } else {
            System.out.println("WARNING: Not optimal.");
        }
    }

    private static List<Integer> getTower(char peg) {
        switch (peg) {
            case 'A': return towerA;
            case 'B': return towerB;
            default: return towerC;
        }
    }

    private static void initializeTowers(int n) {
        towerA.clear();
        towerB.clear();
        towerC.clear();

        for (int i = n; i >= 1; i--) {
            towerA.add(i);
        }

        displayTowers();
    }

    public static void main(String[] args) {

        int n = 3;
        System.out.println("Tower of Hanoi - " + n + " disks");
        System.out.println("Moving disks from A to C using B\n");

        moveCount = 0;
        initializeTowers(n);
        moveDisks(n, 'A', 'C', 'B');
        printStatistics(n);

        System.out.println("\n\n=== Try with 4 disks ===");
        moveCount = 0;
        initializeTowers(4);
        moveDisks(4, 'A', 'C', 'B');
        printStatistics(4);
    }
}
