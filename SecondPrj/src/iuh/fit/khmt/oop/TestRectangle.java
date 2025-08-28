/**
 * @description: Lập trình hướng đối tượng 
 * @author: Bùi Minh Phong
 * @version: 1.0
 * @created: 27/08/2025 10:18:02 PM
 */

package iuh.fit.khmt.oop;
import java.util.Scanner;
public class TestRectangle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Width: ");
		double Width = sc.nextDouble();
		System.out.print("Enter Length: ");
		double Length= sc.nextDouble();
		Rectangle rectangle = new Rectangle(Width, Length);
		System.out.println("Area - Perimeter");
		System.out.println(rectangle.getArea() + " - " + rectangle.getPerimeter());
		System.out.println(rectangle);
		sc.close(); 
	}
}