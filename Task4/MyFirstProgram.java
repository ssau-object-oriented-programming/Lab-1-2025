class MyFirstClass {
    public static void main(String[] s) {
    
        // Создание и инициализация объекта "o" типа MySecondClass
        MySecondClass o = new MySecondClass(0, 0);
        int i, j;
        for (i = 1; i <= 8; i++) {
            for(j = 1; j <= 8; j++) {
                o.setAdam(i);  // Метод установки значения первого числового поля
                o.setEve(j);   // Метод установки значения второго числового поля
                System.out.print(o.multiply());  // Метод, реализующий действие над числами
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}


class MySecondClass {
    // Два приватных поля типа int с именами известных личностей
    private int adam;
    private int eve;
    
    // Конструктор, инициализирующий значения полей
    public MySecondClass(int adam, int eve) {
        this.adam = adam;
        this.eve = eve;
    }
    
    // Методы для получения значений полей (геттеры)
    public int getAdam() {
        return adam;
    }
    
    public int getEve() {
        return eve;
    }
    
    // Методы для модификации значений полей (сеттеры)
    public void setAdam(int adam) {
        this.adam = adam;
    }
    
    public void setEve(int eve) {
        this.eve = eve;
    }
    
    // Метод, реализующий умножение двух чисел
    public int multiply() {
        return adam * eve;
    }
    
    // Дополнительный метод для демонстрации - сложение
    public int add() {
        return adam + eve;
    }
    
    // Дополнительный метод для демонстрации - вычитание
    public int subtract() {
        return adam - eve;
    }
}