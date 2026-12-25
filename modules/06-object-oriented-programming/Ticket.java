public class Ticket {
    private boolean claimed;

    boolean claim() {
        if (claimed) return false;
        claimed = true;
        return true;
    }
    public static void main(String[] args) {
        Ticket ticket = new Ticket();
        System.out.println(ticket.claim());
        System.out.println(ticket.claim());
    }
}
