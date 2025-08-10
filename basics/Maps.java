package basics;
import java.util.HashMap;
public class Maps {
	

	
	public static void main(String[] args) {
		String a="DivyaDharshini";
		HashMap<Character,Integer> map= new HashMap<Character, Integer>();
		for(int i=0;i<a.length();i++)
		{
		    if(map.containsKey(a.charAt(i)))
		    {
		        int n= map.get(a.charAt(i))+1;
		       map.put(a.charAt(i), n);
		    }
		    else {
		        map.put(a.charAt(i), 1);
		    }
		}
		    System.out.println(map);
	
	}
}

