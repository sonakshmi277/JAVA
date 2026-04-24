//34.	WAP to Replace all 0’s with 1 in a given integer

import java.util.Scanner;

public class ReplaceZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        // Convert to string, replace '0' with '1'
        String updatedStr = String.valueOf(num).replace('0', '1');

        // Convert back to integer
        int updatedNum = Integer.parseInt(updatedStr);

        System.out.println("Updated number: " + updatedNum);

        sc.close();
    }
}
