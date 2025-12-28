public class CmdStartNewDay extends RecordedCommand{
    Day newDay;
    Day oldDay;
    Day tempDay;

    @Override
    public void execute(String[] cmdParts) {
        try {
            if (cmdParts.length < 2)
                throw new ExInsufficientArguments();

            oldDay=SystemDate.getInstance().clone();
            newDay=SystemDate.getInstance();
            newDay.set(cmdParts[1]);
            
            addUndoCommand(this);
            clearRedoList();
            System.out.println("Done.");
        } catch (ExInsufficientArguments e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void undoMe() {
        tempDay=newDay;
        newDay.set(oldDay.toString());
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        oldDay=newDay;
        newDay.set(tempDay.toString());
        addUndoCommand(this);
    }
    
}
