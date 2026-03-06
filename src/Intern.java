public class Intern extends Employee{
    public Intern (String name, int employeeID, int salary) {
        super(name, employeeID, salary);
    }
    void attendTraining() {
        System.out.println(name + " is attended the Training");
    }
    void submitReport() {
        System.out.println(name + " submitted the Report");
    }
}
