public class ExProjectAlreadyAssigned extends Exception {
    public ExProjectAlreadyAssigned() {
        super("This project is already assigned to the team: ");
    }

    public ExProjectAlreadyAssigned(String message) {
        super(message);
    }
}
