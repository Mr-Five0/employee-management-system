public class ExInsufficientLeaves extends Exception {
    public ExInsufficientLeaves(int leaveNum) {
        super("Insufficient balance of annual leave. "+ leaveNum +" days left only!");
    }
}
