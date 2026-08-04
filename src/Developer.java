public class Developer extends Employee{
    private int grade;

    protected String programmingLanguage;

    public Developer(){
            super();
            this.grade=0;
            this.programmingLanguage = "не заполнено";

    };
    public Developer(int grade, String programmingLanguage, String name, int age, double baseSalary){
        super(name, age, baseSalary);
        this.grade = grade;
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculateSalary() {
        double salary = baseSalary;
        switch (grade){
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
        if (programmingLanguage.equalsIgnoreCase("java") ){
            salary+=5000;//надбавка
        }
        return salary;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}
