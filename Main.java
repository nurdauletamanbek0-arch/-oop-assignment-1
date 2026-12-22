import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = null;
        while (room == null && scanner.hasNextLine()) {
            try {
                int n = toNumber(scanner.nextLine());
                LockerRoom newRoom = new LockerRoom(n);
                String[] sizes = scanner.nextLine().trim().split(" +");
                if (sizes.length != n) {
                    System.out.println("Error: enter exactly " + n + " sizes");
                    continue;
                }
                for (int i = 0; i < n; i++) {
                    newRoom.addLocker(toNumber(sizes[i]));
                }
                room = newRoom;
                room.printStatus();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        while (scanner.hasNextLine()) {
            String[] words = scanner.nextLine().trim().split(" +");
            String command = words[0];
            if (command.equals("put") && words.length == 3) {
                try {
                    Student student = new Student(words[1], toNumber(words[2]));
                    System.out.println(room.put(student));
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (command.equals("take") && words.length == 2) {
                System.out.println(room.take(words[1]));
            } else if (command.equals("where") && words.length == 2) {
                System.out.println(room.where(words[1]));
            } else if (command.equals("status") && words.length == 1) {
                room.printStatus();
            } else if (command.equals("report") && words.length == 1) {
                room.printReport();
            } else if (command.equals("day") && words.length == 2) {
                runDay(words[1]);
            } else if (command.equals("exit")) {
                break;
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }

    private static int toNumber(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void runDay(String barcode) {
        if (!barcode.matches("[0-9]{6}")) {
            System.out.println("Error: a barcode must have 6 digits");
            return;
        }
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int i = 0; i < sizes.length; i++) {
            room.addLocker(sizes[i]);
        }
        for (int i = 0; i < 6; i++) {
            int digit = barcode.charAt(i) - '0';
            Student student = new Student("S" + (i + 1), (digit + 1) * 5);
            System.out.println(room.put(student));
        }
        System.out.println(room.take("S2"));
        System.out.println(room.take("S5"));
        System.out.println(room.put(new Student("S7", 40)));
        System.out.println(room.put(new Student("S8", 15)));
        room.printReport();
    }
}
