package _6_InheritanceAbstractionAndInterfaces.OnlineShop;

class Electronics extends Product implements Discountable {
    Electronics(String name, double price) {
        super(name, price);
    }

    @Override
    double calculateFinalPrice() {
        // adding 20% VAT (Value-Added Tax)
        return getPrice() + (0.20 * getPrice());
    }

    @Override
    public void applyDiscount(double percentage) {
        setPrice(getPrice() - (getPrice() * (percentage / 100)));
    }
}