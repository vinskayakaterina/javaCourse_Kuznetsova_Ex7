public class Main {
    public static void main(String[] args) {
        //создаем в конструкторе с параметрами
        Employee dev1 = new Developer(2, "JAVA", "Иван", 30,100000.0);
        System.out.println("разработчик "+ dev1.name+", возраст: "+ dev1.age + ", зарплата: " + dev1.calculateSalary());
        //Создаем пустого затем зполняем данными
        Developer dev2 = new Developer();
        System.out.println("разработчик "+ dev2.name+", возраст: "+ dev2.age + ", зарплата: " + dev2.calculateSalary()+ ", грейд: "+ dev2.getGrade());
        dev2.name = "Максим";
        dev2.age = 20;
        dev2.programmingLanguage = "Java";
        dev2.setGrade(3);
        dev2.baseSalary = 100000.00;
        System.out.println("разработчик "+ dev2.name+", возраст: "+ dev2.age + ", зарплата: " + dev2.calculateSalary()+ ", грейд: "+ dev2.getGrade());
        //снижение грейда
        dev2.setGrade(1);
        System.out.println("разработчик "+ dev2.name+", возраст: "+ dev2.age + ", зарплата: " + dev2.calculateSalary()+ ", грейд: "+ dev2.getGrade());
        //создаем менеджера
        Manager mng1 = new Manager("hr", 20000.00, 3, "Ольга", 30, 80000.0);
        System.out.println("Менеджер " + mng1.name + ", возраст "+ mng1.age + ", зарплата " + mng1.calculateSalary());
        // повышаем оклад и бонус
        mng1.baseSalary = 90000.0;
        mng1.setPersonalSalaryBonus(mng1.getPersonalSalaryBonus()*2);
        System.out.println("Менеджер " + mng1.name + ", возраст "+ mng1.age + ", зарплата " + mng1.calculateSalary());

    }
}