//Ihwaker Felix Ternenge
//CIS-CSC-25-102

public class TimeConverter {
    public static void main(String[] args) {
        int totalSeconds = 10000;

        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        System.out.println(hours + " hours, " + minutes + " minutes, and " + seconds + " seconds");
    }
}