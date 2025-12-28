import java.util.*;

public class Team implements Comparable<Team>{
    private String teamName;
    private Day dateSetup;
    private ArrayList<Employee> members = new ArrayList<>();

    public Team(String n, Employee hd) {
        teamName = n;
        members.add(hd);
        dateSetup = SystemDate.getInstance().clone();
    }

    public static void list(ArrayList<Team> list) {
        System.out.printf("%-14s%-10s%-13s\n", "Team Name", "Leader", "Setup Date");
        for (Team t : list) {
            System.out.printf("%-14s%-10s%-13s\n", t.teamName, t.members.get(0).getName(), t.dateSetup.toString());
        }
    }

    public static void listAllMembers(Team t) {
        System.out.printf("%-10s%-10s%-23s\n", "Role", "Name", "Current / coming leaves");
        for (Employee e : t.members) {
            System.out.printf("%-10s%-10s%-23s\n", 
                e.getRole()==1?"Leader":"Member", e.getName(), e.getLeaveList());
        }
    }

    public String getTeamName() {
        return teamName;
    }

    public static Team searchTeam(ArrayList<Team> list, String name){
        for(Team t : list){
            if(t.teamName.equals(name)){
                return t;
            }
        }
        return null;
    }

    public void addMember(Employee e){
        members.add(e);
        Collections.sort(members);
    }

    public void removeMember(Employee e){
        members.remove(e);
        Collections.sort(members);
    }

    public Employee checkMember(Employee e){
        for (Employee employee : members) {
            if(e!=null&&employee.getName().equals(e.getName())){
                return employee;
            }
        }
        return null;
    }

    @Override
    public String toString(){
        String s = teamName+" (";
        for (int i = 0; i < members.size(); i++) {
            s += members.get(i).getName();
            if(i!=members.size()-1){
                s += ", ";
            }
        }
        return s+")";
    }

    @Override
    public int compareTo(Team another) {
        return this.teamName.compareTo(another.teamName);
    }
}