import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        EventManager events = EventManager.getInstance();

        LogModule logger = new LogModule();
        UIModule ui = new UIModule();
        AuthModule auth = new AuthModule();

        events.subscribe("LOGIN", logger);
        events.subscribe("LOGOUT", logger);
        events.subscribe("ERROR", logger);

        events.subscribe("LOGIN", ui);
        events.subscribe("ERROR", ui);

        events.subscribe("LOGOUT", auth);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Система запущена. Оберіть дію (профіль події):");

        while (running)
        {
            System.out.println("\n================ MENU ================");
            System.out.println("1.ВХІД користувача (Login)");
            System.out.println("2.ВИХІД користувача (Logout)");
            System.out.println("3.ПОМИЛКУ доступу (Error)");
            System.out.println("0. Вихід з програми");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            switch (choice)
            {
                case "1":
                    auth.loginUser("PEC_PATRON");
                    break;
                case "2":
                    auth.logoutUser("PEC_PATRON");
                    break;
                case "3":
                    auth.triggerError();
                    break;
                case "0":
                    running = false;
                    System.out.println("Завершення роботи...");
                    break;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
        scanner.close();
    }
}