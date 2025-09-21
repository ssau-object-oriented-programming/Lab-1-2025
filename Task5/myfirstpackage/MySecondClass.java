package myfirstpackage;

public class MySecondClass {
	private int Number1; 
	private int Number2;
	public void setNumber1(int Number1){
		this.Number1 = Number1;
	}
	public void setNumber2(int Number2){
		this.Number2 = Number2;
	}
	public MySecondClass(int Number1, int Number2){
		this.Number1 = Number1;
		this.Number2 = Number2;
	}
	public int toMethod() {
		return Number1*Number2;
	}
}