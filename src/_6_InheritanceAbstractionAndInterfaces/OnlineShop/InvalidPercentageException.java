package _6_InheritanceAbstractionAndInterfaces.OnlineShop;

class InvalidPercentageException extends RuntimeException {
    InvalidPercentageException() {
        super("Error: InvalidPercentageException: Percentage value must be within bounds [0%; 100%].");
    }
}