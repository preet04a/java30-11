public class Employee {

    private String employeeId;
    private double salary;

    public String name;
    public String department;

    private double calculateBonus() {
        return salary * 0.10;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void displayTotalCompensation() {
        System.out.println("Total Compensation: " + (salary + calculateBonus()));
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.name = "Preet";
        e.department = "QA Automation";
        e.setSalary(1600000);
        System.out.println("Salary:" + e.getSalary());
        e.displayTotalCompensation();
    }
}
