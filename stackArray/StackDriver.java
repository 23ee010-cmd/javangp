package stackArray;

public class StackDriver {
	public static void main(String[] args) {
		StackUsingArray st=new StackUsingArray();
		System.out.println(st.capacity);
		st.push("Sugumaran");
		st.push("Somiya");
		st.push("Divya");
		st.push("Hari");
		st.push("Kavi sri");
		st.push("guna");
		st.push("aruna");
		System.out.println((st.peak()==null)?"underflow":peek());
		String res=st.pop();
		System.out.println((res==null)?"underflow":res);
		res=st.pop();
		System.out.println((res==null)?"underflow":res);
	}

	private static char[] peek() {
		// TODO Auto-generated method stub
		return null;
	}

}
