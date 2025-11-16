package utils;

public class Helpers {
    public static String formatTime(long time) {
        return DateFormat.getDateInstance().format(new Date(time));
    }
}
