package myfirstpackage;

public class MySecondClass {
    private int a;
    private int b;

    // конструктор
    public MySecondClass(int a, int b) {
        this.a = a;
        this.b = b;
    }

    // методы для получения а и б
    public int getting_a() { return a; }
    public int getting_b() { return b; }

    // методы для модификации а и б
    public void MethodforFirst(int a) { this.a = a; }
    public void MethodforSecond(int b) { this.b = b; }

    // сложение двух переменных(а и b)
    public int addition() {
        return a + b;
    }
}