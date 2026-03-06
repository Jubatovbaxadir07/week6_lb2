public class Developer extends Employee{
    public Developer(String name, int employeeID, int salary){
        super(name, employeeID, salary);
    }
    void writeCode() {
        System.out.println(name + " is writing code");
    }
    void fixBug() {
        System.out.println(name + " fixed a bug");
    }
}
