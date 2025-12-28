public class CmdSetupTeam extends RecordedCommand {
    Company c;
    Team t;

    @Override
    public void execute(String[] cmdParts) {
        try {
            if (cmdParts.length < 3)
                throw new ExInsufficientArguments();

            c = Company.getInstance();
            
            if (c.findTeamByName(cmdParts[1]) != null)
                throw new ExTeamAlreadyExists();

            if (c.findEmployee(cmdParts[2]) == null)
                throw new ExEmployeeNotFound();
            
            if (c.findTeamByEmployee(c.findEmployee(cmdParts[2])) != null) 
                throw new ExEmployeeAlreadyInTeam(cmdParts[2], c.findTeamByEmployee(c.findEmployee(cmdParts[2])).getTeamName());
            

            t = c.createTeam(cmdParts[1], cmdParts[2]);

            addUndoCommand(this);
            clearRedoList();

            System.out.println("Done.");
        } catch (ExInsufficientArguments e) {
            System.out.println(e.getMessage());
        } catch (ExTeamAlreadyExists e) {
            System.out.println(e.getMessage());
        } catch (ExEmployeeNotFound e) {
            System.out.println(e.getMessage());
        } catch (ExEmployeeAlreadyInTeam e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void undoMe() {
        c.removeTeam(t);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        c.addTeam(t);
        addUndoCommand(this);
    }

}
