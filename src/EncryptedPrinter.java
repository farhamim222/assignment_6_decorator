public class EncryptedPrinter extends PrinterDecorator {
    public EncryptedPrinter(Printer decoratedPrinter) {
        super(decoratedPrinter);
    }

    private String encrypt(String text) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            result.append((char)(c + 3)); // shift by 3
        }
        return result.toString();
    }

    @Override
    public void print(String message) {
        String encrypted = encrypt(message);
        decoratedPrinter.print(encrypted);
    }
}
