package gymOOPs;

public class PremiumMembership extends GymMembership implements DiscountApplicable {
    double monthlyFee;
    double personalTrainerFee;
    
    public PremiumMembership(int memberId, String memberName, int durationInMonths, double monthlyFee, double personalTrainerFee) {
        super(memberId, memberName, durationInMonths);
        this.monthlyFee = monthlyFee;
        this.personalTrainerFee = personalTrainerFee;
    }
    
    @Override
    public double calculateBaseFee() {
        return durationInMonths * (monthlyFee + personalTrainerFee);
    }
    
    @Override
    public double calculateDiscount()
    {
        if(durationInMonths >= 6)
        {
            double baseFee = calculateBaseFee();
            double discount = baseFee * 0.10;
            return discount;
        } 
        else
        {
            return 0;
        }
    }
    
    public void displayCommanDetails()
    { 	
    	super.displayCommanDetails();
        System.out.println("========================================PREMIUM MEMBER DETAILS========================================");
        System.out.println("Monthly Fee         : " + monthlyFee);
        System.out.println("Base Standard Fee   : " + calculateBaseFee());
        System.out.println("Discount            : " + calculateDiscount());
        System.out.println("-----------------------------------------------");
        System.out.println("Final Bill          : " +(calculateBaseFee()-calculateDiscount())); 
        GymMembership.line();
    }
}