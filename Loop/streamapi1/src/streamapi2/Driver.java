package streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver {

	public static void main(String[] args) {
//List<String>input =Arrays.asList("Hydrabad","Mumbai","Banglore","Chennai","Mysore","Goa");
////remove the duplicate
//input.stream().distinct().forEach(w->/*System.out.println(w));
//
//	input.stream().sorted((a,b)->b.length()-a.length()).forEach(w->System.out.println(w));
//	//find the second highest salary
	
	List<Integer>salary=Arrays.asList(25000,30000,35000,40000,
									   28000,32000,38000,42000,
									   55000,60000,70000,28000,60000,32000
									   );
	salary.stream().distinct().sorted((a,b)->b-a).skip(1).limit(1).forEach(w->System.out.println(w));
	}

}
