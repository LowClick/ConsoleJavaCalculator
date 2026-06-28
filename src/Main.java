import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner sharedScanner = new Scanner(System.in);
        Calc myCalc = new Calc(sharedScanner);
        myCalc.calc();
        CalcTest myTest = new CalcTest();
        myTest.test();
        sharedScanner.close();
    }
}
