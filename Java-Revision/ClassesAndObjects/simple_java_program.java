class student {
    String name;
    int rollno;

    student(String name,int rollno){
        this.name=name;
        this.rollno=rollno;
    }
    void display(){
        System.out.println("Name: "+name+"\nRoll No: "+rollno);
    }
}
public class simple_java_program {
   public static void main(String [] args){
    student s1=new student("Rahul",101);
    student s2=new student("Priya",102);

    s1.display();
    s2.display();
   }
}