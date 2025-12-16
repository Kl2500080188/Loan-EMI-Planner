import java.util.Scanner;

public class loanEMIapp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Loan Amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Annual Interest Rate: ");
        double rate = sc.nextDouble();

        System.out.print("Enter Tenure (Years): ");
        int years = sc.nextInt();

        loan loan = new loan(principal, rate, years);

        double emi = EMICalculator.calculateEMI(loan);
        System.out.println("\n--- Loan Details Before Prepayment ---");
        loanreport.display(emi, loan);

        System.out.print("\nEnter Prepayment Amount: ");
        double prepay = sc.nextDouble();

        Prepayment.applyPrepayment(loan, prepay);

        double newEmi = EMICalculator.calculateEMI(loan);
        System.out.println("\n--- Loan Details After Prepayment ---");
        loanreport.display(newEmi, loan);
    }
}
