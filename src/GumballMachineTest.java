public class GumballMachineTest {
    public static void main(String[] args) {
        GumballMachine machine1 = new GumballMachine(5);//SoldOutState
        machine1.ejectQuarter();
        machine1.insertQuarter();
        machine1.insertQuarter();
        
//        machine1.insertQuarter(); // HasQuarter
//        machine1.turnCrank();     // SoldState → NoQuarter
//        machine1.insertQuarter();
//        machine1.turnCrank();
//        machine1.insertQuarter();
//        machine1.turnCrank();
//        machine1.insertQuarter();
//        machine1.turnCrank();
//        machine1.insertQuarter();
//        machine1.turnCrank();
//
//        machine1.insertQuarter();
//        machine1.turnCrank();
    }
}
