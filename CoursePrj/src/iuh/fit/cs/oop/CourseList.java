package iuh.fit.cs.oop;
/**
 * @description: CoursePrj
 * @author: Bùi Minh Phong
 * @version: 1.0
 * @created: 28/08/2025 4:43:25 PM
 */

import java.util.ArrayList;

public class CourseList {
    private ArrayList<Course> courses;

    public CourseList() {
        courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (existCourse(course)) {
            throw new IllegalArgumentException("Course already exists");
        }
        courses.add(course);
    }

    public void removeCourse(String courseId) {
        if (courseId == null || courseId.isEmpty()) {
            throw new IllegalArgumentException("Invalid course ID");
        }
        Course found = null;
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(courseId)) {
                found = c;
                break;
            }
        }

        if (found == null) {
            throw new IllegalArgumentException("Course ID not found");
        }

        courses.remove(found);
    }

    private boolean existCourse(Course course) {
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(course.getId())) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Course> searchByTitle(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            throw new IllegalArgumentException("Invalid keyword");
        }

        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(c);
            }
        }

        return result.isEmpty() ? null : result;
    }
    public ArrayList<Course> searchByDepartment(String department) {
        if (department == null || department.isEmpty()) {
            throw new IllegalArgumentException("Invalid department");
        }

        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getDepartment().equalsIgnoreCase(department)) {
                result.add(c);
            }
        }

        return result.isEmpty() ? null : result;
    }
    public void showCourses() {
        System.out.printf("%-5s %-10s %-20s %-8s %-15s%n", "STT", "ID", "Title", "Credits", "Department");
        System.out.println("------------------------------------------------------------------");
        int index = 1;
        for (Course c : courses) {
            System.out.printf("%-5d %s%n", index++, c.toString());
        }
    }

    public ArrayList<Course> sortByTitle() {
        ArrayList<Course> sortedList = new ArrayList<>(courses);
        for (int i = 0; i < sortedList.size() - 1; i++) {
            for (int j = i + 1; j < sortedList.size(); j++) {
                if (sortedList.get(i).getTitle().compareToIgnoreCase(sortedList.get(j).getTitle()) > 0) {
                    Course temp = sortedList.get(i);
                    sortedList.set(i, sortedList.get(j));
                    sortedList.set(j, temp);
                }
            }
        }
        return sortedList;
    }
    
    public ArrayList<Course> findMaxCreditCourses() {
		if (courses.isEmpty()) {
			return null;
		}
		int maxCredits = courses.get(0).getCredits();
		for (Course c : courses) {
			if (c.getCredits() > maxCredits) {
				maxCredits = c.getCredits();
			}
		}
		ArrayList<Course> result = new ArrayList<>();
		for (Course c : courses) {
			if (c.getCredits() == maxCredits) {
				result.add(c);
			}
		}
		return result;
	}
    

    public String findDepartmentWithMostCourses() {
        if (courses.isEmpty()) return null;

        ArrayList<String> departments = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();

        for (Course c : courses) {
            String dept = c.getDepartment();
            int idx = -1;
            for (int i = 0; i < departments.size(); i++) {
                if (departments.get(i).equalsIgnoreCase(dept)) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) {
                departments.add(dept);
                counts.add(1);
            } else counts.set(idx, counts.get(idx) + 1);
        }

        int max = 0;
        String res = "";
        for (int i = 0; i < counts.size(); i++) {
            if (counts.get(i) > max) {
                max = counts.get(i);
                res = departments.get(i);
            }
        }

        return res + " has the most courses: " + max;
    }

    public ArrayList<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public int getSize() {
        return courses.size();
    }
}
