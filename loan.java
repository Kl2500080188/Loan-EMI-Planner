class loan {
    private double principal;
    private double annualRate;
    private int tenureYears;

    public loan(double principal, double annualRate, int tenureYears) {
        this.principal = principal;
        this.annualRate = annualRate;
        this.tenureYears = tenureYears;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getAnnualRate() {
        return annualRate;
    }

    public int getTenureYears() {
        return tenureYears;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }
}
