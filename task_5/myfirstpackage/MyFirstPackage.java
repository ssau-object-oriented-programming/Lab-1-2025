package myfirstpackage;

public class MyFirstPackage{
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

    public MyFirstPackage(int a, int b){
        this.a=a;
        this.b=b;
    }

    public int summ(){
        return a+b;
    }
}