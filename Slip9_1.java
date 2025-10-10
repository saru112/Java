package Slip1;

class Clock {
    private int hours;
    private int minutes;
    private int seconds;
    private String period; // AM or PM

    // Constructor
    public Clock(int hours, int minutes, int seconds, String period) {
        if (isValidTime(hours, minutes, seconds, period)) {
            this.hours = hours;
            this.minutes = minutes;
            this.seconds = seconds;
            this.period = period.toUpperCase();
        } else {
            throw new IllegalArgumentException("Invalid time input");
        }
    }

    // Validity checker
    private boolean isValidTime(int h, int m, int s, String p) {
        return (h >= 1 && h <= 12) &&
               (m >= 0 && m < 60) &&
               (s >= 0 && s < 60) &&
               (p.equalsIgnoreCase("AM") || p.equalsIgnoreCase("PM"));
    }

    public void displayTime() {
        System.out.printf("Time: %02d:%02d:%02d %s\n", hours, minutes, seconds, period);
    }
 }

    // Main method for testing
 class Slip9_1{ 
	 public static void main(String[] args) {
        Clock clock = new Clock(10, 30, 33, "PM");
        clock.displayTime();
    }
}
