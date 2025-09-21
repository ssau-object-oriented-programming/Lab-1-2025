import myfirstpackage.*;
class MyFirstClass {
public static void main(String[] s) {
MySecondClass o = new MySecondClass(0, 1);
int i, j;
for (i = 1; i <= 8; i++) {
for (j = 1; j <= 8; j++) {
o.setA(i);
o.setB(j);
System.out.print(o.division() + " ");
}
System.out.println();
}
}
}