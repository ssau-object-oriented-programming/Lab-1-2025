class MyFirstClass {
    public static void main(String[] s) {
        MySecondClass o = new MySecondClass(2, 5);
        int i, j;
        for (i = 1; i <= 8; i++) {
            for (j = 1; j <= 8; j++) {
                o.setEl_1(i);
                o.setEl_2(j);
                System.out.print(o.multiplication());
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
class MySecondClass{
    private int element_1, element_2;

    // конструктор
    public MySecondClass( int el_1, int el_2){
        this.element_1 = el_1;
        this.element_2 = el_2;
    }

    // геттеры
    public int getEl_1(){
        return element_1;
    }
    public int getEl_2(){
        return element_2;
    }

    //сеттеры
    public void setEl_1(int el_1){
        this.element_1 = el_1;
    }
    public void setEl_2(int el_2){
        this.element_2 = el_2;
    }

    public int multiplication(){
        return element_1*element_2;
    }
}