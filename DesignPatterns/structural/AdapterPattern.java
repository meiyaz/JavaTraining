package structural;

class LegacyPrinter {
    public void printText(String text) {
        System.out.println("Legacy Printer: " + text);
    }
}

interface ModernPrinter {
    void print(String text);
}

class PrinterAdapter implements ModernPrinter {
    private final LegacyPrinter legacyPrinter;

    PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print(String text) {
        legacyPrinter.printText(text);
    }
}

public class AdapterPattern {
    public static void main(String[] args) {
        LegacyPrinter legacyPrinter = new LegacyPrinter();
        ModernPrinter printer = new PrinterAdapter(legacyPrinter);
        printer.print("Adapter pattern in action");
    }
}
