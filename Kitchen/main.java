package Kitchen;

public class main {
    public static void main(String[] args) {
        Daysales obj = new Daysales();
        Counter c1= new Counter(1, args, 0);
        Counter c2= new Counter(2, args, 0);

    }
}
// Create one DaySales object.
// 2 Create the two counters and keep them in an array of type Counter. Dine-in items: Pizza, 
// Soup, Sushi, Pasta. Online items: Soup, Pasta, Burger, Pizza.
// 3 For each counter, create a Thread from it (give the thread the counter's name) and start it.
// 4 Wait until both threads have finished (use join()). Only then print the summary: one line 
// per counter, then the total bills (from DaySales), the total rejected (add up the counters), 
// and the day total (from DaySales).