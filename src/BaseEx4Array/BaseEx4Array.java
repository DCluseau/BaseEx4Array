package BaseEx4Array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Scanner;

public class BaseEx4Array {
	
	public static double findLowestGrade(double[] nb) {
		double comparison = 21;
		for(int i = 0; i < nb.length; i++) {
			if(nb[i] < comparison) {
				comparison = nb[i];
			}
		}
		return comparison;
	}
	
	public static double findHighestGrade(double[] nb) {
		double comparison = 0;
		for(int i = 0; i < nb.length; i++) {
			if(nb[i] > comparison) {
				comparison = nb[i];
			}
		}
		return comparison;
	}
	
	public static void main(String[] args) {
		// Part one //
		// Init variables
		double[] gradesClass1 = {5.5, 19, 8, 12, 3.1400};
		// Find the lowest grade
		System.out.println("Lowest grade : " + findLowestGrade(gradesClass1));
		// Find the highest grade
		System.out.println("Highest grade : " + findHighestGrade(gradesClass1));
		// -------- //
		
		// Part two //
		// Initialize class variable
		// Can't use array with 3 dimensions and with different types (!)
		
		// Initialize number of students, names and grades
		int studentNumber = 3;
		String studentLastname = "";
		String studentFirstname = "";
		String studentCompleteName = "";
		int nbGrades = 3;
		ArrayList<Double> tabGrades = new ArrayList<>();
		HashMap<String,ArrayList<Double>> classGrades = new HashMap<String, ArrayList<Double>>();
		// Scanner
		Scanner scan = new Scanner(System.in);
		// Student to search
		String searchedStudent;
		// Boolean to see if key exists
		boolean studentExists = false;
		// Ask teacher to enter Name, firstname and grades, display them and do this for each student
		for(int i = 0; i < studentNumber; i++) {
			System.out.println("Please enter student number " + i + " lastname : ");
			studentLastname = scan.nextLine();
			studentFirstname = scan.nextLine();
			for(int j = 0 ; j < nbGrades; j++) {
				tabGrades.add(scan.nextDouble());
			}
			classGrades.put(studentFirstname + " " + studentLastname, tabGrades);
		}
		// Search a student by firstname and displays grades and average grade
		System.out.println("Enter a firstname to search : ");
		searchedStudent = scan.nextLine();
		if(studentExists = classGrades.containsKey(searchedStudent)) {
			tabGrades = classGrades.get(studentFirstname);
		}
		// Order students by first name in descending order
		
		// Order students by first name in ascending order
		// -------- //
		scan.close();
		
	}

}
