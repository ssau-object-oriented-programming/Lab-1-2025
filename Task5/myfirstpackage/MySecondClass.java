package myfirstpackage;

public class MySecondClass {
	private int size,age;
	public int getSize() { return this.size; }
	public int getAge() { return this.age; }
	public void setSize(int size) { this.size = size; }
	public void setAge(int age) { this.age = age; }
	public MySecondClass(int size, int age) {
		this.size = size;
		this.age = age;
	}
	public int calculate() {
		return this.size * this.age;
	}
}