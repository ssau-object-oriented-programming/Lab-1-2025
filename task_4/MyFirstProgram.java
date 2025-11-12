package task_4;

class MyFirstClass{
    public static void main(String[] s) {
    MySecondClass o = new MySecondClass(0, 0);//<Создание и инициализация объекта “o” типа MySecondClass>;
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
class MySecondClass{
    private int a;
    private int b;

    public int get_a(){ //методы для получения и модицикации значений
        return a;
    }
     public void set_a(int new_a) {
        this.a = new_a;
    }

    public int get_b(){
        return b;
    }
    public void set_b(int new_b) {
        this.b = new_b;
    }

    MySecondClass(int a, int b){
        this.a=a;
        this.b=b;
    }

    public int summ(){
        return a+b;
    }
}