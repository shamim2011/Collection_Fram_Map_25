package Map_1;

import java.util.TreeMap;

public class Generic_map {

	public static void main(String[] args) {
		TreeMap<Integer,String> tm3=new TreeMap<Integer,String>();
		tm3.put(1, "Mango");
		tm3.put("Key", 20);  // Error
		tm3.put(true,32 ); // Error
		tm3.put(2, 73.4F);  // Error
		tm3.put(32.3f, true); // Error
		System.out.println(tm3);   // Compilation Error
	}

}
