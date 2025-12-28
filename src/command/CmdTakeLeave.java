public class CmdTakeLeave extends RecordedCommand {
    Company c;
    Employee e;
    Leave l;

    @Override
    public void execute(String[] cmdParts) {
        try {
            if (cmdParts.length < 4)
                throw new ExInsufficientArguments();

            c = Company.getInstance();
            e = c.findEmployee(cmdParts[1]);

            if (e == null)
                throw new ExEmployeeNotFound();

            l = c.newLeave(cmdParts[2], cmdParts[3]);

            if (e.getAnnualLeaves() < l.getLeaveDays())
                throw new ExInsufficientLeaves(e.getAnnualLeaves());
            
            //if isAllowToLeave()==false throw ExLeaveIsInvalid
            //if project day less than 5 day
            if (c.findProjectByEmployee(e) != null) {
                
            }

            for (Leave leave : e.getLeaveRecords()) {
                if (l.isOverlapped(leave))
                    throw new ExOverlappedLeaves(leave);
            }

            e.takeLeave(l);

            addUndoCommand(this);
            clearRedoList();

            System.out.println("Done.  " + e.leaveRemaining());
        } catch (NumberFormatException e) {
            System.out.println("Wrong number format for annual leaves!");
        } catch (ExInsufficientArguments e) {
            System.out.println(e.getMessage());
        } catch (ExEmployeeNotFound e) {
            System.out.println(e.getMessage());
        } catch (ExInsufficientLeaves e) {
            System.out.println(e.getMessage());
        } catch (ExOverlappedLeaves e) {
            System.out.println(e.getMessage());
        } /* catch (ExLeaveIsInvalid e) {
            System.out.println(e.getMessage());
        } */
    }

    @Override
    public void undoMe() {
        e.removeLeave(l);
        addRedoCommand(this);
    }

    @Override
    public void redoMe() {
        e.takeLeave(l);
        addUndoCommand(this);
    }

}
