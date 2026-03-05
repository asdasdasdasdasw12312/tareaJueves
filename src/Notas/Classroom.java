package Notas;
import java.util.Scanner;

public class Classroom {

    private int id;
    private String room;
    private int floor;
    private int capacity;
    private boolean status;

    public Classroom(int id, String room, int floor, int capacity, boolean status){
        this.id = id;
        this.room = room;
        this.floor = floor;
        this.capacity = capacity;
        this.status = status;
    }

    public Classroom createClassroom(Classroom classroom, Scanner sc){

        System.out.println("Enter classroom id");
        classroom.setId(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter room name");
        classroom.setRoom(sc.nextLine());

        System.out.println("Enter floor");
        classroom.setFloor(sc.nextInt());

        System.out.println("Enter capacity");
        classroom.setCapacity(sc.nextInt());

        classroom.setStatus(true);

        return classroom;
    }

    public void getClassroomById(int id){

        if(this.id == id){
            System.out.println("Classroom found:");
            System.out.println("Room: " + room);
            System.out.println("Floor: " + floor);
            System.out.println("Capacity: " + capacity);
        }else{
            System.out.println("Classroom not found");
        }

    }

    public void classroomStatus(){
        if(status){
            System.out.println("Classroom available");
        }else{
            System.out.println("Classroom not available");
        }
    }

    // getters setters

    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public String getRoom(){ return room; }
    public void setRoom(String room){ this.room = room; }

    public int getFloor(){ return floor; }
    public void setFloor(int floor){ this.floor = floor; }

    public int getCapacity(){ return capacity; }
    public void setCapacity(int capacity){ this.capacity = capacity; }

    public boolean isStatus(){ return status; }
    public void setStatus(boolean status){ this.status = status; }
}