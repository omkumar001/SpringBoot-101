interface DiscounttStrategy {
    double applyDiscount(double amount);
}

class FlatDiscountt implements DiscounttStrategy {
    private final double discountAmount;
    public FlatDiscountt(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - discountAmount;
    }
}

class PercentageDiscountt implements DiscounttStrategy {
    private final double discountPercentage;
    public PercentageDiscountt(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * discountPercentage / 100);
    }
}

class FestivalDiscountt implements DiscounttStrategy {
    private final double festivalDiscountPercentage;
    public FestivalDiscountt(double festivalDiscountPercentage) {
        this.festivalDiscountPercentage = festivalDiscountPercentage;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * festivalDiscountPercentage / 100);
    }
}

class MemberDiscountt implements DiscounttStrategy {
    private final double memberDiscountPercentage;
    public MemberDiscountt(double memberDiscountPercentage) {
        this.memberDiscountPercentage = memberDiscountPercentage;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * memberDiscountPercentage / 100);
    }
}

class CouponDiscountt implements DiscounttStrategy {
    private final double couponDiscountPercentage;
    public CouponDiscountt(double couponDiscountPercentage) {
        this.couponDiscountPercentage = couponDiscountPercentage;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * couponDiscountPercentage / 100);
    }
}

class EOSSDiscountt implements DiscounttStrategy {
    private final double eossDiscountPercentage;
    public EOSSDiscountt(double eossDiscountPercentage) {
        this.eossDiscountPercentage = eossDiscountPercentage;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * eossDiscountPercentage / 100);
    }
}

class DiscounttService {
    private final DiscounttStrategy discountStrategy;
    public DiscounttService(DiscounttStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateFinalAmount(double amount) {
        return discountStrategy.applyDiscount(amount);
    }
}


public class OcpExerciseB {
    public static void main(String[] args) {
        FlatDiscountt flatDiscount = new FlatDiscountt(50.0);
        PercentageDiscountt percentageDiscount = new PercentageDiscountt(10.0);
        FestivalDiscountt festivalDiscount = new FestivalDiscountt(15.0);
        MemberDiscountt memberDiscount = new MemberDiscountt(20.0);
        CouponDiscountt couponDiscount = new CouponDiscountt(25.0);
        
        DiscounttService discountService = new DiscounttService(flatDiscount);
        double finalAmount = discountService.calculateFinalAmount(500.0);
        System.out.println("Final amount after flat discount: " + finalAmount);

        discountService = new DiscounttService(percentageDiscount);
        finalAmount = discountService.calculateFinalAmount(500.0);
        System.out.println("Final amount after percentage discount: " + finalAmount);

        discountService = new DiscounttService(festivalDiscount);
        finalAmount = discountService.calculateFinalAmount(500.0);
        System.out.println("Final amount after festival discount: " + finalAmount);

        discountService = new DiscounttService(memberDiscount);
        finalAmount = discountService.calculateFinalAmount(500.0);
        System.out.println("Final amount after member discount: " + finalAmount);

        discountService = new DiscounttService(couponDiscount);
        finalAmount = discountService.calculateFinalAmount(500.0);
        System.out.println("Final amount after coupon discount: " + finalAmount);

        EOSSDiscountt eossDiscount = new EOSSDiscountt(30.0);
        discountService = new DiscounttService(eossDiscount);
        finalAmount = discountService.calculateFinalAmount(500.0);
        System.out.println("Final amount after EOSS discount: " + finalAmount);
    }
}


/* 
## Limitations :

- For a real e-commerce application, consider this:
- An incoming order request contains :
                                        class OrderRequest {
                                            String discountType;
                                            double amount;
                                        }

- The application needs to determine which strategy corresponds to the requested discount.
- A clean solution is a DiscountStrategyFactory or a strategy registry.
- Three refinements to keep in mind :
1. Validate discount values : Prevent negative discounts and percentages exceeding 100%.
2. Use BigDecimal : Avoid double for monetary calculations in production.
3. Avoid duplicate implementations : PercentageDiscount, FestivalDiscount and MemberDiscount currently share identical algorithms.
   Separate classes are justified when their business rules or future behaviour differ; otherwise, configurable strategies may be sufficient.
*/
