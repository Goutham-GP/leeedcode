import java.util.Scanner;

public class eee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read the number of chips
        System.out.print("Enter the number of chips: ");
        int n = sc.nextInt();

        int[] position = new int[n];

        // Read chip positions
        System.out.println("Enter the positions of the chips:");
        for (int i = 0; i < n; i++) {
            position[i] = sc.nextInt();
        }

        int even = 0;
        int odd = 0;

        // Count chips at even and odd positions
        for (int i = 0; i < n; i++) {
            if (position[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        // Find the minimum cost
        int minCost;
        if (even < odd) {
            minCost = even;
        } else {
            minCost = odd;
        }

        System.out.println("Minimum Cost = " + minCost);

        sc.close();
    }
}