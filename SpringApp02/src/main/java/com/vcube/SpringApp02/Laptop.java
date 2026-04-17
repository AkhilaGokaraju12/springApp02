package com.vcube.SpringApp02;

public class Laptop {
String model;
String brand;
double price;
public Laptop(String model, String brand, double price) {
	super();
	this.model = model;
	this.brand = brand;
	this.price = price;
}
public Laptop(String model, String brand) {
	super();
	this.model = model;
	this.brand = brand;
}
public Laptop() {
	
}
public String getModel() {
	return model;
}
public void setModel(String model) {
	this.model = model;
}
public String getBrand() {
	return brand;
}
public void setBrand(String brand) {
	this.brand = brand;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
}
