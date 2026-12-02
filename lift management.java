
import java.util.Scanner;

public class LiftManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int currentFloor = 0;
        int totalFloors = 5;

        System.out.println("================================");
        System.out.println("     LIFT MANAGEMENT SYSTEM");
        System.out.println("================================");

        while (true) {

            System.out.println("\nCurrent Floor: " + currentFloor);

            System.out.print("Enter Destination Floor (0-5): ");
            int destination = sc.nextInt();

            if (destination < 0 || destination > totalFloors) {
                System.out.println("Invalid Floor! Please try again.");
                continue;
            }

            if (destination == currentFloor) {
                System.out.println("You are already on this floor.");
            }
            else if (destination > currentFloor) {
                System.out.println("Lift Moving UP...");
            }
            else {
                System.out.println("Lift Moving DOWN...");
            }

            while (currentFloor != destination) {

                if (currentFloor < destination) {
                    currentFloor++;
                } else {
                    currentFloor--;
                }

                System.out.println("Lift reached Floor: " + currentFloor);
            }

            System.out.println("Destination Reached Successfully!");

            System.out.print("\nDo you want to continue? (1-Yes / 0-No): ");
            int choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Thank You!");
                System.out.println("Lift System Closed.");
                break;
            }
        }

        sc.close();
    }
}
