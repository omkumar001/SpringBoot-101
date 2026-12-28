// Bad Design
/*
class DiscountService {
    public double calculateDiscount( String discountType, double price) {
        if (discountType.equals("FLAT")) {
            return price - 100;
        }
        else if (discountType.equals("PERCENTAGE")) {
            return price - (price * 0.10);
        }
        else if (discountType.equals("FESTIVAL")) {
            return price - (price * 0.25);
        }
        return price;
    }
}
*/

// Good Design
interface DiscountStrategy {
    double calculateDiscountedPrice(double price);
}

class FlatDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscountedPrice(double price) {
        return price - 100;
    }
}

class PercentageDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscountedPrice(double price) {
        return price - (price * 0.10);
    }
}

class FestivalDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscountedPrice(double price) {
        return price - (price * 0.25);
    }
}

class DiscountService {
    private final DiscountStrategy discountStrategy;

    DiscountService(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateFinalPrice(double price) {
        return discountStrategy.calculateDiscountedPrice(price);
    }
}

public class DiscountCalculation {
    public static void main(String[] args) {
        DiscountService discountService = new DiscountService(new FestivalDiscount());
        double finalPrice = discountService.calculateFinalPrice(1000);
        System.out.println("Final price: " + finalPrice);
        // This design uses the Strategy Design Pattern.
        // Strategy is one of the most common ways to implement OCP.
    }
}
