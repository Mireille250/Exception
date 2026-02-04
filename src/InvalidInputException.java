import java.io.FileNotFoundException;

public class InvalidInputException extends Exception {
    public InvalidInputException(String message){
        super(message);
    }
    public static int divide(int a,int b) {
        if (b == 0){
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a/b;
    }
    public static void processFile(String fileName) throws FileNotFoundException {
        if (!fileName.equals("existingFile.txt")) {
            throw new FileNotFoundException("File not found: "+fileName);
        }
        System.out.println("File processed successfully:"+fileName);
    }
    public static void validateInput(int input) throws InvalidInputException {
        if (input<0) {
            throw new InvalidInputException("Invalid input: "+input);
        }
        System.out.println("Invalid input:"+input);
    }
}
