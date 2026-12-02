package Kitchen;

public class Counter extends Thread implements Runnable{
    
    Counter counter;
    int DaySales;
    String items[];
    int i=0;
    int count=0;
    int price;
    int Charge;

    Counter(Counter counter, String items[], int DaySales) {
        this.counter = counter;
        this.DaySales = DaySales;
        for (String string : items) {
            this.items[i]=items[i];
            i++;
        }
    }

    synchronized void add(){
        count++;
    }

    public void getName(){

    }

    public void getBills(){
        
    }

    public void getRejected(){
        
    }

    public void getAmount(){
        
    }

    public void run() {
        for (int i = 1; i <= 1000; i++) {
            price = menu.price(items[i]) + extraCharge();
            counter.add();

        }
    }

}


// Counter (abstract, 
// implements Runnable)
// Constructor takes the counter name, an array of item names, and the 
// shared DaySales. It has an abstract method extraCharge() that the 
// subclasses fill in. It keeps its own count of bills made, items rejected, and 
// amount collected (these belong to this counter only, so they need no 
// synchronized).
// run() of Counter For each item, in array order: (1) price = Menu.price(item) + 
// extraCharge(); (2) sleep 50 ms (time to prepare the bill); (3) get a bill 
// number from issueBill(price); (4) update this counter's own 
// counts; (5) print B<bill number with 2 digits> <counter 
// name> <item> Rs. <price>, for example B01 Dine-in Pizza 
// Rs. 320. If Menu.price throws ItemUnavailableException, add 
// 1 to rejected, print <counter 