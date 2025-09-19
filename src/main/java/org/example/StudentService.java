package org.example;

import java.util.List;

public class StudentService {
	public void printStudentRankings(List<Student> students) {
		students.sort((s1,s2) -> {
			if(s2.getMarks() != s1.getMarks()) {
				return Integer.compare(s2.getMarks() , s1.getMarks());
			}
			else {
				return Integer.compare(s2.getId(), s1.getId());
			}
		});
		
		for(Student s :students ) {
			System.out.println(s);
		}
		
		
	}
	

}
