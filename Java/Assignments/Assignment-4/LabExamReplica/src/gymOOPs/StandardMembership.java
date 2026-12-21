package gymOOPs;

public class StandardMembership extends GymMembership implements DiscountApplicable {
    double monthlyFee;

    public StandardMembership(int memberId, String memberName, int durationInMonths, double monthlyFee)
    {
        super(memberId, memberName, durationInMonths);
        this.monthlyFee = monthlyFee;
    }

    @Override
    public double calculateBaseFee()
    {
        return durationInMonths * monthlyFee;
    }

    @Override
    public double calculateDiscount()
    {
        if(durationInMonths >= 6)
        {
            return calculateBaseFee() * 0.05;
        } else {
            return 0;
        }
    }
    
    public void displayCommanDetails()
    { 	
    	super.displayCommanDetails();
        System.out.println("========================================STANDARD MEMBER DETAILS========================================");
        System.out.println("Monthly Fee         : " + monthlyFee);
        System.out.println("Base Standard Fee   : " + calculateBaseFee());
        System.out.println("Discount            : " + calculateDiscount());
        System.out.println("-----------------------------------------------");
        System.out.println("Final Bill          : " +(calculateBaseFee()-calculateDiscount())); 
        GymMembership.line();
    }
    
}