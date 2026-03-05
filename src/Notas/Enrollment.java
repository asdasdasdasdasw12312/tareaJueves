package Notas;
import java.util.Scanner;

public class Enrollment {

    private int id;
    private String date;
    private String student;
    private String course;
    private String classroom;
    private String status;

    public Enrollment(int id, String date, String student, String course, String classroom, String status){
        this.id = id;
        this.date = date;
        this.student = student;
        this.course = course;
        this.classroom = classroom;
        this.status = status;
    }

    public Enrollment createEnrollment(Enrollment enrollment, Scanner sc){

        System.out.println("Enter enrollment id");
        enrollment.setId(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter date");
        enrollment.setDate(sc.nextLine());

        System.out.println("Enter student name");
        enrollment.setStudent(sc.nextLine());

        System.out.println("Enter course");
        enrollment.setCourse(sc.nextLine());

        System.out.println("Enter classroom");
        enrollment.setClassroom(sc.nextLine());

        enrollment.setStatus("ACTIVE");

        return enrollment;
    }

    public void getEnrollmentById(int id){

        if(this.id == id){
            System.out.println("Enrollment found:");
            System.out.println("Student: " + student);
            System.out.println("Course: " + course);
            System.out.println("Classroom: " + classroom);
        }else{
            System.out.println("Enrollment not found");
        }

    }

    public void enrollmentStatus(){
        System.out.println("Enrollment status: " + status);
    }

    // getters setters

    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public String getDate(){ return date; }
    public void setDate(String date){ this.date = date; }

    public String getStudent(){ return student; }
    public void setStudent(String student){ this.student = student; }

    public String getCourse(){ return course; }
    public void setCourse(String course){ this.course = course; }

    public String getClassroom(){ return classroom; }
    public void setClassroom(String classroom){ this.classroom = classroom; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }
}