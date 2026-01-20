
public class ThirdProgram {
    // control statement : sequential , conditional (if else) , iterational : for
    // (repitition) , break (switch to break the flow )and continue (skip the
    // particular statement defined in condition and then continue)
    public static void main(String[] args) {
        int a, b;
        a = 20;
        b = 40;
        String country = "India";
        String state = " Delhi";
        if (country.equals("India")) {
            System.out.println("Country is India ");
        }
        else if (state.equals("Delhi")) {
            System.out.println("and state is Delhi");
        }
        else {
            System.out.println("Wrong Country is selected ");
        }
        b = (a == 20) ? 20 : 40; // ternary operator
        System.out.println("Value of b is :" + b);
        SwitchExample se = new SwitchExample();
        se.menuOption();
    }
}