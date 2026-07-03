import java.util.ArrayList;
import java.util.Scanner;

//1.Encapsulation:binding students class deta and methods.
class Student{
    private String rollNumber;
    private String name;
    private String course;

    //Constructor: for initializing student data
    public Student(String rollNumber,String name,String course){
        this.rollNumber = rollNumber;
        this.name = name;
        this.course = course;
    }
    //Getter and setter: safe private data
    public String getRollNumber(){return rollNumber;}
    public String getName(){return name;}
    public String getCourse(){return course;}

    //helper method for print student's details
    public void displayStudent(){
        System.out.println("Roll No:"+ rollNumber +" |Name:"+ name +" |Course:" + course);
        
    }
}
//2.Main class: it manage whole system.
public class StudentManagement{
    public static void main(String[] args){
        //Arraylist:for Dynamically store students data.
        ArrayList<Student>studentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("===Welcome to Student Management System ===");

        while(true){
            System.out.println("\n1.Add Student\n2.View All Students\n3.Exit");
            System.out.println("Enter your choice:");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if(choice==1){
                //logic for adding student
                System.out.print("Enter Roll Number:");
                String roll = scanner.nextLine();
                System.out.print("Enter name:");
                String name = scanner.nextLine();
                System.out.print("Enter Course:");
                String course = scanner.nextLine();

                //make object for new student
                studentList.add(new Student(roll,name,course));
                System.out.println("Student added successfully!");

        
            }else if(choice==2){
                //logic for view
                if(studentList.isEmpty()){
                    System.out.println("No studens found.");

                }else{
                    System.out.println("\n--Student List --");
                    for(Student s: studentList){
                        s.displayStudent();

                    }
                }
            }
            else if(choice==3){
                System.out.println("Exiting System. Thank you!");
                break;
            }else {
                System.out.println("invalid choice! please try again.");


        
            }
        }
        scanner.close();



    }
}