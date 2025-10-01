import myfirstpackage.*;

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