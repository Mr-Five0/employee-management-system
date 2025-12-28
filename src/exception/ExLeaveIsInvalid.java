public class ExLeaveIsInvalid extends Exception{
    public ExLeaveIsInvalid(String name,String date){
        super("The leave is invalid.  Reason: Project "+name+" will be in its final stage during "+date+".");
    }

    public ExLeaveIsInvalid(String message){
        super(message);
    }
}
