
public class BinaryFormatException extends Exception {
    public BinaryFormatException() {
        super("Invalid binary number format");
    }

    public BinaryFormatException(String message) {
        super(message);
    }
}
