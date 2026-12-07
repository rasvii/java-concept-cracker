package src.main.exceptions;

public class ExceptionMain {

    public static void main(String[] args) {
        ExceptionTester ex = new ExceptionTester();

        try {
            ex.throwCheckedException();
        } catch (MyCustomCheckedException e) {
            throw new RuntimeException(e);
        }

        ex.throwUncheckedException();
    }
}
