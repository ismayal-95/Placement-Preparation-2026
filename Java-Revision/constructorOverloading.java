class Student {
    String name;
    int rollno;
    float marks;
    Student(){
        name="Unknown";
        rollno=0;
        marks=0.0f;

    }
    Student(String name,int rollno,float marks){
        this.name=name;
        this.rollno=rollno;
        this.marks=marks;
    }
    void display(){
        System.out.println("Name: "+name+"\nRoll No: "+rollno+"\nMarks: "+marks);
    }
}
public class constructorOverloading {
   public static void main(String [] args){
    Student s1=new Student();
    Student s2=new Student("Rahul",101,85.5f);  

    s1.display();
    s2.display();
   }
}