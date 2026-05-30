package wp.finki.ukim.mk.lost_and_found.model.exceptions;

public class ItemNotFoundException extends RuntimeException{
    public ItemNotFoundException(){
        super("Item not found!");
    }
}
