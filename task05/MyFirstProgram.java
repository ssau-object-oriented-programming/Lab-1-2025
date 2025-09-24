import myfirstpackage.MySecondClass;

class MyFirstClass {
public static void main(String[] s) {
	// Создание объекта 'o' типа MySecondClass с начальными значениями 0 и 0
        MySecondClass o = new MySecondClass(0, 0);
int i, j;
for (i = 1; i <= 8; i++) {
	for (j = 1; j <= 8; j++) {
	o.setA(i);
	o.setB(j);
	System.out.print(o.sum());
	System.out.print(" ");
}
System.out.println();
}			
}
}

