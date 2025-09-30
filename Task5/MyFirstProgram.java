import myfirstpackage.MySecondClass;

class MyFirstClass {
	static void main(String[] s) {
	MySecondClass o = new MySecondClass(0, 0);
    int i, j;
    for (i = 1; i <= 8; i++) {
        for(j = 1; j <= 8; j++) {
            o.setFirstNumber(i);
            o.setSecondNumber(j);
            System.out.print(o.Summma());
            System.out.print(" ");
        }
        System.out.println();
    }
	}
}


	






