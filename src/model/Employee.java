import java.util.*;

public class Employee implements Comparable<Employee> {
    private String name;
    private int entitledLeave;
    private int annualLeaves;
    private ArrayList<Leave> leaveRecords;
    private int role;

    public Employee(String n, int yle) {
        this.name = n;
        this.annualLeaves = yle;
        entitledLeave = yle;
        leaveRecords = new ArrayList<>();
        role=0;
    }

    public String getName() {
        return name;
    }

    public void setRole(int r) {
        this.role = r;
    }

    public int getRole() {
        return this.role;
    }

    public int getAnnualLeaves() {
        return this.annualLeaves;
    }

    public static Employee searchEmployee(ArrayList<Employee> list, String nameToSearch) {
        for (Employee employee : list) {
            if (employee.getName().equals(nameToSearch)) {
                return employee;
            }
        }
        return null;
    }

    public void takeLeave(Leave l) {
        leaveRecords.add(l);
        //check this
        reduceAnnualLeaves(l.getLeaveDays());
        Collections.sort(leaveRecords);
    }

    public void removeLeave(Leave l) {
        leaveRecords.remove(l);
        addAnnualLeaves(l.getLeaveDays());
        Collections.sort(leaveRecords);
    }

    public void addAnnualLeaves(int days) {
        annualLeaves += days;
    }

    public void reduceAnnualLeaves(int days) {
        annualLeaves -= days;
    }

    public String leaveRemaining() {
        return name + "'s remaining annual leave: " + annualLeaves + " days";
    }

    public ArrayList<Leave> getLeaveRecords() {
        return leaveRecords;
    }

    public void listLeaves() {
        cleanOldLeave();

        String s = name + ": ";

        if (leaveRecords.size() > 0) {
            for (int i = 0; i < leaveRecords.size(); i++) {
                s += leaveRecords.get(i).getRec();
                s += (i < leaveRecords.size() - 1) ? ", " : "";
            }
        } else {
            s += "--";
        }
        System.out.println(s);
    }

    public String getLeaveList(){
        cleanOldLeave();
        String s = "";

        if (leaveRecords.size() > 0) {
            for (int i = 0; i < leaveRecords.size(); i++) {
                s += leaveRecords.get(i).getRec();
                s += (i < leaveRecords.size() - 1) ? ", " : "";
            }
        } else {
            s += "--";
        }
        return s;
    }

    public void cleanOldLeave(){
        Iterator<Leave> iterator = leaveRecords.iterator();
        while (iterator.hasNext()) {
            Leave leave = iterator.next();
            if (SystemDate.getInstance().getnumDate() > leave.getEndDay().getnumDate()) {
                iterator.remove();
            }
        }
    }

    @Override
    public int compareTo(Employee another) {
        if (getRole() == 1) return 1;
        else if (another.getRole() == 1) return 1;
        else return getName().compareTo(another.getName());
    }

    public String toString() {
        return name + " (Entitled Annual Leaves: " + entitledLeave + " days)";
    }
}