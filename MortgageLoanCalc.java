import java.util.Scanner;
import java.util.Locale;
import java.text.NumberFormat;

public class MortgageLoanCalc {

    public static void main(String[] args) {
        final byte MONTHS_IN_YEAR= 12;
        final byte PERCENT= 100;

        int principal=0;
        float monthlyInterest=0;
        int numberOfPayments=0;

        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.print("Principal ($1K - $1M):");
            if (!scanner.hasNextInt()) {
                System.out.println("Enter a valid whole number.");
                scanner.next();
                continue;
            }
            principal = scanner.nextInt();
            if (principal>=1000 && principal<=1_000_000)
                break;
            System.out.println("Enter a value between 1000 and 1_000_000");
        }
        while(true) {
            System.out.print("Annual Interest Rate:");
            if (!scanner.hasNextFloat()) {
                System.out.println("Enter a valid number.");
                scanner.next();
                continue;
            }
            float annualInterest = scanner.nextFloat();
            if (annualInterest >= 1 && annualInterest<=30) {
                monthlyInterest = annualInterest / PERCENT / MONTHS_IN_YEAR;
                break;
            }
            System.out.println("Enter value between 1 and 30");
        }
        while(true) {
            System.out.print("Period (Years): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Enter a whole number of years.");
                scanner.next();
                continue;
            }
            int period = scanner.nextInt();
            if (period >= 1 && period <= 30) {
                numberOfPayments =(int)period * MONTHS_IN_YEAR;
                break;
            }
            System.out.println("Enter a value between 1 and 30:");
        }
        double mortgage;
        mortgage = principal * (monthlyInterest *Math.pow(1 + monthlyInterest, numberOfPayments)) / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1);
        String mortgageFormatted=NumberFormat.getCurrencyInstance(Locale.US).format(mortgage);
        System.out.print("Mortgage: " + mortgageFormatted);
    }
}