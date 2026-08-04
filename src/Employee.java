public abstract class Employee {
    public int publicEmployeeId;
    protected String name;
    protected int age;
    protected double baseSalary;
    int defaultExperienceYears; //дефолт
    private String accountPassword;

    public Employee(){
        this.name = "Новый сотрудник";
        this.age = 18;
        this.baseSalary = 0.0;
        System.out.println("Создан сотрудник по умолчанию");
    };
    public Employee(String name,int age,double baseSalary){
        this.name = name;
        this.age = age;
        this.baseSalary = baseSalary;
        System.out.println(name + " "+ age + "лет, оклад - " + baseSalary);
    }
    public String getAccountPassword() {
        return accountPassword;
    }

    public void setAccountPassword(String accountPassword) {
        this.accountPassword = accountPassword;
    }

    public abstract double calculateSalary();


}
