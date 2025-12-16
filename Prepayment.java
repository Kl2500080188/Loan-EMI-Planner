class Prepayment {

    public static void applyPrepayment(loan loan, double amount) {
        if (amount < loan.getPrincipal()) {
            loan.setPrincipal(loan.getPrincipal() - amount);
        } else {
            loan.setPrincipal(0);
        }
    }
}
