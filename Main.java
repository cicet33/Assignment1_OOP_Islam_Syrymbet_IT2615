import java.util.Scanner;

/**
 * Console program. Main only reads the input, creates the objects,
 * calls their methods and prints the results. All rules are in the classes.
 *
 * Input format:
 *   line 1: number of lockers n
 *   line 2: n locker sizes        -> the lockers are created and printed
 *   then commands, one per line:
 *     put NAME BAG      give a locker to the student
 *     take NAME         take the bag back
 *     where NAME        show the locker of the student
 *     status            print all lockers
 *     report            print lockers, empty space and totals
 *     day BARCODE       Task 4 for a 6-digit barcode (own lockers 10 20 20 30 50 80)
 */
public class Main{

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        LockerRoom room = readRoom(scanner);
        if (room == null){
            return;
        }
        System.out.println(room.status());

        while (scanner.hasNextLine()){
            String line = scanner.nextLine().trim();
            if (line.isEmpty()){
                continue;
            }
            String[] words = line.split("\\s+");
            String command = words[0];

            if (command.equals("put") && words.length == 3){
                putCommand(room, words[1], words[2]);
            } else if (command.equals("take") && words.length == 2){
                takeCommand(room, words[1]);
            } else if (command.equals("where") && words.length == 2){
                whereCommand(room, words[1]);
            } else if (command.equals("status") && words.length == 1){
                System.out.println(room.status());
            } else if (command.equals("report") && words.length == 1){
                System.out.println(room.report());
            } else if (command.equals("day") && words.length == 2){
                dayCommand(words[1]);
            } else if (command.equals("put") || command.equals("take")
                    || command.equals("where") || command.equals("status")
                    || command.equals("report") || command.equals("day")){
                System.out.println("Error: wrong format of the command " + command);
            } else {
                System.out.println("Error: unknown command " + command);
            }
        }
    }

    // Reads the number of lockers and their sizes. Returns null after an error:
    // without correct lockers there is nothing to work with.
    private static LockerRoom readRoom(Scanner scanner){
        if (!scanner.hasNextLine()){
            return null;
        }
        String first = scanner.nextLine().trim();
        int n;
        try {
            n = Integer.parseInt(first);
        } catch (NumberFormatException e){
            System.out.println("Error: the number of lockers must be a whole number");
            return null;
        }
        if (n < 1){
            System.out.println("Error: the number of lockers must be positive");
            return null;
        }
        if (!scanner.hasNextLine()){
            System.out.println("Error: the locker sizes are missing");
            return null;
        }
        String[] sizes = scanner.nextLine().trim().split("\\s+");
        if (sizes.length != n){
            System.out.println("Error: expected " + n + " locker sizes");
            return null;
        }

        LockerRoom room = new LockerRoom(n);
        for (int i = 0; i < n; i++){
            try {
                room.addLocker(Integer.parseInt(sizes[i]));
            } catch (NumberFormatException e){
                System.out.println("Error: a locker size must be a whole number");
                return null;
            } catch (IllegalArgumentException | IllegalStateException e){
                System.out.println("Error: " + e.getMessage());
                return null;
            }
        }
        return room;
    }

    // "put Aliya 15"
    private static void putCommand(LockerRoom room, String name, String bagText){
        int bag;
        try {
            bag = Integer.parseInt(bagText);
        } catch (NumberFormatException e){
            System.out.println("Error: a bag size must be a whole number");
            return;
        }
        try {
            Student student = new Student(name, bag);
            Locker locker = room.put(student);
            System.out.println(name + " -> locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l)");
        } catch (IllegalArgumentException | IllegalStateException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    // "take Aliya"
    private static void takeCommand(LockerRoom room, String name){
        try {
            Locker locker = room.take(name);
            System.out.println(name + " took the bag from locker " + locker.getNumber());
        } catch (IllegalStateException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    // "where Dias"
    private static void whereCommand(LockerRoom room, String name){
        try {
            Locker locker = room.getLockerOf(name);
            System.out.println(name + ": locker " + locker.getNumber());
        } catch (IllegalStateException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Task 4. Each digit d of the barcode is a bag of (d + 1) * 5 liters.
    private static void dayCommand(String barcode){
        if (barcode.length() != 6){
            System.out.println("Error: a barcode must have 6 digits");
            return;
        }
        int[] bags = new int[6];
        for (int i = 0; i < 6; i++){
            char c = barcode.charAt(i);
            if (c < '0' || c > '9'){
                System.out.println("Error: a barcode must have only digits");
                return;
            }
            bags[i] = (c - '0' + 1) * 5;
        }

        // Empty lockers from Task 1: 10 20 20 30 50 80.
        LockerRoom day = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int i = 0; i < sizes.length; i++){
            day.addLocker(sizes[i]);
        }

        // 1. S1..S6 put their bags in this order.
        for (int i = 0; i < 6; i++){
            putCommand(day, "S" + (i + 1), String.valueOf(bags[i]));
        }
        // 2. S2 and S5 take their bags.
        takeCommand(day, "S2");
        takeCommand(day, "S5");
        // 3. S7 puts 40 l, S8 puts 15 l.
        putCommand(day, "S7", "40");
        putCommand(day, "S8", "15");
        // 4. The report.
        System.out.println(day.report());
    }
}
