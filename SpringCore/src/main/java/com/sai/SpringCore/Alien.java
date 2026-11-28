package com.sai.SpringCore;

public class Alien {
	int age;
	private Laptop laptop;
//	public void setLaptop(Laptop laptop) {
Alien(Laptop lap,int age) {
		this.laptop=lap;
		this.age=age;
	}
public void run() {
	System.out.println(age);
	laptop.execute();
}
}
