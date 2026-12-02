package Kitchen;

public class Daysales {
    private int bill_count=0;
    private int total_amt=0;

    int issueBill(int amount){
        return 0;
    }

    synchronized void getBillCount(){
        System.out.println("Total Bills : " + bill_count);
    }

    synchronized void getTotal(){
        System.out.println("Day Total : " + total_amt);
    }
}

