public class ExEmployeeAlreadyInTeam extends Exception{
    public ExEmployeeAlreadyInTeam(String employeeName, String teamName){
        super(employeeName+" has already joined another team: "+teamName);
    }
    public ExEmployeeAlreadyInTeam(String message){
        super(message);
    }
}
