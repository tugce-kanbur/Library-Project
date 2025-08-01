package util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateUtil {
    public static LocalDate getToday() {
        return LocalDate.now();
    }
    public static int calculateDaysOverdue(LocalDate dueDate, LocalDate returnDate) {
        long diffInDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return diffInDays > 0 ? (int) diffInDays : 0;
    }
}
