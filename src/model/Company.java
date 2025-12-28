import java.util.ArrayList;
import java.util.Collections;

public class Company {
	private ArrayList<Employee> allEmployees;
	private ArrayList<Team> allTeams;
	private ArrayList<Project> allProjects;

	private static Company instance = new Company();

	private Company() {
		allEmployees = new ArrayList<>();
		allTeams = new ArrayList<>();
		allProjects = new ArrayList<>();
	}

	public static Company getInstance() {
		return instance;
	}

	public Employee createEmployee(String name, int yle) {
		Employee e = new Employee(name, yle);
		allEmployees.add(e);
		Collections.sort(allEmployees);
		return e;
	}

	public void listEmployees() {
		for (Employee e : allEmployees) {
			System.out.println(e.toString());
		}
	}

	public void addEmployee(Employee e) {
		allEmployees.add(e);
		Collections.sort(allEmployees);
	}

	public void removeEmployee(Employee e) {
		allEmployees.remove(e);
		Collections.sort(allEmployees);
	}

	public Employee findEmployee(String nameToSearch) {
		Employee e = Employee.searchEmployee(allEmployees, nameToSearch);
		return e;
	}

	public Team createTeam(String name, String head) {
		Employee e = Employee.searchEmployee(allEmployees, head);
		e.setRole(1);
		Team t = new Team(name, e);
		allTeams.add(t);
		Collections.sort(allTeams);
		return t;
	}

	public void listTeams() {
		Team.list(allTeams);
	}

	public void listTeamMember(String name) {
		Team.listAllMembers(findTeamByName(name));
	}

	public void addTeam(Team t) {
		allTeams.add(t);
		Collections.sort(allTeams);
	}

	public void removeTeam(Team t) {
		allTeams.remove(t);
		Collections.sort(allTeams);
	}

	public Team findTeamByName(String nameToSearch) {
		Team t = Team.searchTeam(allTeams, nameToSearch);
		return t;
	}

	public Team findTeamByEmployee(Employee e) {
		for (Team t : allTeams) {
			if (t.checkMember(e) != null)
				return t;
		}
		return null;

	}

	public Project createProject(String name, String startDate, String duration) {
		Project p = new Project(name, startDate, duration);
		allProjects.add(p);
		Collections.sort(allProjects);
		return p;
	}

	public void addProject(Project p) {
		allProjects.add(p);
		Collections.sort(allProjects);
	}

	public void removeProject(Project p) {
		allProjects.remove(p);
		Collections.sort(allProjects);
	}

	public Project assignProject(String ProjectName, String TeamName) {
		Project p = Project.searchProject(allProjects, ProjectName);
		Team t = Team.searchTeam(allTeams, TeamName);
		p.assign(t);
		return p;
	}

	public void unassignProject(Project p) {
		p.unassign();
	}

	public void listProjects() {
		Project.list(allProjects);
	}

	public Project findProject(String nameToSearch) {
		Project p = Project.searchProject(allProjects, nameToSearch);
		return p;
	}

	public Project findProjectByEmployee(Employee e) {
		return(Project.searchProjectByEmployee(allProjects, e) == null)?null:Project.searchProjectByEmployee(allProjects, e);
	}

	public Leave newLeave(String start, String end) {
		Leave l = new Leave(start, end);
		return l;
	}

	public void listLeaves() {
		for (Employee e : allEmployees) {
			e.listLeaves();
		}
	}

	public void listLeaves(String name) {
		Employee e = Employee.searchEmployee(allEmployees, name);
		e.listLeaves();
	}

	
	public boolean isAllowToLeave(Employee e) {
		//if project day less than 5 day return false
		
		return true;
	}
}