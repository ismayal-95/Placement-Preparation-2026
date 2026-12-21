interface Payment{
    void makePayment(double amount);
}
abstract class UPIPayment implements Payment{
    String upiId;
    UPIPayment(String upiId){
        this.upiId=upiId;
    }
    void displayUPIId(){
        System.out.println("UPI ID: "+upiId);
    }
}
class Googlepay extends UPIPayment{
    Googlepay(String upiId){
        super(upiId);
    }
    public void makePayment(double amount){
        System.out.println("Payment of Rs."+amount+" Successful");
    }
}
class AbstractionDemo{
    public static void main(String args[]){
        Googlepay gpay=new Googlepay("user@okaxis");
        gpay.displayUPIId();
        gpay.makePayment(500);
    }
}