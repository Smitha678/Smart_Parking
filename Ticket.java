public class Ticket {

    private static int counter = 1;

    private int ticketId;

    public Ticket() {

        ticketId = counter++;
    }

    public int getTicketId() {
        return ticketId;
    }
}