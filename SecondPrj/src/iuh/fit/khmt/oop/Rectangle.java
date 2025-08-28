
/**
 * @description: Lập trình hướng đối tượng 
 * @author: Bùi Minh Phong
 * @version: 1.0
 * @created: 27/08/2025 10:15:22 PM
 */

package iuh.fit.khmt.oop;
public class Rectangle {
	private double Width;
	private double Length;
	public Rectangle(double Width, double Length) { 
		if (Width < 0 || Length < 0) {
			throw new IllegalArgumentException("Length and width must be greater than 0");
		}
		this.Width = Width;
		this.Length = Length;
	}

	public double getWidth() {
	return Width;
	}
	public void setWidth(double newVal) {
	if (newVal < 0) {
		throw new IllegalArgumentException("Width must be greater than 0");
		}
	this.Width = newVal;
	}
	public double getLength() {
	return Length;
	}
	public void setHeight(double newVal) {
	if (newVal < 0) {
		throw new IllegalArgumentException("Length must be greater than 0");
		}
	this.Length = newVal;
	}
	public double getArea() {
	return Width * Length;
	}
	public double getPerimeter() {
	return (Width + Length) * 2;
	}
	@Override
	public String toString() {
	return "Rectangle [Width = " + Width + ", Length = " + Length + ", Area = " + getArea() + ", Perimeter = " + getPerimeter() + "]";
	}

}
