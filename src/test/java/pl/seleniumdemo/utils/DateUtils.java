package pl.seleniumdemo.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {
    public static String getFutureDate(int daysToAdd) {
        LocalDate date = LocalDate.now().plusDays(daysToAdd);
        return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
}
