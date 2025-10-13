package myfirstpackage;
public class MySecondClass{
    private int f_element, s_element;

    // конструктор
    public MySecondClass( int el_1, int el_2){
        this.f_element = el_1;
        this.s_element = el_2;
    }

    // геттеры
    public int getEl_1(){
        return f_element;
    }
    public int getEl_2(){
        return s_element;
    }

    //сеттеры
    public void setFirstEl(int el_1){
        this.f_element = el_1;
    }
    public void setSecondEl(int el_2){
        this.s_element = el_2;
    }

    public int addition(){
        return f_element + s_element;
    }
}