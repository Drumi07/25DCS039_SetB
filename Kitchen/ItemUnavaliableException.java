package Kitchen;

public class ItemUnavaliableException extends Exception {
    String item;
    int rejected=0;
    
    public ItemUnavaliableException(String msg){
    super(msg);
    }

}
