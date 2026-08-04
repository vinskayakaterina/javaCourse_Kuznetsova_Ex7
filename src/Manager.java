public class Manager extends Employee {
    public String department;
    private double personalSalaryBonus;
    protected int managmentLevel;

    public Manager(){
        super();
        this.department = "Не назначен";
        this.personalSalaryBonus = 0.0;
        this.managmentLevel = 0;
        System.out.println("Создан Manager по умолчанию");
    };
    public Manager(String departament, double personalSalaryBonus, int managmentLevel, String name, int age, double baseSalary){
        super(name, age, baseSalary);
        this.department = departament;
        this.personalSalaryBonus = personalSalaryBonus;
        this.managmentLevel = managmentLevel;
    }
    @Override
    public double calculateSalary() {
        double salary = baseSalary;
        switch (managmentLevel){
            case 1:
                break;
            case 2:
                salary = salary*1.2;
                break;
            case 3:
                salary = salary*1.4;
                break;
            default:
                break;
        }
        salary+=personalSalaryBonus;
        return salary;
    }

    public double getPersonalSalaryBonus() {
        return personalSalaryBonus;
    }

    public void setPersonalSalaryBonus(double personalSalaryBonus) {
        this.personalSalaryBonus = personalSalaryBonus;
    }
}
