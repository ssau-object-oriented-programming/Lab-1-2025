class MyFirstClass {
public static void main(String[] s) {
	// Создание объекта 'o' типа MySecondClass с начальными значениями 0 и 0
        MySecondClass o = new MySecondClass(0, 0);
int i, j;
for (i = 1; i <= 8; i++) {
	for (j = 1; j <= 8; j++) {
	o.setA(i);
	o.setB(j);
	System.out.print(o.sum());
	System.out.print(" ");
}
System.out.println();
}			
}
}

class MySecondClass {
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