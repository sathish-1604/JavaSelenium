package js_basics;

public class StaticMandV {
  static int a=10;
  int b;
  String name;
  StaticMandV() {
	   int b=100;
	   System.out.println("Without asking anything it wil execute: "+b);
	}
  StaticMandV(String title, int c) {
    b=c;
    name=title;
}
  void display() {
	  System.out.println("Name: "+name+" Number: "+b);
  }
  
  static public void staticMethod() {
	  System.out.println(a);
	  System.out.println("<<<<Welcome to static method>>>>");
  }
  void temp() {
	  System.out.println("<<<<Welcome to temp method>>>>");
	  System.out.println("Static Reference"+a);
  }
}
