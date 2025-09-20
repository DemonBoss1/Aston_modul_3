package org.example.adapter;

class LegacyPrinter {
    public void printDocument(String text) {
        System.out.println("🖨️ Печать документа: " + text);
    }

    public void printWithHeader(String header, String content) {
        System.out.println("📄 " + header);
        System.out.println("📝 " + content);
    }

    public String getPrinterStatus() {
        return "Готов к работе";
    }
}
