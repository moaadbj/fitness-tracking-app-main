package ulb.exceptions;

import java.util.List;
import javafx.scene.control.TextField;

public class EmptyFieldsException extends Exception {

    List<TextField> emptyTextField;

    public EmptyFieldsException(String message, List<TextField> emptyTextField) {
        super(message);
        this.emptyTextField = emptyTextField;
    }

    public List<TextField> getEmptyTextField() { return this.emptyTextField; }
}
