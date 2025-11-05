import myfirstpackage.*;

class MyFirstClass {
    public static void main(String[] args) {
        MySecondClass o = new MySecondClass(30, 15); 
        int i, j;
        for (i = 1; i <= 8; i++) {
            for (j = 1; j <= 8; j++) {
                o.setOne(i); 
                o.setTwo(j); 
                System.out.print(o.multiply()); 
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}



