package pl.coderslab.advanced.abstractclass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main02 {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Adam", "Nowak"));
        people.add(new Person("Patryk", "Kowalski"));
        people.add(new Person("Katarzyna", "Jasna"));
        people.add(new Person("Aleksandra", "Woźniak"));
        people.add(new Person("Elżbieta", "Adamska"));

        Collections.sort(people);

        for (Person p : people) {
            System.out.println(p);
        }

    }


}
