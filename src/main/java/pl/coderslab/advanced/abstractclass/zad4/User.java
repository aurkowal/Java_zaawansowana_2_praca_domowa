package pl.coderslab.advanced.abstractclass.zad4;

public abstract class User {
    protected String name;

    protected User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
