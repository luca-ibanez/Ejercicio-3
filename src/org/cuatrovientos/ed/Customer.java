package org.cuatrovientos.ed;

public class Customer {

	public String name;
	public String surname;
	protected Integer age;
	private Boolean single;
	private String country;

	public Customer() {
		this.name = "";
		this.surname = "";
		this.age = 0;
		this.single = true;
		this.country = "";
	}
	public String toString() {
		return this.name+" "+this.surname;
	}
	
	private String doSomething() {
		return "Something.";
	}
}
