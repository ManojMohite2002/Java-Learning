public class ReservationDesk {
    public static void main(String[] args) {
        var seats = new java.util.TreeSet<>(java.util.List.of("A1","A2","B1","B2"));
        var booked = new java.util.HashSet<String>();
        var scanner = new java.util.Scanner(System.in);
        System.out.println("reserve A1 | cancel A1 | list | quit");
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine().strip();
            if (input.equals("quit")) return;
            if (input.equals("list")) {
                seats.stream().filter(s -> !booked.contains(s)).forEach(System.out::println);
                continue;
            }
            String[] parts = input.split(" +");
            if (parts.length != 2 || !seats.contains(parts[1])) {
                System.out.println("Unknown seat"); continue;
            }
            System.out.println(switch(parts[0]) {
                case "reserve" -> booked.add(parts[1]) ? "Reserved" : "Taken";
                case "cancel" -> booked.remove(parts[1]) ? "Cancelled" : "Not reserved";
                default -> "Unknown command";
            });
        }
    }
}
