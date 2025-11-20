package lab.com;

class Course{
	
	private String courseName;
	private int courseId;
	private int duration;
	public Course() {
		this.courseName="Unknown course name";
		this.courseId=0;
		this.duration=0;
	}
	
	public Course(String courseName, int courseId,int duration) {
		setCourseName(courseName);
		setCourseId(courseId);
		setDuration(duration);
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		if(courseName.isEmpty()) {
			System.out.println("Invalid Course Name!");
			System.exit(0);
		}
		else {
			this.courseName=courseName;
		}
	}

	public int getCourseId() {
		
		return courseId;
	}

	public void setCourseId(int courseId) {
		if(courseId<=0) {
			System.out.println("Invalid Course Id!");
			System.exit(0);
		}
		else {
			this.courseId=courseId;
		}
	}
	
    public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		if(duration<=0) {
			System.out.println("Invalid Duration!");
			System.exit(0);
		}
		else {
			this.duration=duration;
		}
	}
	public String displayDetails() {
		return "Course Name: "+courseName+"\tCourse Id: "+courseId+
				"\tDuration: "+duration;
	}
}

public class CourseUser {

	public static void main(String[] args) {
		Course c=new Course();
		Course c2=new Course("Full stack",3,10);
		System.out.println(c.displayDetails());
		System.out.println(c2.displayDetails());
	}

}
