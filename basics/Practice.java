package basics;

public class Practice {
	public static void main(String[] args) {
		//autoboxing
		int num=121; //primitive
		Integer n=num; //Wrapping up the primitive to non Primitive
		String st=Integer.toString(n);
		
		//unboxing
		Integer ret=Integer.parseInt(st);
		int res=ret.intValue();
		System.out.println(res);
	}

}
       
