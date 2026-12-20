class Bank{
    static final double INTEREST_RATE=7.5;
    String accountHolder;
    Bank(String accountHolder){
        this.accountHolder=accountHolder;
    }
    static void displayInterestRate(){
        System.out.println("Interest rate : "+ INTEREST_RATE);
    }
    void displayAccountDetails(){
        System.out.println("Account holder : "+ accountHolder );
    }

}
class FinalKeywordDemo {
    public static void main(String[] args){
        Bank b1=new Bank("Rahul");
        b1.displayAccountDetails();
        Bank.displayInterestRate();
        Bank b2=new Bank("Priya");
        b2.displayAccountDetails();
        Bank.displayInterestRate();
    }
}