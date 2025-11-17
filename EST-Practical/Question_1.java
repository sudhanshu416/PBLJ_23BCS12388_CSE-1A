import java.util.*;
class Student{
    private String name;
    private Integer rollno;
    private Integer mark;

    public void setName(String name) {
        this.name = name;
        System.out.println("Name set to: "+ name);
    }
    public void setRollno(int rollno){
        this.rollno=rollno;
        System.out.println("Roll No set to: "+ rollno);
    }
    public void setMark(int mark){
        this.mark=mark;
        System.out.println("Mark set to: "+ mark);
    }
    public String getName() {
        return name;
    }
    public Integer getRollno() {
        return rollno;
    }
    public Integer getMark() {
        return mark;
    }
}
public class LabEst {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Student student= new Student();
        student.setName(sc.next());
        student.setRollno(sc.nextInt());
        student.setMark(sc.nextInt());
        System.out.println("Name: "+student.getName()+" | Roll No.: "+student.getRollno()+" | Mark: "+student.getMark());
    }
}
