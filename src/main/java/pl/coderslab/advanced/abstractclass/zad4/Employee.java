package pl.coderslab.advanced.abstractclass.zad4;

public class Employee extends User implements Payable {
    public Employee(String name) {
        super(name);
    }

    @Override
    public void pay() {
        System.out.println("paid");
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "'}";
    }
}
