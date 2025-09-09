package ulb.exceptions;

import java.util.List;
import javafx.scene.control.TextField;

public class BadTypeException extends Exception {

    List<TextField> badTextField;

    public BadTypeException(String message, List<TextField> badTextField) {
        super(message);
        this.badTextField = badTextField;
    }

    public List<TextField> getBadTextField() { return this.badTextField; }
}