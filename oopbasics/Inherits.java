package oopbasics;
class dad{
	long dadph=987654320;
	void dadphone() {
		System.out.println("It's Dad's phone");
	}
}
class son extends dad{
	long ph=999999988;
	void phone() {
		System.out.println("It's Son's phone");
	}
}
public class Inherits {
public static void main(String[] args) {
	son s=new son();
	s.dadphone();
	s.phone();
	dad sd=new dad();
	sd.dadphone();
}                                           
}