package Kitchen;

import java.util.InputMismatchException;

final class menu{

    private String item;

    private menu(String item){
        this.item = item;
    }

    public static int price(String item){
        item.toLowerCase();
        int amt=0;
        switch (item) {
            case "pizza":
                amt = 300;
                break;
            
            case "pasta":
                amt = 250;
                break;
            
            case "soup":
                amt = 150;
                break;

            default:
                throws ItemUnavaliableException {
                    throw new ItemUnavaliableException(item + "is not on the menu");
                    break;
                }
        }
        return amt;
    }
}