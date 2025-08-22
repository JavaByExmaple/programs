// prog 5.9: Date.java 
// A program that defines the Date class 
public class Date {

    private int day;
    private int month;
    private int year;

    public Date() {
        setDate(1, 1, 2000);
    }

    public Date(int day, int month, int year) {
        setDate(day, month, year);
    }

    public void setDate(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    public void setDay(int day) {
        if (day < 1 || day > 31) {
            this.day = 1;
        } else {
            this.day = day;
        }
    }

    public void setMonth(int month) {
        if (month < 1 || month > 12) {
            this.month = 1;
        } else {
            this.month = month;
        }
    }

    public void setYear(int year) {
        if (year < 0) {
            this.year = 2000;
        } else {
            this.year = year;
        }
    }

    public String toString() {
        return "[" + day + "/" + month + "/" + year + "]";
    }
}// End of the Date Class

