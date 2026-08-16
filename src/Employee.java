public class Employee {
    private final double age;
    private final double monthlyIncome;
    private final double jobLevel;
    private final double yearsAtCompany;
    private final double overtime;
    private final double jobSatisfaction;

    public Employee(double age, double monthlyIncome, double jobLevel,
                    double yearsAtCompany, double overtime, double jobSatisfaction) {
        this.age = age;
        this.monthlyIncome = monthlyIncome;
        this.jobLevel = jobLevel;
        this.yearsAtCompany = yearsAtCompany;
        this.overtime = overtime;
        this.jobSatisfaction = jobSatisfaction;
    }

    public double[] toArray() {
        return new double[]{age, monthlyIncome, jobLevel, yearsAtCompany, overtime, jobSatisfaction};
    }
}
