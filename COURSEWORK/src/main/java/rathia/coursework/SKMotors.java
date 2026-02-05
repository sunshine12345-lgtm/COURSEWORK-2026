
package rathia.coursework;
 
import java.util.Scanner;

/**
 *
 * @author nalweyisorathia
 */
public class SKMotors {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter vehicle registration number: ");
        String regNo = input.nextLine();

        System.out.print("Enter vehicle cost: ");
        double vehicleCost = input.nextDouble();

        System.out.print("Enter total deposits made: ");
        double deposits = input.nextDouble();

        System.out.print("Enter expenses incurred: ");
        double expenses = input.nextDouble();

        double highestBid = 0;
        int highestBidder = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter bid from bidder " + i + ": ");
            double bid = input.nextDouble();

            if (bid > highestBid) {
                highestBid = bid;
                highestBidder = i;
            }
        }

        double balance = highestBid - (vehicleCost + expenses - deposits);
        double profitLoss = highestBid - (vehicleCost + expenses);

        System.out.println("\n--- Auction Result ---");
        System.out.println("Vehicle: " + regNo);
        System.out.println("Highest Bidder: Bidder " + highestBidder);
        System.out.println("Winning Price: " + highestBid);
        System.out.println("Balance After Deposits: " + balance);

        if (profitLoss > 0)
            System.out.println("Profit Made: " + profitLoss);
        else
            System.out.println("Loss Made: " + profitLoss);
    }
}
