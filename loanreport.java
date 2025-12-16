class loanreport {

    public static void display(double emi, loan loan) {
        int months = loan.getTenureYears() * 12;
        double totalPayment = emi * months;
        double interest = totalPayment - loan.getPrincipal();

        System.out.println("Monthly EMI: ₹" + String.format("%.2f", emi));
        System.out.println("Total Payment: ₹" + String.format("%.2f", totalPayment));
        System.out.println("Total Interest: ₹" + String.format("%.2f", interest));
    }
}
