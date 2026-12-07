
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// ================= STUDENT CLASS =================
class Student {
    private long id;
    private String name;
    private String program;

    private List<CourseOffering> offerings = new ArrayList<>();

    public Student(long id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void addOffering(CourseOffering offering) {
        offerings.add(offering);
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Program: " + program);
    }

    public void displayOfferings() {
        System.out.println("\nCourse offerings for " + name);

        for (CourseOffering offering : offerings) {
            offering.displayDetails();
        }
    }
}


// ================= INSTRUCTOR CLASS =================
class Instructor {
    private long id;
    private String name;
    private String department;
    private String title;

    private List<CourseOffering> offerings = new ArrayList<>();

    public Instructor(long id, String name,
                      String department, String title) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.title = title;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void addOffering(CourseOffering offering) {
        offerings.add(offering);
    }

    public void displayDetails() {
        System.out.println("Instructor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Title: " + title);
    }

    public void displayOfferings() {
        System.out.println("\nCourses taught by " + name);

        for (CourseOffering offering : offerings) {
            offering.displayDetails();
        }
    }
}


// ================= COURSE CLASS =================
class Course {
    private long id;
    private String syllabus;
    private String title;
    private String credits;
    private String prerequisite;

    private List<CourseOffering> offerings = new ArrayList<>();

    public Course(long id, String syllabus, String title,
                  String credits, String prerequisite) {
        this.id = id;
        this.syllabus = syllabus;
        this.title = title;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void addOffering(CourseOffering offering) {
        offerings.add(offering);
    }

    public void displayDetails() {
        System.out.println("Course ID: " + id);
        System.out.println("Syllabus: " + syllabus);
        System.out.println("Title: " + title);
        System.out.println("Credits: " + credits);
        System.out.println("Prerequisite: " + prerequisite);
    }

    public void displayOfferings() {
        System.out.println("\nOfferings of " + title);

        for (CourseOffering offering : offerings) {
            offering.displayDetails();
        }
    }
}


// ================= COURSE OFFERING CLASS =================
class CourseOffering {

    private Student student;
    private Instructor instructor;
    private Course course;

    private LocalDate time;
    private long sectionNo;
    private long roomId;
    private long year;
    private String semester;

    public CourseOffering(Student student,
                          Instructor instructor,
                          Course course,
                          LocalDate time,
                          long sectionNo,
                          long roomId,
                          long year,
                          String semester) {

        this.student = student;
        this.instructor = instructor;
        this.course = course;
        this.time = time;
        this.sectionNo = sectionNo;
        this.roomId = roomId;
        this.year = year;
        this.semester = semester;

        // Establish associations
        student.addOffering(this);
        instructor.addOffering(this);
        course.addOffering(this);
    }

    public void displayDetails() {
        System.out.println("--------------------------");
        System.out.println("Student: " + student.getName());
        System.out.println("Instructor: " + instructor.getName());
        System.out.println("Course: " + course.getTitle());
        System.out.println("Time: " + time);
        System.out.println("Section No: " + sectionNo);
        System.out.println("Room ID: " + roomId);
        System.out.println("Year: " + year);
        System.out.println("Semester: " + semester);
        System.out.println("--------------------------");
    }
}


// ================= MAIN CLASS =================
public class CourseManagementSystem {

    public static void main(String[] args) {

        // Create Students
        Student student1 = new Student(
            1001, "Arif", "Software Engineering"
        );

        Student student2 = new Student(
            1002, "Rahim", "Computer Science"
        );

        // Create Instructors
        Instructor instructor1 = new Instructor(
            2001, "Mr. Hasan", "CSE", "Lecturer"
        );

        Instructor instructor2 = new Instructor(
            2002, "Mr. Karim", "CSE", "Assistant Professor"
        );

        // Create Courses
        Course course1 = new Course(
            3001, "Java and OOP", "Object Oriented Programming",
            "3", "Basic Programming"
        );

        Course course2 = new Course(
            3002, "Database Design", "Database Management System",
            "3", "None"
        );

        // Create Course Offerings
        CourseOffering offering1 = new CourseOffering(
            student1,
            instructor1,
            course1,
            LocalDate.of(2026, 12, 7),
            1, 501, 2026, "FA"
        );

        CourseOffering offering2 = new CourseOffering(
            student2,
            instructor2,
            course2,
            LocalDate.of(2026, 12, 8),
            2, 502, 2026, "FA"
        );

        CourseOffering offering3 = new CourseOffering(
            student1,
            instructor2,
            course2,
            LocalDate.of(2026, 12, 9),
            3, 503, 2026, "FA"
        );

        // Display Student Details
        System.out.println("===== STUDENT DETAILS =====");
        student1.displayDetails();

        // Display Instructor Details
        System.out.println("\n===== INSTRUCTOR DETAILS =====");
        instructor1.displayDetails();

        // Display Course Details
        System.out.println("\n===== COURSE DETAILS =====");
        course1.displayDetails();

        // Display Course Offering
        System.out.println("\n===== ALL OFFERINGS =====");
        offering1.displayDetails();
        offering2.displayDetails();
        offering3.displayDetails();

        // Display all offerings of a student
        student1.displayOfferings();

        // Display all offerings of an instructor
        instructor2.displayOfferings();

        // Display all offerings of a course
        course2.displayOfferings();
    }
}
