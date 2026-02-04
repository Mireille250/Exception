import java.io.FileNotFoundException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       InvalidInputException valid =new InvalidInputException();
        try {
            int result1 = (10/2);
            System.out.println("Result :"+result1);
           int result2 =(10/0);
            System.out.println("Result:"+result2);
        }catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            processFile("nonExistingFile.txt");
             } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
    }
        try {
             validateInput(-5);
            } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());

    }
        System.out.println("program finished running");
    }
}