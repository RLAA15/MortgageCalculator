import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class mortgage_calculator {
    public static void main(String[] args) {
        //Constants
        final byte monthsInYear = 12;
        final byte percentage = 100;
        boolean hasNonDigit = true;
        
        //Principal Amount Input
        double p;
        double period;
        double interestAnn;
        
        while(true){
            System.out.print("Principal (1K-1M): ");
            Scanner principal = new Scanner(System.in);
            p = principal.nextDouble();

            if (p > 1_000_000 || p < 1000)
                System.out.println("\"Enter a valid Principal between 1,000 and 1,000,000!\"");
            else
                break;
        }

        //Period in Years Input
        while(true){
            Scanner periodInYears = new Scanner(System.in);
            System.out.print("Enter the Period(Years): ");
            period = periodInYears.nextDouble();

            if (period < 10)
                System.out.println("\"Enter a valid Period for atleast 10 Years!\"");
            else
                break;
        }

        //Annual Interest Input
        while(true){
            Scanner interestAnnual = new Scanner(System.in);
            System.out.print("Enter the Annual Interest: ");
            interestAnn = interestAnnual.nextDouble();

            if (interestAnn <= 0 || interestAnn > 30)
                System.out.println("\"Enter a valid Rate between 1% and 30%!\"");
            else
                break;
        }
        
        //Variable Conversion
        double r = interestAnn / percentage / monthsInYear;
        double n = period * monthsInYear;
        double compoundInterest = Math.pow(r + 1, n);

        //Mortgage Calculation
        double mortgage = p * (r * compoundInterest)/(compoundInterest - 1);
        NumberFormat toPhFormat = NumberFormat.getCurrencyInstance(new Locale("en","PH"));
        System.out.println("Your Montly Mortgage is: "+toPhFormat.format(mortgage));
    }
}

   

