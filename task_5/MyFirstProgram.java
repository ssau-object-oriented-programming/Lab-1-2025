import myfirstpackage.MyFirstPackage;

class MyFirstProgram{
    public static void main(String[] s) {
    MyFirstPackage o = new MyFirstPackage(0, 0);//<Создание и инициализация объекта “o” типа MySecondClass>;
    int i, j;
    for (i = 1; i <= 8; i++) {
        for(j = 1; j <= 8; j++) {
            o.set_a(i); //<Метод установки значения первого числового поля>
            o.set_b(j);
            System.out.print(o.summ());
            System.out.print(" ");
        }
        System.out.println();
    }
}
}
