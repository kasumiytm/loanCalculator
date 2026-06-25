  import java.util.Scanner;

public class loanCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get loan details from user
        System.out.print("Enter loan amount: ");
        double loanAmount = input.nextDouble();

        System.out.print("Enter annual interest rate (e.g. 5 for 5%): ");
        double annualInterestRate = input.nextDouble();

        System.out.print("Enter loan period in years: ");
        int years = input.nextInt();

        // Convert annual interest rate to monthly interest rate
        double monthlyInterestRate = annualInterestRate / 1200;

        // Calculate number of months
        int numberOfMonths = years * 12;

        // Calculate monthly payment
        double monthlyPayment =
                loanAmount * monthlyInterestRate /
                (1 - Math.pow(1 + monthlyInterestRate, -numberOfMonths));

        // Calculate total payment
        double totalPayment = monthlyPayment * numberOfMonths;

        // Display results
        System.out.printf("Monthly Payment: %.2f%n", monthlyPayment);
        System.out.printf("Total Payment: %.2f%n", totalPayment);

        input.close();
    }
}

