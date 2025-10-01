class MyFirstClass {
	public static void main(String[] s) {
		MySecondClass o = new MySecondClass(200, 16);
		int i, j;
		for (i = 1; i <= 8; i++) {
			for(j = 1; j <= 8; j++) {
				o.setSize(i);
				o.setAge(j);
				System.out.print(o.calculate());
				System.out.print(" ");
			}
			System.out.println();
		}
	}
}
class MySecondClass {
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