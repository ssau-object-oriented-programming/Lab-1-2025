package myfirstpackage;

public class MySecondClass {
	private int first;
	private int second;

	public void setFirst(int first) {this.first = first;}
	public void setSecond(int second) {this.second = second;}
	public int getFirst() {return first;}
	public int getSecond() {return second;}
	
	public int multiply() {return first*second;}

	public MySecondClass(int first, int second) {
		this.first = first;
		this.second = second;
	}
}