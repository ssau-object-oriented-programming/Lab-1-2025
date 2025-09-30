package myfirstpackage;

	public class MySecondClass {
	private int x;
	private int y;

	public MySecondClass(int x, int y) {
		this.x = x;
		this.y = y;
	}
	public void setX(int val) {
		this.x = val;
	}
	public int getX() {
		return x;
	}
	public void setY(int val) {
		this.y = val;
	}
	public int getY() {
		return y;
	}
	public int increase() {
		return x * y;
	}
}