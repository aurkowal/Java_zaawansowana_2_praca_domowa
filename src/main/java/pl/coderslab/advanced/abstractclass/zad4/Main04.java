package pl.coderslab.advanced.abstractclass.zad4;


import java.util.ArrayList;
import java.util.List;

public class Main04 {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new Employee("Alicja"));
        users.add(new Employee("Karol"));
        users.add(new Employee("Weronika"));
        users.add(new Employee("Ola"));

        users.add(new Company("Visa"));
        users.add(new Company("Mastercard"));

        for (User u : users) {
            if (u instanceof Payable payable) {
                payable.pay();
            } else {
                System.out.println(u + "nie implementuje payable");
            }
        }



    }


}
