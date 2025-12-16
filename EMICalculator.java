class EMICalculator {

    public static double calculateEMI(loan loan) {
        double p = loan.getPrincipal();
        double r = loan.getAnnualRate() / 12 / 100;
        int n = loan.getTenureYears() * 12;

        return (p * r * Math.pow(1 + r, n)) /
               (Math.pow(1 + r, n) - 1);
    }
}
