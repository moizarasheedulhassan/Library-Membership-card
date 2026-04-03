public class MemberCard {

    //STATIC VARIABLES
    private static int counter;
    private static final String PREFIX = "LIB-";

    //PRIVATE VARIABLES
    private String cardNo;
    private String studentName;
    private String department;
    private int semester;
    private double feePaid;
    private boolean active;
    private double amount;

    //METHOD TO GENERATE CARD NO
    private static String generateCardNo() {
        counter++;
        return PREFIX + String.format("%04d",counter);
    }

    //DEFAULT CONSTRUCTOR
    MemberCard() {
        this.cardNo = generateCardNo();
        this.studentName = "unknown";
        this.department = "BSSE";
        this.semester = 1;
        this.feePaid = 0.0;
        this.active = true;
    }

    //ONE PARAMETER CONSTRUCTOR
    MemberCard(String studentName) {
        this.cardNo = generateCardNo();
        this.studentName = studentName;
        this.department = "BSSE";
        this.semester = 1;
        this.feePaid = 0.0;
        this.active = true;
    }

    //TWO PARAMETERIZED CONSTRUCTOR
    MemberCard(String studentName,String department) {
        this.cardNo = generateCardNo();
        this.studentName = studentName;
        this.department = department;
        this.semester = 1;
        this.feePaid = 0.0;
        this.active = true;
    }

    //FULL PARAMETERIZED CONSTRUCTOR
    MemberCard(String studentName,String department,int semester,double feePaid,boolean active) {
        this.cardNo = generateCardNo();
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.feePaid = feePaid;
        this.active = active;

    }

    //COPY CONSTRUCTOR
    MemberCard(MemberCard other) {
        this.studentName = other.studentName;
        this.department = other.department;
        this.semester = other.semester;
        this.feePaid = other.feePaid;
        this.active = other.active;

    }

    //METHOD TO COUNT TOTAL CARDS
    public static int getTotalCards(){
        return counter;
    }

    //METHODS
    public void deactivateCard(){
        active=false;
    }

    public void activateCard(){
        active=true;
    }

    //METHOD FOR FEE PAYMENT
    public double payFee(double amount){
        setAmount(amount);
        feePaid+=amount;
        return feePaid;
    }

    //SETTER
    public void setAmount(double amount){
        if(amount>0){
            this.amount=amount;
        }
        else
            System.out.println("Negative amounts not allowed.");
    }

    //GETTER
    public double getAmount(){
        return amount;
    }
    //TOSTRING FUNCTION
    public String toString(){
        return String.format("Card Number :  %8s| Student Name :  %8s| Department :  %10s| Semester : %2d| Fee Paid : %7.2f| Active : %5b" ,
                cardNo , studentName , department  , semester , feePaid ,  active);

    }

}