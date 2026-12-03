// Власне виключення: від'ємне число для кореня
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}
