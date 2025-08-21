package map_views_1;
import java.util.*i;
public class Concurrent_Modification {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		int count=60;
		for(int i=0;i<al.size();i++) {
			System.out.print(al.get(i)+" ");
			al.add(count);      // Concurrent_Modification
			count+=10;
		}
	}

}
