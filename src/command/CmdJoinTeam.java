public class CmdJoinTeam extends RecordedCommand {
    Company c;
    Team t;
    Employee e;

    @Override
    public void execute(String[] cmdParts) {
        try {
            if (cmdParts.length < 3)
                throw new ExInsufficientArguments();

            c = Company.getInstance();

            if (c.findEmployee(cmdParts[1]) == null)
                throw new ExEmployeeNotFound();

            e = c.findEmployee(cmdParts[1]);

            if (c.findTeamByName(cmdParts[2]) == null)
                throw new ExTeamNotFound();

            t = c.findTeamByName(cmdParts[2]);

            if (c.findTeamByEmployee(e) != null)
                throw new ExEmployeeAlreadyInTeam(e.getName(), c.findTeamByEmployee(e).getTeamName());

            t.addMember(e);

            addUndoCommand(this);
            clearRedoList();

            System.out.println("Done.");
        } catch (ExInsufficientArguments e) {
            System.out.println(e.getMessage());
        } catch (ExEmployeeAlreadyInTeam e) {
            System.out.println(e.getMessage());
        } catch (ExTeamNotFound e) {
            System.out.println(e.getMessage());
        } catch (ExEmployeeNotFound e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void undoMe() {
        t.removeMember(e);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        t.addMember(e);
        addUndoCommand(this);
    }

}
