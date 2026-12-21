package gymOOPs;

public abstract class GymMembership {
    int memberId;
    String memberName;
    int durationInMonths;
    
    static int totalMemberships=0;
    
    public GymMembership(int memberId, String memberName, int durationInMonths) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.durationInMonths = durationInMonths;
        totalMemberships = totalMemberships + 1;
    }
    
 //------------------------------------------------------------------------------------------------------------    
    
    public static void line() {
        System.out.println("-------------------------------------------------------------------------");
    }

//------------------------------------------------------------------------------------------------------------ 
    
    public void displayCommanDetails() {
        System.out.println("========================================GYM MEMBER DETAILS========================================");
        System.out.println("Gym Member ID       : " + memberId);
        System.out.println("Gym Member Name     : " + memberName);
        System.out.println("Duration In Months  : " + durationInMonths);
        GymMembership.line();
    }
    
    public abstract double calculateBaseFee();
}

//------------------------------------------------------------------------------------------------------------