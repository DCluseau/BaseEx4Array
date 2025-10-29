package BaseEx4Array;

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
		
		// Init variables
		double[] grades = {5.5, 19, 8, 12, 3.1400};
		// Find the lowest grade
		System.out.println("Note la plus basse : " + findLowestGrade(grades));
		// Find the highest grade
		System.out.println("Note la plus haute : " + findHighestGrade(grades));
	}

}
