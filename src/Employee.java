public class Employee {
    String name;
    int employeeID;
    int salary;

    public Employee(String name, int employeeID, int salary){
        this.name = name;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.println("Name: "+ name);
        System.out.println("employeeID: "+ employeeID);
        System.out.println("Salary: "+ salary);
    }
}
