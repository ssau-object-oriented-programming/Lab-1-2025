import myfirstpackage.*;
class MyFirstClass {
   public static void main(String[] s) {
             MySecondClass o; // создаём объект класса mysecondclass
             o = new MySecondClass(1,2); // инициализируем через конструктор, допустим, значениями 1 и 2
             int i, j;

            for (i = 1; i <= 8; i++) {
                for(j = 1; j <= 8; j++) {
                    o.setFirst(i);
                    o.setSecond(j);
                    System.out.print(o.multiplying());
                    System.out.print(" ");
                }
                System.out.println();
            }
    }
}
