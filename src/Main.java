import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner in = new Scanner(System.in);
        int kills = 0;
        int mercy = 0;
        String[] processes = {"notepad.exe", "calc.exe", "mspaint.exe"};
        for (String procName : processes) {
            boolean killed = runProcess(procName, in);
            if (killed) kills++; else mercy++;
        }
        System.out.print("Введите имя процесса (например, notepad.exe): ");
        String procName = in.nextLine();
        boolean killed = runProcess(procName, in);
        if (killed) kills++; else mercy++;
        System.out.println("\n=== Итоги вашей жизни ===");
        System.out.println("Убийств: " + kills + "\nМилосердия: " + mercy);
        if (kills > mercy) {
            System.out.println("Ваша жизнь полна жестокости.");
        } else if (mercy > kills) {
            System.out.println("Ваша жизнь полна милосердия.");
        } else {
            System.out.println("Ваша жизнь сбалансирована между жестокостью и милосердием.");
        }
    }
    private static boolean runProcess(String command, Scanner in) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(command);
        Process proc = pb.start();
        ProcessHandle.Info info = proc.info();
        System.out.println(
                "\nРодился процесс: " + command +
                        "\nБИО:" +
                        "\n    PID: " + proc.pid() +
                        (info.command().isPresent() ? "\n    Команда: " + info.command().get() : "") +
                        (info.arguments().isPresent() ? "\n    Аргументы: " + String.join(" ", info.arguments().get()) : "") +
                        (info.startInstant().isPresent() ? "\n    Время запуска: " + info.startInstant().get() : "") +
                        (info.user().isPresent() ? "\n    Пользователь: " + info.user().get() : "")
        );
        Thread.sleep(3000);
        System.out.print("Вы хотите совершить убийство процесса (да или нет)? ");
        String answer = in.nextLine();
        boolean killed = false;
        if (Objects.equals(answer, "да")) {
            proc.destroyForcibly();
            System.out.println("Вы совершили убийство процесса: " + command);
            killed = true;
        } else {
            System.out.println("Вы оставили жизнь процессу: " + command);
        }
        return killed;
    }
}
