package js_basics;

public class Methods1 {
       int c=10;
      
      public int  add(int a, int b){
    	       return c=a+b;
       }
      public static void main(String[] args) {
		Methods1 m1 = new Methods1();
		int addition = m1.add(15, 5);
		System.out.println("Add three values: "+addition);
		//System.out.println("Add three numbers: "+m1.add(15, 5));
	}

}
