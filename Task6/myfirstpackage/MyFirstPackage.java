package myfirstpackage;

public class MyFirstPackage {
    // Два приватных поля типа int
    private int firstNumber;
    private int secondNumber;
    
    // Конструктор, создающий объект и инициализирующий значения полей
    public MyFirstPackage(int first, int second) {
        this.firstNumber = first;
        this.secondNumber = second;
    }
    
    // Методы для получения значений полей
    public int getFirstNumber() {
        return firstNumber;
    }
    
    public int getSecondNumber() {
        return secondNumber;
    }
    
    // Методы для модификации значений полей
    public void setFirstNumber(int value) {
        this.firstNumber = value;
    }
    
    public void setSecondNumber(int value) {
        this.secondNumber = value;
    }
    
    // Метод с возвращаемым типом int, реализующий действие над числами (умножение)
    public int multiply() {
        return firstNumber * secondNumber;
    }
}
