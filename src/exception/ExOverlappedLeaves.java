public class ExOverlappedLeaves extends Exception{
    public ExOverlappedLeaves(Leave l) {
        super("Leave overlapped: The leave period "+l.getStartDay().toString()+" to "+l.getEndDay().toString()+" is found!");
    }

    public ExOverlappedLeaves(String message) {
        super(message);
    }
}
