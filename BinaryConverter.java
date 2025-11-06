public class BinaryConverter {

    public static int bin2Dec(String binary) throws BinaryFormatException {
        
        for (int i = 0; i < binary.length(); i++) {
            char c = binary.charAt(i);
            if (c != '0' && c != '1') {
                throw new BinaryFormatException("The string \"" + binary + "\" is not a binary number.");
            }
        }

        int decimal = 0;
        int length = binary.length();
        for (int i = 0; i < length; i++) {
            if (binary.charAt(length - 1 - i) == '1') {
                decimal += Math.pow(2, i);
            }
        }

        return decimal;
    }
}
