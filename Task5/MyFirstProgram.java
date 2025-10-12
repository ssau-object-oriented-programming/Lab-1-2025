import myfirstpackage.*;

class MyFirstClass {
    public static void main(String[] s) {
        MySecondClass o = new MySecondClass(2, 5);
        int i, j;
        for (i = 1; i <= 8; i++) {
            for (j = 1; j <= 8; j++) {
                o.setEl_1(i);
                o.setEl_2(j);
                System.out.print(o.multiplication());
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
