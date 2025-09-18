//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Test");
        String output;

        DayFinder finder = new DayFinder();
        Input userInput = new Input();

        output = finder.finder(userInput.getInput());
        while(output.equals("No input")) {
            System.out.println("Invalid input");
            output = finder.finder(userInput.getInput());
            continue;
        }
        System.out.println(output);
    }
}
