package model;

public class Student {
private int id,age;
private String name,email;
private long mobile;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public long getMobile() {
	return mobile;
}
public void setMobile(long mobile) {
	this.mobile = mobile;
}
public Student() {
	
}
public Student(int id, int age, String name, String email, long mobile) {
	super();
	this.id = id;
	this.age = age;
	this.name = name;
	this.email = email;
	this.mobile = mobile;
}

}
