package fundamental;

public class Wordrev {
	String rev(String a) {
		String b=" ";
		for(int i=0;i<a.length();i++) {
			char ch=a.charAt(i);
			b=ch+b;
		}
		return b;
	}
	String aiyo(String a) {
		String starr[]=a.split(" ");
		String res=" ";
		for(String s:starr) {
			res=res+rev(s)+" ";
		}
		return res;
		
	}
  boolean divya(String a) {
	  String stArr[]={"qwertyuiop","asdfghjkl","zxcvbnm"};
      char ch=a.charAt(0);
      int ind=-1;
      for(int i=0;i<stArr.length;i++) {
    	  if(stArr[i].indexOf(ch)>=0) {
    		  ind=i;
    		  break;
    	  }
      }
		  for(int i=1;i<a.length();i++) {
			  ch=a.charAt(i);
			  if(stArr[ind].indexOf(ch)<0) {
				 return false; 
			  }
					  
		  }
		  return true;
  }
  public static void main(String[] args) {
	  String a="gunavathi";
	  Wordrev r=new Wordrev();
	  System.out.println(r.divya(a));
  }
}

