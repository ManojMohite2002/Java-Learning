public class Access {
    static class Customer {
        private String role = "Member";
        public String label() { return role; }
    }
    public static void main(String[] args) throws Exception {
        System.out.println(new Customer().label());
    }
}
