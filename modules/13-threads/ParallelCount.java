public class ParallelCount {
    public static void main(String[] args) throws Exception {
        var count = new java.util.concurrent.atomic.AtomicInteger();
        Runnable add = () -> { for (int i=0; i<500; i++) count.incrementAndGet(); };
        Thread first = new Thread(add), second = new Thread(add);
        first.start(); second.start(); first.join(); second.join();
        System.out.println(count.get());
    }
}
