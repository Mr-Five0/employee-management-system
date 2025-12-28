public class CmdHire extends RecordedCommand {
    Employee e;
    Company c;

    @Override
    public void execute(String[] cmdParts) {
        try {
            if (cmdParts.length < 3)
                throw new ExInsufficientArguments();
            c = Company.getInstance();
            if (c.findEmployee(cmdParts[1])!=null)
                throw new ExEmployeeAlreadyExists();
            e = c.createEmployee(cmdParts[1], Integer.parseInt(cmdParts[2]));

            addUndoCommand(this);
            clearRedoList();

            System.out.println("Done.");
        } catch (NumberFormatException e) {
            System.out.println("Wrong number format for annual leaves!");
        } catch (ExInsufficientArguments e) {
            System.out.println(e.getMessage());
        } catch (ExEmployeeAlreadyExists e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void undoMe() {
        c.removeEmployee(e);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        c.addEmployee(e);
        addUndoCommand(this);
    }

}
