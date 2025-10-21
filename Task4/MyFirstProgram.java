class MyFirstClass {
    public static void main(String[] s) {
        // Создание и инициализация объекта "o" типа MySecondClass
        MySecondClass o = new MySecondClass(0, 0);
        int i, j;
        for (i = 1; i <= 8; i++) {
            for(j = 1; j <= 8; j++) {
                o.setFirstNumber(i);      // Метод установки значения первого числового поля
                o.setSecondNumber(j);     // Метод установки значения второго числового поля
                System.out.print(o.multiply());  // Метод, реализующий действие над числами
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

class MySecondClass {
    // Два приватных поля типа int
    private int firstNumber;
    private int secondNumber;
    
    // Конструктор, создающий объект и инициализирующий значения полей
    public MySecondClass(int first, int second) {
        firstNumber = first;
        secondNumber = second;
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
        firstNumber = value;
    }
    
    public void setSecondNumber(int value) {
        secondNumber = value;
    }
    
    // Метод с возвращаемым типом int, реализующий действие над числами (умножение)
    public int multiply() {
        return firstNumber * secondNumber;
    }
}