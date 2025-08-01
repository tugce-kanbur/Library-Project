package util;

import java.util.UUID;

public class IdGenerator {
    public static String generateBookId(){
        return "BOOK-" + UUID.randomUUID();
    }

    public static String generateReaderId(){
        return  "READER-" + UUID.randomUUID();
    }

    public static String generateInvoiceId(){
        return "INVOICE-" + UUID.randomUUID();
    }
}
