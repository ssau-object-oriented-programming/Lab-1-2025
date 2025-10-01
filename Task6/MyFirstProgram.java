import myfirstpackage.MySecondClass;

class MyFirstClass{
	public static void main(String[] s){
		MySecondClass msc = new MySecondClass(0,0);
		for(int i = 0; i <= 8; i++){
			for(int j = 0; j <= 8; j++){
				msc.setArguments(i,j);
				System.out.print(msc.calc()+ " ");
			}
			System.out.println("");
		}
	}
}