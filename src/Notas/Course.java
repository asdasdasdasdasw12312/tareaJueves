package Notas;
import java.util.Scanner;

public class Course {

    private int id;
    private String name;
    private String diagram;
    private String professor;
    private String school;

    public Course(int id, String name, String diagram, String professor, String school) {
        this.id = id;
        this.name = name;
        this.diagram = diagram;
        this.professor = professor;
        this.school = school;
    }

    public int readNumber(Scanner sc){
        if(sc.hasNextInt()){
            return sc.nextInt();
        }else{
            System.out.println("Invalid number");
            sc.nextLine();
            return readNumber(sc);
        }
    }

    public Course createCourse(Course course, Scanner sc){

        System.out.println("Enter course id");
        course.setId(readNumber(sc));
        sc.nextLine();

        System.out.println("Enter course name");
        course.setName(sc.nextLine());

        System.out.println("Enter diagram");
        course.setDiagram(sc.nextLine());

        System.out.println("Enter professor");
        course.setProfessor(sc.nextLine());

        System.out.println("Enter school");
        course.setSchool(sc.nextLine());

        return course;
    }

    public void getCourseById(int id){

        if(this.id == id){
            System.out.println("Course found:");
            System.out.println("Id: " + id);
            System.out.println("Name: " + name);
            System.out.println("Professor: " + professor);
            System.out.println("School: " + school);
        }else{
            System.out.println("Course not found");
        }

    }

    public void showCourse(){
        System.out.println("Course: " + name + " - Professor: " + professor);
    }

    // getters and setters

    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }

    public String getDiagram(){ return diagram; }
    public void setDiagram(String diagram){ this.diagram = diagram; }

    public String getProfessor(){ return professor; }
    public void setProfessor(String professor){ this.professor = professor; }

    public String getSchool(){ return school; }
    public void setSchool(String school){ this.school = school; }
}