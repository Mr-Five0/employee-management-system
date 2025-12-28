public class CmdCreateProject extends RecordedCommand {
    Company c;
    Project p;

    @Override
    public void execute(String[] cmdParts) {
        try {
            if (cmdParts.length != 4)
                throw new ExInsufficientArguments();

            c = Company.getInstance();
            if (c.findProject(cmdParts[1])!=null)
                throw new ExProjectAlreadyExists();
            
            p = c.createProject(cmdParts[1], cmdParts[2], cmdParts[3]);

            addUndoCommand(this);
            clearRedoList();

            System.out.println("Done.");
        } catch (NumberFormatException e){
            System.out.println("Wrong number format for project duration!");
        } catch (ExInsufficientArguments e) {
            System.out.println(e.getMessage());
        } catch (ExProjectAlreadyExists e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void undoMe() {
        c.removeProject(p);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        c.addProject(p);
        addUndoCommand(this);
    }

}
