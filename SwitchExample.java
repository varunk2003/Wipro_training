import java.util.Scanner;
class SwitchExample {
    // when we have one variable to check with multiple conditions go for a switch
    // case like a menu
    public void menuOption() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your choice");
        int option = sc.nextInt();
        switch (option) {
            case 1:
                System.out.println("Item added");
                break;
            case 2:
                System.out.println("Item deleted");
                break;
            case 3:
                System.out.println("Item updated");
                break;
            case 4:
                System.out.println("Item added");
                System.exit(0);
        }
        sc.close();
    }
}