public class CmdListLeaves implements Command {

    @Override
    public void execute(String[] cmdParts) {
        Company c = Company.getInstance();

        if (cmdParts.length == 2)
            c.listLeaves(cmdParts[1]);
        else
            c.listLeaves();
    }
    
}
