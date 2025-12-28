import java.util.ArrayList;

public class Project implements Comparable<Project>{
    private String projectName;
    private String startDate;
    private Day endDate;
    private Team team;

    public Project(String name, String sDate, String duration) {
        projectName = name;
        startDate = sDate;
        endDate = new Day(sDate).clone();
        endDate.add(Integer.parseInt(duration)-1);
    }

    public static void list(ArrayList<Project> list) {
        System.out.printf("%-9s%-13s%-13s%-5s\n", "Project", "Start Day", "End Day", "Team");
        for (Project p : list) {
            System.out.printf("%-9s%-13s%-13s%-5s\n", p.projectName, p.startDate, p.endDate, (p.team == null ? "--" : p.team.toString()));
        }
    }

    public static Project searchProject(ArrayList<Project> list, String name){
        for(Project p : list){
            if(p.projectName.equals(name)){
                return p;
            }
        }
        return null;
    }

    public static Project searchProjectByTeam(ArrayList<Project> list, Team t){
        for(Project p : list){
            if(p.getTeam() == t){
                return p;
            }
        }
        return null;
    }

    public static Project searchProjectByEmployee(ArrayList<Project> list, Employee e){
        for(Project p : list){
            if(p.getTeam() != null && p.getTeam().checkMember(e) != null){
                return p;
            }
        }
        return null;
    }

    public Day getStartDate(){
        return new Day(startDate);
    }

    public Day getEndDate(){
        return endDate;
    }
    public Team getTeam(){
        return team;
    }

    public String getProjectName(){
        return projectName;
    }

    public void assign(Team t){
        team = t;
    }

    public void unassign(){
        team = null;
    }

    public int getRemainDays(){
        return SystemDate.getInstance().getnumDate()-endDate.getnumDate() + 1;
    }
    
    @Override
    public int compareTo(Project another) {
        return this.projectName.compareTo(another.projectName);
    }
    
}
