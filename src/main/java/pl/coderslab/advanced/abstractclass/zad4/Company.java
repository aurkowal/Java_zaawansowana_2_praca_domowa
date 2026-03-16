package pl.coderslab.advanced.abstractclass.zad4;

public class Company extends User {
    public Company(String name) {
        super(name);
    }

    @Override
    public String toString() {
        return "Company{name='" + name + "'}";
    }

}
