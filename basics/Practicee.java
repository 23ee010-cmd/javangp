package basics;
import java.util.HashMap;

public class Practicee {
	public static void main(String[] args) {
		HashMap<Character,Integer> s=new HashMap<Character,Integer>();
		String st="java is a best programming language";
		for(char ch:st.toCharArray()) {
			s.put(ch,s.getOrDefault(ch,0)+1);
		}
		System.out.println(s);
 
	



	for(char g :s.keySet()) {
		HashMap<Character, Integer> S;
		if(s.get(g) ==1) {
			System.out.println(g + " ");
		}
		
}
	}
}


