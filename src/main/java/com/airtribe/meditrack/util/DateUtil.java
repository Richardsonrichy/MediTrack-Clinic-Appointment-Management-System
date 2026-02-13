package com.airtribe.meditrack.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    // Get current date-time
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    // Format LocalDateTime to readable string
    public static String format(LocalDateTime dateTime) {
        return dateTime.format(FORMATTER);
    }

    private DateUtil() {
        // utility class, prevent instantiation
    }
}

