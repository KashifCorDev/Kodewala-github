package streamapi1;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver {

	public static void main(String[] args) {
//Task : find out even number given I of integer then multiply it with 5
		//also you can count the number as well(total) print
		
		List<Integer>  input = Arrays.asList(2,3,4,6,8,4,1,6,4,3);
		//Stream<Integer> stream = input.stream();//stream
		List<Integer> output=input.stream().filter(x->x%2==0).collect(Collectors.toList());
		System.out.println(output);
	}

}
