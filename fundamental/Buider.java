package fundamental;

public class Buider {
	public static void main(String[] args) {
		String st="Divya is a good girl";
		StringBuilder sb=new StringBuilder();
		System.out.println(sb.capacity());
		sb.append(st);
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		sb.insert(15,"and great");
		System.out.println(sb);
		sb.delete(10,19);
		System.out.println(sb);
		sb.replace(10, 15, "good");
		System.out.println(sb);
	}

}
