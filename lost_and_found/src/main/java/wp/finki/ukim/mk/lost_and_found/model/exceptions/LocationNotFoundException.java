package wp.finki.ukim.mk.lost_and_found.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import wp.finki.ukim.mk.lost_and_found.model.Location;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class LocationNotFoundException extends RuntimeException{
    public LocationNotFoundException(){
        super("Location not found with!");
    }
}
