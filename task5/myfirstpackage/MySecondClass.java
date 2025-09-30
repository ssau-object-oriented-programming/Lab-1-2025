package myfirstpackage;
public class MySecondClass {
        private int first;
        private int second;

        // конструктор инициализирующий значения
        public MySecondClass(int firstInt, int secondInt){
            this.first = firstInt;
            this.second = secondInt;
        }

        //геттеры (методы получения значений переменных)
        public int getFirst() {
            return first;
        }

        public int getSecond() {
            return second;
        }

        //сеттеры (методы модификаторы значений переменных)
        public void setFirst(int First){
            this.first = First;
        }
        public void setSecond (int Second){
            this.second= Second;
        }

        //метод умножающий числа
        public int multiplying(){
            return this.first * this.second;
        }
}