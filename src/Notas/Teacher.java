package Notas;
import java.util.Scanner;

public class Teacher {

    private int id;
    private String name;
    private String lastName;
    private String email;
    private String specialty;
    private boolean status;

    public Teacher(int id, String name, String lastName, String email, String specialty, boolean status){
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.specialty = specialty;
        this.status = status;
    }

    public Teacher createProfessor(Teacher Teacher, Scanner sc){

        System.out.println("Enter professor id");
        Teacher.setId(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter name");
        Teacher.setName(sc.nextLine());

        System.out.println("Enter last name");
        Teacher.setLastName(sc.nextLine());

        System.out.println("Enter email");
        Teacher.setEmail(sc.nextLine());

        System.out.println("Enter specialty");
        Teacher.setSpecialty(sc.nextLine());

        Teacher.setStatus(true);

        return Teacher;
    }

    public void getTeacherById(int id){

        if(this.id == id){
            System.out.println("Teacher found:");
            System.out.println("Name: " + name + " " + lastName);
            System.out.println("Email: " + email);
            System.out.println("Specialty: " + specialty);
        }else{
            System.out.println("Teacher not found");
        }

    }

    public void teacherStatus(){
        if(status){
            System.out.println("Teacher active");
        }
    }

    // getters setters

    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }

    public String getLastName(){ return lastName; }
    public void setLastName(String lastName){ this.lastName = lastName; }

    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email = email; }

    public String getSpecialty(){ return specialty; }
    public void setSpecialty(String specialty){ this.specialty = specialty; }

    public boolean isStatus(){ return status; }
    public void setStatus(boolean status){ this.status = status; }
}