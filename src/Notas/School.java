package Notas;
import java.util.Scanner;

public class School {

    private int id;
    private String name;
    private String director;

    public School(int id, String name, String director){
        this.id = id;
        this.name = name;
        this.director = director;
    }

    public School createSchool(School school, Scanner sc){

        System.out.println("Enter school id");
        school.setId(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter school name");
        school.setName(sc.nextLine());

        System.out.println("Enter director name");
        school.setDirector(sc.nextLine());

        return school;
    }

    public void getSchoolById(int id){

        if(this.id == id){
            System.out.println("School found:");
            System.out.println("Name: " + name);
            System.out.println("Director: " + director);
        }else{
            System.out.println("School not found");
        }

    }

    public void showDirector(){
        System.out.println("Director: " + director);
    }

    // getters setters

    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }

    public String getDirector(){ return director; }
    public void setDirector(String director){ this.director = director; }
}