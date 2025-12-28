public class Leave implements Comparable<Leave> {
    private int leaveDays;
    private Day startDay;
    private Day endDay;

    public Leave(String start, String end) {
        startDay = new Day(start);
        endDay = new Day(end);
        leaveDays = countDay()+1;
    }

    public Day getStartDay() {
        return startDay;
    }

    public Day getEndDay() {
        return endDay;
    }

    public int getLeaveDays() {
        return leaveDays;
    }

    public int countDay() {
        Day d = startDay.clone();
        int count = 0;

        while (!d.toString().equals(endDay.toString())) {
            d.add(1);
            count++;
        }
        return count;
    }

    public String getRec() {
        return getStartDay() + " to " + getEndDay();
    }

    @Override
    public int compareTo(Leave another) {
        return this.startDay.getnumDate() > another.startDay.getnumDate() ? 1 : -1;
    }

    public boolean isOverlapped(Leave old) {
        if (startDay.getnumDate() <= old.startDay.getnumDate()
                && endDay.getnumDate() >= old.startDay.getnumDate())
            return true;

        else if (startDay.getnumDate() >= old.startDay.getnumDate()
                && startDay.getnumDate() <= old.endDay.getnumDate())
            return true;

        else
            return false;

    }

}
