public class CalcTest {
    Calc myCalc = new Calc(null);
    protected void test() {
        double addResult = myCalc.add(5.5, 6.5);
        if(addResult == 12) {
            System.out.println("Adding is workin well");;
        } else {
            System.out.println("WHA YOU CODED IN ADD METHOD BRO!?");
        }
        double divideOnZero = myCalc.divide(10, 0);
        if(Double.isNaN(divideOnZero)) {
            System.out.println("YOU CODED NICE");
        } else {
            System.out.println("WHA YOU CODED IN DIVIDE METHOD BRO!?");
        }
    }
}
