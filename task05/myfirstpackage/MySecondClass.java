package myfirstpackage; // Объявление пакета

public class MySecondClass {
// Два приватных поля
private int a;
private int b;

// Конструктор, создающий объект и инициализирующий значения полей
public MySecondClass(int a, int b) {
	this.a = a;
	this.b = b;
}

// Методы для получения значений
public int getA() {
	return a;
}
public int getB() {
	return b;
}

// Методы для изменения значений
public void setA(int a) {
	this.a = a;
}
public void setB(int b) {
	this.b = b;
}

// Метод, выполняющий действие над числами
public int sum() {
	return a + b;
}
}