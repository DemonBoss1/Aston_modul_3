package org.example.adapter;

class PrinterAdapter implements ModernPrinter {
    private LegacyPrinter legacyPrinter;

    public PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print(String content) {
        legacyPrinter.printDocument(content);
    }

    @Override
    public void scan() {
        System.out.println("📷 Сканирование не поддерживается старым принтером");
    }

    @Override
    public void copy(int copies) {
        for (int i = 0; i < copies; i++) {
            System.out.println("📋 Копирование документа (" + (i + 1) + "/" + copies + ")");
        }
    }

    @Override
    public String getStatus() {
        return legacyPrinter.getPrinterStatus();
    }
}
