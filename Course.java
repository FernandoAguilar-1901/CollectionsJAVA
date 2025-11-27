
public class Course {

	// Propiedades de Course
	String name;
	String id;
	int credits;

	// Constructor de Course
	public Course(String name, String id, int credits) {
		this.name = name;
		this.id = id;
		this.credits = credits;
	}// Course

	@Override
	public String toString() {
		return "Course [name=" + name + ", id=" + id + ", credits=" + credits + "]";
	}// toString
	

}// class Course
