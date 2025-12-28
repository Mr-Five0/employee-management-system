public class CmdAssign extends RecordedCommand {
    Company c;
    Project p;
    String TeamName;

    @Override
    public void execute(String[] cmdParts) {
        try {
            if (cmdParts.length != 3)
                throw new ExInsufficientArguments();

            c = Company.getInstance();

            if (c.findProject(cmdParts[1]) == null)
                throw new ExProjectNotFound();
            if (c.findTeamByName(cmdParts[2]) == null)
                throw new ExTeamNotFound();
            if (c.findProject(cmdParts[1]).getTeam() != null)
                throw new ExProjectAlreadyAssigned();

            p = c.assignProject(cmdParts[1], cmdParts[2]);
            TeamName = cmdParts[2];

            addUndoCommand(this);
            clearRedoList();

            System.out.println("Done.");
        } catch (ExInsufficientArguments e) {
            System.out.println(e.getMessage());
        } catch (ExProjectNotFound e) {
            System.out.println(e.getMessage());
        } catch (ExTeamNotFound e) {
            System.out.println(e.getMessage());
        } catch (ExProjectAlreadyAssigned e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void undoMe() {
        c.unassignProject(p);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        c.assignProject(p.getProjectName(), TeamName);
        addUndoCommand(this);
    }

}