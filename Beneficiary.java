public class Beneficiary extends User {
    private int familySize;
    private double monthlyIncome;

    public Beneficiary(String id, String name, String phone, int familySize, double monthlyIncome) {
        super(id, name, phone);
        if (familySize < 1) {
            throw new IllegalArgumentException("Family size must be at least 1");
        }
        if (monthlyIncome < 0) {
            throw new IllegalArgumentException("Income cannot be negative");
        }
        this.familySize = familySize;
        this.monthlyIncome = monthlyIncome;
    }

    public int getFamilySize() {
        return familySize;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    // Bigger family and lower income means higher priority. Minimum is 1.
    public int getPriority() {
        return Math.max(1, familySize * 10 - (int) (monthlyIncome / 1000));
    }

    @Override
    public String getRole() {
        return "FAMILY";
    }

    @Override
    public String toFileLine() {
        return "FAMILY," + getId() + "," + getName() + "," + getPhone() + ","
                + familySize + "," + monthlyIncome;
    }
}