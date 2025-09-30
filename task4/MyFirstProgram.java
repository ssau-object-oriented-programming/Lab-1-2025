class MyFirstClass {
   public static void main(String[] s) {
             MySecondClass o; // создаём объект класса mysecondclass
             o = new MySecondClass(1,2); // инициализируем через конструктор, допустим, значениями 1 и 2
             int i, j;

            for (i = 1; i <= 8; i++) {
                for(j = 1; j <= 8; j++) {
                    o.setFirst(i);
                    o.setSecond(j);
                    System.out.print(o.multiplying());
                    System.out.print(" ");
                }
                System.out.println();
            }
    }
}
class MySecondClass {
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