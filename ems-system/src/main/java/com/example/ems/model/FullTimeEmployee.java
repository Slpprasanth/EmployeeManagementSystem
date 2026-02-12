package com.example.ems.model;

public class FullTimeEmployee extends Employee {

    private boolean usesCab;
    private boolean bonusEligible;

    public FullTimeEmployee(String name, String dept, double salary) {
        super(name, dept, salary, "FULL_TIME");
        this.usesCab = false;
        this.bonusEligible = false;
    }

    public void setUsesCab(boolean usesCab) {
        this.usesCab = usesCab;
    }

    public void setBonusEligible(boolean bonusEligible) {
        this.bonusEligible = bonusEligible;
    }

    @Override
    public double calculateSalary(int daysPresent) {

        double basic = getEmployeeSalary();
        double totalWorkingDays = 30;

        double perDayBasic = basic / totalWorkingDays;

        // Allowances monthly
        double hra = basic * 0.40;
        double rental = basic * 0.20;
        double internet = basic * 0.05;
        double cabAllowance = usesCab ? 0 : 5500;

        double monthlyGross = basic + hra + rental + internet + cabAllowance;

        double perDayGross = monthlyGross / totalWorkingDays;

        // Salary based on attendance
        double earnedSalary = perDayGross * daysPresent;

        // PF should be calculated only on earned basic
        double earnedBasic = perDayBasic * daysPresent;
        double pf = earnedBasic * 0.12;

        // Bonus only if full attendance month (optional logic)
        double bonus = (bonusEligible && daysPresent >= 30) ? 50000 : 0;

        return earnedSalary - pf + bonus;
    }

}





