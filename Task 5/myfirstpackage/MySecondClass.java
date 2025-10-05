package myfirstpackage;

public class MySecondClass {
	private int a;
	private int b;

	public MySecondClass(int a, int b) {
		this.a = a;
		this.b = b;
	}

	public int summ() {
		return this.a + this.b;
	}

	public void set_a(int a) {
		this.a = a;
	}

	public void set_b(int b) {
		this.b = b;
	}

	public int get_a() {
		return this.a;
	}

	public int get_b() {
		return this.b;
	}
}