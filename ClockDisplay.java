public class ClockDisplay {
    private NumberDisplay hours;
    private NumberDisplay minutes;
    private NumberDisplay seconds;
    private NumberDisplay dates;
    private NumberDisplay months;
    private NumberDisplay years;

    private String displayTime;
    private String displayDate;

    private final int[] daysInMonth =
        {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public ClockDisplay() {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        seconds = new NumberDisplay(60);
        months = new NumberDisplay(12);
        dates = new NumberDisplay(31);
        years = new NumberDisplay(10000);
        setDateTime(0, 0, 0, 1, 1, 2000);
    }

    public void setDateTime(int hour, int minute, int second, int date, int month, int year) {
        hours.setValue(hour);
        minutes.setValue(minute);
        seconds.setValue(second);
        months.setValue(month - 1); 
        dates.setValue(date - 1);   
        years.setValue(year);
        updateDisplay();
    }

    public void timeTick() {
        seconds.increment();
        if (seconds.getValue() == 0) {
            minutes.increment();
            if (minutes.getValue() == 0) {
                hours.increment();
                if (hours.getValue() == 0) {
                    advanceDate();
                }
            }
        }
        updateDisplay();
    }

    private void advanceDate() {
        int month = months.getValue();
        int year = years.getValue();
        int daysThisMonth = getDaysInMonth(month, year);

        dates.increment();
        if (dates.getValue() >= daysThisMonth) {
            dates.setValue(0);
            months.increment();
            if (months.getValue() == 0) {
                years.increment();
            }
        }
    }

    private int getDaysInMonth(int month, int year) {
        if (month == 1) { // Februari
            if (isLeapYear(year)) {
                return 29;
            }
        }
        return daysInMonth[month];
    }

    private boolean isLeapYear(int year) {
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }

    public String getTime() {
        return displayTime;
    }

    public String getDate() {
        return displayDate;
    }

    private void updateDisplay() {
        displayTime =
            hours.getDisplayValue() + ":" +
            minutes.getDisplayValue() + ":" +
            seconds.getDisplayValue();

        displayDate =
            years.getDisplayValue() + "-" +
            String.format("%02d", months.getValue() + 1) + "-" +
            String.format("%02d", dates.getValue() + 1);
    }
}
