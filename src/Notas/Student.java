package Notas;
import java.util.Scanner;

public class Student {

    private int id;
    private int number;
    private boolean status;
    private String name;
    private String lastName;
    public Student(int id, String name, String lastName, int number, boolean status) {
        this.id = id;
        this.name = name;
        this.number = number;
        this.status = status;
        this.lastName = lastName;
    }

    public int leerNumero(Scanner sc) {
        if (sc.hasNextInt()) {
            return sc.nextInt();

        } else {
            System.out.println("Numero invalido");
            sc.nextLine();
            return leerNumero(sc);
        }
    }


    //Getters and setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;

    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public int getNumero() {
        return number;
    }

    public void setNumero(int numero) {
        this.number = numero;
    }

    // methods
    public Student createStudent(Student student, Scanner sc) {

        System.out.println("Enter the student ID");
        while (!sc.hasNextInt()) {
            System.out.println("The ID must be a number. Please try again: ");
            sc.next();
        }

        int id = sc.nextInt();
        student.setId(id);
        sc.nextLine();

        System.out.println("Enter the student name");
        String name = sc.nextLine();
        student.setName(name);

        System.out.println("Enter the student last name");
        String lastName = sc.nextLine();
        student.setLastName(lastName);

        System.out.println("Enter the student number");
        int numero = leerNumero(sc);
        student.setNumero(numero);

        student.setStatus(true);

        return student;
    }


    public void getStudentById(int id) {

        if (this.id == id) {
            System.out.println("student found:");
            System.out.println("id: " + this.id);
            System.out.println("name: " + this.name);
            System.out.println("last Name: " + this.lastName);
            System.out.println("numero: " + this.number);
            System.out.println("status: " + this.status);
        } else {
            System.out.println("No student exists with ID: " + id);
        }

    }
    public void getStudentByname(String name){
        if(this.name.equals(name)){
            System.out.println("student found:");
            System.out.println("id: " + this.id);
            System.out.println("name: " + this.name);
            System.out.println("last Name: " + this.lastName);
            System.out.println("numero: " + this.number);
            System.out.println("status: " + this.status);
        }else{
            System.out.println("A student with that name doesnt exist :(");
        }

    }
    public void isStudentActive(Student student){
        if (this.status){
            System.out.println("student is active");
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", numero=" + number +
                ", status=" + status +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}


