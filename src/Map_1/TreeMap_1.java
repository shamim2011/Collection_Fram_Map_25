package Map_1;
import java.util.*;
public class TreeMap_1 {

	public static void main(String[] args) {
		TreeMap tm1=new TreeMap();
		tm1.put(1, "Java");
		tm1.put(4, "SQL");
		tm1.put(3, "HTML");
		tm1.put(2, "CSS");
		tm1.put(5, "Python");
		System.out.println(tm1);  //{1=Java, 2=CSS, 3=HTML, 4=SQL, 5=Python}
		
		TreeMap tm2=new TreeMap();
		tm2.put(1, "Mango");
		tm2.put(4, 20);
		tm2.put(3, 10);
		tm2.put(2, 73.4F);
		tm2.put(5, true);
		System.out.println(tm2);  // {1=Mango, 2=73.4, 3=10, 4=20, 5=true}
	
		TreeMap tm3=new TreeMap();
		tm3.put(1, "Mango");
		tm3.put("Key", 20);
		tm3.put(true,32 );
		tm3.put(2, 73.4F);
		tm3.put(32.3f, true);
		System.out.println(tm3);   // ClassCastException
	}

}
