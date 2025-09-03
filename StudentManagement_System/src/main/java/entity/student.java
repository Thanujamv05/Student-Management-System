package entity;

public class student {
private int id;
private String name;
private int age;
private String gender;

public student(int int1, String string, int int2, String string2) {
	// TODO Auto-generated constructor stub
	id=int1;
	name=string;
	age=int2;
	gender=string2;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}




}