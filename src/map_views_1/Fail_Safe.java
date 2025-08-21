package map_views_1;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.*;
public class Fail_Safe {
	public static void main(String[] args) {
		CopyOnWriteArrayList cwal=new CopyOnWriteArrayList();
		cwal.add(10);
		cwal.add(20);
		cwal.add(30);
		cwal.add(40);
		cwal.add(50);
		int count=60;
		for(Object x:cwal) {
			System.out.print(x+" ");  // 10 20 30 40 50 
			cwal.add(count);      
			count+=10;
		}
		System.out.println();
		System.out.print(cwal); // [10, 20, 30, 40, 50, 60, 70, 80, 90, 100]

	}
}
