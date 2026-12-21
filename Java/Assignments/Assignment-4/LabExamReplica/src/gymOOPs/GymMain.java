package gymOOPs;

public class GymMain {
    public static void main(String[] args)
    {
        StandardMembership s1 = new StandardMembership(101,"Pranav",5,1000);
        StandardMembership s2 = new StandardMembership(102,"Vivek",7,1200);
        
        PremiumMembership p1 = new PremiumMembership(103,"Arnav",1,1300,1000);
        PremiumMembership p2 = new PremiumMembership(104,"Anish",10,1500,500);
        
        s1.displayCommanDetails();
        s2.displayCommanDetails();
        p1.displayCommanDetails();
        p2.displayCommanDetails();
        
        
        System.out.println("Count of Total Member Number   : " +p1.totalMemberships); 
    }
}

//--------------------------------------------------------------------------------------------------------------------------------------------------------------

/* Question 1: OOPs – Gym Membership Management (20 Marks)
Topic: Abstract Classes, Interfaces, Inheritance, Static Variables

1. Create an Abstract Class: GymMembership (4 Marks)

Instance Variables: memberId (int), memberName (String), durationInMonths (int).

Static Variable: totalMemberships (to track total objects created).

Methods:

Parameterized constructor to initialize the 3 instance variables. Ensure totalMemberships increments here.

Concrete method displayCommonDetails() to print the ID, Name, and Duration.

Abstract method calculateBaseFee() returning a double.

2. Create an Interface: DiscountApplicable (3 Marks)

Declare a method: calculateDiscount(double baseFee) returning a double.

3. Create Derived Class: StandardMembership (4 Marks)

Inherits GymMembership and Implements DiscountApplicable.

Additional Variable: monthlyFee (double).

Constructor: Parameterized constructor using super().

Overridden Methods:

calculateBaseFee(): Returns durationInMonths * monthlyFee.

calculateDiscount(): If durationInMonths >= 6, return a 5% discount on the base fee. Otherwise, return 0.

4. Create Derived Class: PremiumMembership (4 Marks)

Inherits GymMembership and Implements DiscountApplicable.

Additional Variables: monthlyFee (double), personalTrainerFee (double).

Constructor: Parameterized constructor using super().

Overridden Methods:

calculateBaseFee(): Returns durationInMonths * (monthlyFee + personalTrainerFee).

calculateDiscount(): If durationInMonths >= 6, return a 10% discount on the base fee. Otherwise, return 0.

5. Main Class & Execution (5 Marks)

Hardcode 2 StandardMembership and 2 PremiumMembership objects.

For each, print the specific details, Base Fee, Discount Amount, and Final Payable Amount (Base Fee - Discount).

Finally, display the static totalMemberships count. */