class vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
}
class car extends vehicle{
    void start(){
        System.out.println("Car is starting with a key");
    }
    void drive(){
        System.out.println("Car is driving");
    }
}
class InheritanceDemo{
    public static void main(String [] args){
        vehicle v=new vehicle();
        car c=new car();
        vehicle v1=new car();
        v.start();
        c.start();
        c.drive();
        v1.start();
        //v1.drive(); Compilation Error
    }
}