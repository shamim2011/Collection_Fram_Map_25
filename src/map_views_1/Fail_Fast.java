package map_views_1;

import java.util.ArrayList;

public class Fail_Fast {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		int count=60;
		for(Object x:al) {
			System.out.print(x+" ");  // 10
			al.add(count);      // ConcurrentModificationException
			count+=10;
		}

	}

}
