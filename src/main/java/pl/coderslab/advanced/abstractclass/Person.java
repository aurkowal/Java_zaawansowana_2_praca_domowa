package pl.coderslab.advanced.abstractclass;

public class Person implements Comparable<Person> {
	String firstName;
	String lastName;
	public Person(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	@Override
	public int compareTo(Person other) {
		return this.lastName.substring(0,1).compareTo(other.lastName.substring(0,1));
	}

	@Override
	public String toString() {
		return "lastName = " + lastName + " firstName = " + firstName ;
	}
	


}
