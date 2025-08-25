import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.print("Vad heter du?:");
        String name = input.nextLine();

        System.out.print("Hur gammal är du?:");
        int age = input.nextInt();

        System.out.print("Är du medlem i VIP-klubben (true/false)?:");
        Boolean vip = input.nextBoolean();

        if (age >= 18 && vip) {
            System.out.println("hej! "+name+ " du är välkommen in i klubben!");
        } else {
            System.out.println("AJABAJA!! "+name+" du är inte välkommen in i denna klubb eftersom att du inte uppfyller kraven.");
        }

        input.close();

    }
}
