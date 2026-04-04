public class MemberCardDemo {
    public static void main(String[] args){
        //INSTANTIATION
        MemberCard m1=new MemberCard();
        MemberCard m2=new MemberCard("Moiza");
        MemberCard m3=new MemberCard("Mehru","D-Pharmacy");
        MemberCard m4=new MemberCard("Fitar","BSSE",4,5000.0,true);
        MemberCard m5=new MemberCard("Maham","BSCE",2,0.0,false);
        MemberCard m6=new MemberCard(m4);

        //METHOD CALL
        m1.payFee(3000.0);
        m3.deactivateCard();
        m6.activateCard();
        
        //PRINTING
        System.out.println(m1);
        System.out.println(m2);
        System.out.println(m3);
        System.out.println(m4);
        System.out.println(m5);
        System.out.println(m6);

        System.out.println("Total Cards : "+MemberCard.getTotalCards());
    }
}
