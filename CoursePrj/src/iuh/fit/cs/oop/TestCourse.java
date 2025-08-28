/**
 * @description: CoursePrj
 * @author: Bùi Minh Phong
 * @version: 1.0
 * @created: 28/08/2025 4:45:12 PM
 */

package iuh.fit.cs.oop;

import java.util.Scanner;
import java.util.ArrayList;

public class TestCourse{ 
	public static void setMenu(CourseList clist){
		Scanner sc = new Scanner(System.in);
		int choice;
	    do {
	        System.out.println("\n1. Add course");
	        System.out.println("2. Remove course");
	        System.out.println("3. Search course by title");
	        System.out.println("4. Search course by department");
	        System.out.println("5. Sort");
	        System.out.println("6. Find	max credits course");
	        System.out.println("7. Find department with most courses");
	        System.out.println("8. Exit");
	        System.out.print("Enter your choice: ");
	        choice = sc.nextInt();
	        sc.nextLine();
	        switch (choice) {
            case 1:
                try {
                    System.out.println("Enter course information:");

                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Credits: ");
                    int credits = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Department: ");
                    String department = sc.nextLine();

                    Course c = new Course(id, title, credits, department);
                    clist.addCourse(c);
                    clist.showCourses();
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

            case 2:
                System.out.print("Enter course ID to remove: ");
                String idToRemove = sc.nextLine();
                try {
                    clist.removeCourse(idToRemove);
                    clist.showCourses();
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

            case 3:
            	System.out.print("Enter keyword to search by title: ");
                String keyword = sc.nextLine();
                var results = clist.searchByTitle(keyword);
                if (results == null) {
                    System.out.println("No course found.");
                } else {
                    System.out.printf("%-5s %-10s %-20s %-8s %-15s%n", "STT", "ID", "Title", "Credits", "Department");
                    System.out.println("------------------------------------------------------------------");
                    for (int i = 0; i < results.size(); i++) {
                        System.out.printf("%-5d %s%n", i + 1, results.get(i).toString());
                    }
                }
                break;
            case 4:
            	System.out.print("Enter department to search: ");
                String department = sc.nextLine();
                var deptResults = clist.searchByDepartment(department);
                if (deptResults == null) {
                    System.out.println("No course found.");
                } else {
                    System.out.printf("%-5s %-10s %-20s %-8s %-15s%n", "STT", "ID", "Title", "Credits", "Department");
                    System.out.println("------------------------------------------------------------------");
                    for (int i = 0; i < deptResults.size(); i++) {
                        System.out.printf("%-5d %s%n", i + 1, deptResults.get(i).toString());
                    }
                }
                break;
            case 5:
            	ArrayList<Course> sorted = clist.sortByTitle();
            	System.out.printf("%-5s %-10s %-20s %-8s %-15s%n", "STT", "ID", "Title", "Credits", "Department");
            	System.out.println("------------------------------------------------------------------");
            	for (int i = 0; i < sorted.size(); i++) {
            	    System.out.printf("%-5d %s%n", i + 1, sorted.get(i).toString());
            	}
            	 break;
            case 6:
            	var maxCreditCourses = clist.findMaxCreditCourses();
                if (maxCreditCourses == null || maxCreditCourses.isEmpty()) {
                    System.out.println("No courses available.");
                } else {
                    System.out.println("Courses with the highest credits ");
                    System.out.printf("%-5s %-10s %-20s %-8s %-15s%n", "STT", "ID", "Title", "Credits", "Department");
                    System.out.println("------------------------------------------------------------------");
                    for (int i = 0; i < maxCreditCourses.size(); i++) {
                        System.out.printf("%-5d %s%n", i + 1, maxCreditCourses.get(i).toString());
                    }
                }
                break;
            case 7:
            	String deptWithMostCourses = clist.findDepartmentWithMostCourses();
                if (deptWithMostCourses == null) {
                    System.out.println("No courses available.");
                } else {
                    System.out.println(deptWithMostCourses);
                }
                break;
			case 8:
				System.out.println("Exiting");
                break;

            default:
                System.out.println("Invalid choice. Please try again.");
        }

    	} while (choice != 8);
	    sc.close();

	}
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    CourseList clist = new CourseList();
	    setMenu(clist);
	    sc.close();
	}

}
