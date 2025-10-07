
package view;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner sc = new Scanner(System.in);

    public String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    public void println(String msg) {
        System.out.println(msg);
    }

    public void showList(List<String> items) {
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("[%d] %s%n", i, items.get(i));
        }
    }
}
