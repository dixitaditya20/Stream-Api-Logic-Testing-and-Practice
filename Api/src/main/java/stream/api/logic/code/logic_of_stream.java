package stream.api.logic.code;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class logic_of_stream {
	public static void main(String[] args) {

		//Stream using Lambda Expression Addition
		List<Integer> arrStreamListSum = Arrays.asList(1,4,5,6,2,8,1,9,32,25,10,025,25,78);
		Optional<Integer> result = arrStreamListSum
				.stream()
				.reduce((a,b) -> a+b);
		System.out.println("Output is " + result);
		int nonOptionalResult =  arrStreamListSum
				.stream()
				.reduce(0, (a, b) -> a+b);
		System.out.println("Output is " + nonOptionalResult);


		//Find Average of all number
		double s = arrStreamListSum
				.stream()
				.mapToInt(e -> e).average().getAsDouble();
		System.out.println("Average is " + s);


		//Square of Each number
		List<Integer> resultSet = arrStreamListSum
				.stream()
				.map(e -> e*e)
				.filter(e -> e>100)
				.collect(Collectors.toList());													
		System.out.println("Output of Square is " + resultSet);


		
		//Old and Even Number
		List<Integer> resultEvenNumber = arrStreamListSum
				.stream()
				.filter(e -> e%2 == 0)
				.collect(Collectors.toList());
		System.out.println("Even numbers are " + resultEvenNumber);
		List<Integer> resultOldNumber = arrStreamListSum
				.stream()
				.filter(e -> e%2 != 0)
				.collect(Collectors.toList());
		System.out.println("Old numbers are " + resultOldNumber);
		
		
		
		//Number Starting with 2 as their Prefix
		List<Integer> arrStreamPrefix = Arrays.asList(1,4,5,66,225,4,78);
		List<Integer> resultListOutput = arrStreamPrefix
						.stream()
							.map(e -> String.valueOf(e))
								.filter(e -> e.startsWith("2"))
									.map(Integer::valueOf)
										.collect(Collectors.toList());
		System.out.println("Number starting with 2 are " + resultListOutput);
		
		
		
		//Remove Duplicates
		List<Integer> arrStreamDuplicate = Arrays.asList(1,4,5,66,225,4,78);
		Set<Integer> resultDuplicate = arrStreamDuplicate
											.stream()
												.filter(e -> Collections.frequency(arrStreamDuplicate, e) > 1)
													.collect(Collectors.toSet());
		System.out.println("Duplicate Values are " + resultDuplicate);
		
		
		
		//Find Max and Min in the list
		int resultMax = arrStreamListSum
						.stream()
							.max(Comparator.comparing(Integer::valueOf))
								.get();
		int resultMin = arrStreamListSum
						.stream()
							.min(Comparator.comparing(Integer::valueOf))
								.get();
		System.out.println("Max number is " + resultMax + " and Min Number is " + resultMin);
		
		
		
		//Limited number
		List<Integer> arrStreamIgnore = Arrays.asList(1,4,5,66,225,4,78);
		List<Integer> resultL = arrStreamIgnore
									.stream()
										.limit(5)
											.collect(Collectors.toList());
		System.out.println("Result of 1st 5 numbers " + resultL);
		int sumation = arrStreamIgnore
						.stream()
							.limit(5)
								.reduce((a,b) -> a+b)
									.get();
		System.out.println("Sum of 1st 5 numbers " + sumation);
		
		
		
		
		//skip number
		List<Integer> resultSkip1st5  = arrStreamListSum
										.stream()
											.skip(5)
												.collect(Collectors.toList());
		System.out.println("Skipping 1st 5 numbers " + resultSkip1st5);
		int skipsumation =arrStreamListSum
							.stream()
								.skip(5)
									.reduce((a,b) -> a+b)
										.get();
		System.out.println("Summ of Skipped number -> " + skipsumation);	
		
		
		//2nd Lowest Number and 2nd highest number 
		int secondHighestNum = arrStreamListSum
								.stream()
									.sorted(Collections.reverseOrder())
										.distinct()
												.skip(1)
													.findFirst()
														.get();
		System.out.println("2nd Highest Number is " + secondHighestNum);
		
		int secondLowestNum = arrStreamListSum
								.stream()
									.sorted()
										.distinct()
												.skip(1)
													.findFirst()
													.get();
		System.out.println("2nd Lowest Number is " + secondLowestNum);
	}
}
