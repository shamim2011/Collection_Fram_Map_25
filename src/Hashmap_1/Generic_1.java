package Hashmap_1;

import java.util.HashMap;

public class Generic_1 {

	public static void main(String[] args) {
		HashMap<Integer,String> hm3=new HashMap<Integer,String>();
		hm3.put(1, "Mango");     
		hm3.put("Key", 20);     // Error
		hm3.put(true,32 );     // Error
		hm3.put(2, 73.4F);     // Error
		hm3.put(32.3f, true);  // Error
		System.out.println(hm3); // Compilation Error

	}

}
