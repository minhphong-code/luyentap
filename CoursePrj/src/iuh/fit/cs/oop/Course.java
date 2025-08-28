package iuh.fit.cs.oop;
/**
 * @description: CoursePrj 
 * @author: Bùi Minh Phong
 * @version: 1.0
 * @created: 28/08/2025 4:40:25 PM
 */

public class Course{
	private String id;
	private String title;
	private int credits;
	private String department;
	public Course() {
		this("","",0,"");
	}
	public Course(String id, String title, int credits, String department) {
		try {
			setId(id);
			setTitle(title);
			setCredits(credits);
			setDepartment(department);
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException(e.getMessage());
		}
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		if( id == null || !id.matches("[a-zA-Z0-9]{3,}")) {
			throw new IllegalArgumentException("ID value is not empty");
		}
		this.id = id;
	}
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		if (title == null) {
			throw new IllegalArgumentException("Title value is not empty");
		}
		this.title = title;
	}
	
	public int getCredits() {
		return credits;
	}
	public void setCredits(int credits) {
		if (credits < 0) {
			throw new IllegalArgumentException("Credits value is not negitive");
		}
		this.credits = credits;
	}
	
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	@Override
	public String toString() {
	    return String.format("%-10s %-20s %-8d %-15s", id, title, credits, department);
	}

}

