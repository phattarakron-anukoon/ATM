class MyTestException extends RuntimeException {

    private int errorCode;

    public MyTestException(String message, int errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return errorCode;
    }
}

class MyTestException extends RuntimeException {

    private int errorCode;

    public MyTestException(String message, int errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return errorCode;
    }
}

public class ATMTest {

    public static void main(String[] args) {

        try {
            withdraw(1000, 1500);
        } catch (MyTestException e) {
            System.out.println("Error code: " + e.getErrorCode());
            System.out.println("Message: " + e.getMessage());
        }
    }

    public static void withdraw(double balance, double amount) {
        if (amount > balance) {
            throw new MyTestException("Insufficient balance", 2001);
        }
        System.out.println("Withdraw successful");
    }
}
