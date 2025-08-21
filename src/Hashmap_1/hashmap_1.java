package Hashmap_1;

import java.util.*;

public class hashmap_1 {

	public static void main(String[] args) {
		HashMap hm1=new HashMap();
		hm1.put(1, "Java");
		hm1.put(44, "SQL");
		hm1.put(3, "HTML");
		hm1.put(21, "CSS");
		hm1.put(5, "Python");
		System.out.println(hm1);  //{1=Java, 3=HTML, 21=CSS, 5=Python, 44=SQL}
		
		HashMap hm2=new HashMap();
		hm2.put(1, "Mango");
		hm2.put(45, 20);
		hm2.put(3, 10);
		hm2.put(2, 73.4F);
		hm2.put(54, true);
		System.out.println(hm2);  // {1=Mango, 2=73.4, 3=10, 54=true, 45=20}
	
		HashMap hm3=new HashMap();
		hm3.put(1, "Mango");
		hm3.put("Key", 20);
		hm3.put(true,32 );
		hm3.put(2, 73.4F);
		hm3.put(32.3f, true);
		System.out.println(hm3);   // 1=Mango, 2=73.4, 32.3=true, Key=20, true=32}
	}

}
