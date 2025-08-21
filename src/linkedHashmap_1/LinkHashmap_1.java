package linkedHashmap_1;

import java.util.*;

public class LinkHashmap_1 {

	public static void main(String[] args) {
		LinkedHashMap lhm1=new LinkedHashMap();
		lhm1.put(1, "Java");
		lhm1.put(44, "SQL");
		lhm1.put(3, "HTML");
		lhm1.put(21, "CSS");
		lhm1.put(5, "Python");
		System.out.println(lhm1);  //{1=Java, 44=SQL, 3=HTML, 21=CSS, 5=Python}
		
		LinkedHashMap lhm2=new LinkedHashMap();
		lhm2.put(1, "Mango");
		lhm2.put(45, 20);
		lhm2.put(3, 10);
		lhm2.put(2, 73.4F);
		lhm2.put(54, true);
		System.out.println(lhm2);  // {1=Mango, 45=20, 3=10, 2=73.4, 54=true}
	
		LinkedHashMap lhm3=new LinkedHashMap();
		lhm3.put(1, "Mango");
		lhm3.put("Key", 20);
		lhm3.put(true,32 );
		lhm3.put(2, 73.4F);
		lhm3.put(32.3f, true);
		System.out.println(lhm3);  //{1=Mango, Key=20, true=32, 2=73.4, 32.3=true}

	}

}
