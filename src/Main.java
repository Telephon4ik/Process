import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    static long[] Pids = new long[4];
    static int a = 0;
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner in = new Scanner(System.in);
        int kills = 0;
        int mercy = 0;
        String[] procs = {"notepad.exe", "calc.exe", "mspaint.exe"};
        ProcessBuilder notepad = new ProcessBuilder(procs[0]);
        ProcessBuilder calc = new ProcessBuilder(procs[1]);
        ProcessBuilder mspaint = new ProcessBuilder(procs[2]);
        Process Notepad = notepad.start();
        Process Calc = calc.start();
        Process Mspaint = mspaint.start();
        Process[] processes = {Notepad, Calc, Mspaint};
        for (int i = 0; i < 3; i++){
            boolean killed = runProcess(processes[i], in, procs[i]);
            if (killed) kills++; else mercy++;
        }
        System.out.print("Введите имя процесса (например, notepad.exe): ");
        String procName = in.nextLine();
        ProcessBuilder porc = new ProcessBuilder(procName);
        Process Proc = porc.start();
        boolean killed = runProcess(Proc, in, procName);
        if (killed) kills++; else mercy++;
        for (int i = 0; i < 3; i++){
            System.out.println("PID: " + Pids[i] + " процесса: " + procs[i]);
        }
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
    private static boolean runProcess(Process proc, Scanner in, String nameproc) throws IOException, InterruptedException {

        ProcessHandle.Info info = proc.info();
        System.out.println(
                "\nРодился процесс: " + nameproc +
                        "\nБИО:" +
                        "\n    PID: " + proc.pid() +
                        (info.command().isPresent() ? "\n    Команда: " + info.command().get() : "") +
                        (info.arguments().isPresent() ? "\n    Аргументы: " + String.join(" ", info.arguments().get()) : "") +
                        (info.startInstant().isPresent() ? "\n    Время запуска: " + info.startInstant().get() : "") +
                        (info.user().isPresent() ? "\n    Пользователь: " + info.user().get() : "")
        );
        Pids[a++] = proc.pid();
        Thread.sleep(3000);
        System.out.print("Вы хотите совершить убийство процесса (да или нет)? ");
        String answer = in.nextLine();
        boolean killed = false;
        if (Objects.equals(answer, "да")) {
            proc.destroyForcibly();
            System.out.println("Вы совершили убийство процесса: " + nameproc);
            killed = true;
        } else {
            System.out.println("Вы оставили жизнь процессу: " + nameproc);
        }
        return killed;
    }
}
