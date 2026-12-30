/*
 * Name: Mascud bare xasan
 * ID: C6240374
 * Assignment: Binary Search - Network Port Number
 */

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] ports = {21, 22, 25, 53, 80, 110, 143, 443, 3306};

        System.out.print("Enter port number: ");
        int target = input.nextInt();

        int low = 0;
        int high = ports.length - 1;
        boolean found = false;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (ports[mid] == target) {
                System.out.println("\nPort found!");
                System.out.println("Port Number: " + target);
                System.out.println("Position: " + (mid + 1));
                found = true;
                break;
            } else if (target > ports[mid]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Port not found");
        }

        input.close();
    }
}
