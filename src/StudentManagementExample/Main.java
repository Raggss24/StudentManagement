package StudentManagementExample;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Main {
	public static void main(String[] args) {
		
		ArrayList<Student> list = new ArrayList<Student>();
		
		list.add(new Student(1, "Guru", "ISE", 92));
		list.add(new Student(2, "Kiran", "CSE", 85));
		list.add(new Student(3, "Rahul", "ISE", 90));
		list.add(new Student(4, "Ram", "ISE", 80));
		list.add(new Student(5, "Anil", "ECE", 95));
		list.add(new Student(1, "Guru", "ISE", 92));
		
		//ArrayList
		System.out.println(list);
		
		//HashMap
		HashMap<Integer, Student> map = new HashMap<Integer, Student>();
		for(Student s : list) 
			map.put(s.id, s);
		
		System.out.println("ID 3: " + map.get(3));
		
		//TreeSet
		TreeSet<Student> set = new TreeSet<>(list);
		System.out.println("Sorted : " + set);
		
		//Group by class
		System.out.println(list.stream().collect(Collectors.groupingBy(s -> s.cls)));
		
		//top 5 students
		list.stream()
			.sorted()
			.limit(5)
			.forEach(System.out::println);
		
		//remove duplicates
		System.out.println(new HashSet<>(list));
		
		//Filter, map, reduce
		list.stream().filter(s -> s.grade > 90).map(s -> s.name).forEach(System.out::println);
		double total = list.stream().mapToDouble(s -> s.grade).sum();
		
		System.out.println("Total marks = " + total);
		
		//immutable collection
		List<String> subjects = List.of("JAVA", "SQL", "DSA");
		System.out.println(subjects);
	}

}
