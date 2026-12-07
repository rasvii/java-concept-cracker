package src.main.exceptions;

public class ExceptionTester {

    public void throwCheckedException() throws MyCustomCheckedException {
        throw new MyCustomCheckedException("here whatever");
    }

    public void throwUncheckedException() {
        throw new MyCustomUncheckedException("here whatever");
    }
}
