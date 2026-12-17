class Student{
    String name;
    int rollNo;
    static String collegeName="ABC College";

    Student(String name,int rollNo){
        this.name=name;
        this.rollNo=rollNo;
    }
    static void changeCollege(String newCollegeName){
        collegeName=newCollegeName;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Roll No: "+rollNo);
        System.out.println("College Name: "+collegeName);
    }

}
public class StaticKeywordDemo{
    public static void main(String [] args){
        Student s1=new Student("Rahul",101);
        Student s2=new Student("Priya",102);
        s1.display();
        System.out.println();
        s2.display();
        System.out.println();
        System.out.println("After Changing College NAame \n");
        Student.changeCollege("XYZ College");
        s1.display();
        System.out.println();   
        s2.display();
    }
}