package ulb.exceptions;

public class InvalidDatabaseParameter extends Exception {
    public String parameter;

    public InvalidDatabaseParameter(String parameter) { this.parameter = parameter; }
}
