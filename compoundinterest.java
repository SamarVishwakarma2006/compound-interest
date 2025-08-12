import java.util.Scanner;

public class compoundinterest {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        double principleAmount;
        double interestRate;
        double comPerYear;
        double years;
        double compInterest;

        System.out.print("Enter the principle amount: ");
        principleAmount = scanner.nextDouble();

        System.out.print("Enter the interest rate: ");
        interestRate = scanner.nextDouble();
        interestRate = interestRate / 100;

        System.out.print("Enter the number of times compounded per year: ");
        comPerYear = scanner.nextDouble();

        System.out.print("Enter the number of years: ");
        years = scanner.nextDouble();

        compInterest = principleAmount * Math.pow(1 + interestRate / comPerYear , years * comPerYear);

        System.out.printf("The amount after %.2f years is $%.3f", years, compInterest);

        scanner.close();


    }
}
