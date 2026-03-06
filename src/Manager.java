public class Manager extends Employee{
    public Manager(String name, int employeeID, int salary) {
        super(name, employeeID, salary);

    }
    void assignTask(String task) {
        System.out.println(name + " assigned " + task);
    }
    void approveLeave(String employeeName) {
        System.out.println("Leave approved for " + employeeName);
    }

}
