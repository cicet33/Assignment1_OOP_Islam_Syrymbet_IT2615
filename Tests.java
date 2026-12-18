import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

/**
 * Task 5. A separate test class without any library.
 * Every test feeds an input to Main, takes what Main printed and compares it
 * with the expected text. Run:  javac *.java  and then  java Tests
 */
public class Tests{

    private static final String LOCKERS = "6\n10 20 20 30 50 80\n";
    private static int number = 0;
    private static int passed = 0;

    public static void main(String[] args){
        // ----- normal cases -----
        test("normal: smallest fitting locker",
             LOCKERS + "put Aliya 15",
             "Aliya -> locker 2 (20 l)");
        test("normal: equal sizes, smaller number first",
             LOCKERS + "put Aliya 15\nput Dias 15",
             "Aliya -> locker 2 (20 l)\nDias -> locker 3 (20 l)");
        test("normal: freed locker is used again",
             LOCKERS + "put Aliya 15\ntake Aliya\nput Dias 15",
             "Aliya -> locker 2 (20 l)\nAliya took the bag from locker 2\nDias -> locker 2 (20 l)");
        test("normal: where finds the locker",
             LOCKERS + "put Dias 25\nwhere Dias",
             "Dias -> locker 4 (30 l)\nDias: locker 4");
        test("normal: report from the assignment (Task 3)",
             LOCKERS + "put Aliya 15\nput Dias 25\nput Erlan 18\nreport",
             "Aliya -> locker 2 (20 l)\nDias -> locker 4 (30 l)\nErlan -> locker 3 (20 l)\n"
             + "Locker 1 (10 l): free\n"
             + "Locker 2 (20 l): Aliya, bag 15 l, empty 5 l\n"
             + "Locker 3 (20 l): Erlan, bag 18 l, empty 2 l\n"
             + "Locker 4 (30 l): Dias, bag 25 l, empty 5 l\n"
             + "Locker 5 (50 l): free\n"
             + "Locker 6 (80 l): free\n"
             + "Occupied lockers: 3 of 6\n"
             + "Free volume: 140 l\n"
             + "Occupied volume: 70 l (bags 58 l, empty 12 l)");
        test("normal: Task 4, barcode 230789",
             LOCKERS + "day 230789",
             "S1 -> locker 2 (20 l)\nS2 -> locker 3 (20 l)\nS3 -> locker 1 (10 l)\n"
             + "S4 -> locker 5 (50 l)\nS5 -> locker 6 (80 l)\nError: no free locker for S6\n"
             + "S2 took the bag from locker 3\nS5 took the bag from locker 6\n"
             + "S7 -> locker 6 (80 l)\nS8 -> locker 3 (20 l)\n"
             + "Locker 1 (10 l): S3, bag 5 l, empty 5 l\n"
             + "Locker 2 (20 l): S1, bag 15 l, empty 5 l\n"
             + "Locker 3 (20 l): S8, bag 15 l, empty 5 l\n"
             + "Locker 4 (30 l): free\n"
             + "Locker 5 (50 l): S4, bag 40 l, empty 10 l\n"
             + "Locker 6 (80 l): S7, bag 40 l, empty 40 l\n"
             + "Occupied lockers: 5 of 6\n"
             + "Free volume: 30 l\n"
             + "Occupied volume: 180 l (bags 115 l, empty 65 l)");

        // ----- edge cases -----
        test("edge: bag fills the locker exactly",
             LOCKERS + "put Aliya 20",
             "Aliya -> locker 2 (20 l)");
        test("edge: bag 1 l and bag 100 l are valid, 100 l has no locker",
             LOCKERS + "put Aliya 1\nput Dias 100",
             "Aliya -> locker 1 (10 l)\nError: no free locker for Dias");
        test("edge: smallest and biggest possible locker (1 and 100 l)",
             "2\n1 100\nput Aliya 1\nput Dias 100",
             "Aliya -> locker 1 (1 l)\nDias -> locker 2 (100 l)");
        test("edge: the bag is one liter bigger than the locker",
             "1\n20\nput Aliya 21",
             "Error: no free locker for Aliya");
        test("edge: a refused student keeps no locker",
             "1\n10\nput Aliya 50\nwhere Aliya",
             "Error: no free locker for Aliya\nError: Aliya has no locker");
        test("edge: a student with a bigger locker free can not take a second one",
             LOCKERS + "put Aliya 5\nput Aliya 70",
             "Aliya -> locker 1 (10 l)\nError: Aliya already has a locker");

        // ----- wrong input (must print Error and continue) -----
        test("wrong: bag 0, 101 and negative",
             LOCKERS + "put A 0\nput B 101\nput C -5\nput D 15",
             "Error: a bag must have 1-100 l\nError: a bag must have 1-100 l\n"
             + "Error: a bag must have 1-100 l\nD -> locker 2 (20 l)");
        test("wrong: take and where for a student without locker",
             LOCKERS + "take Bob\nwhere Bob",
             "Error: Bob has no locker\nError: Bob has no locker");
        test("wrong: bag size is not a number, program continues",
             LOCKERS + "put Aliya abc\nput Aliya 15",
             "Error: a bag size must be a whole number\nAliya -> locker 2 (20 l)");
        test("wrong: very long number, no crash",
             LOCKERS + "put Aliya 99999999999999\nstatus",
             "Error: a bag size must be a whole number\n"
             + "Locker 1 (10 l): free\nLocker 2 (20 l): free\nLocker 3 (20 l): free\n"
             + "Locker 4 (30 l): free\nLocker 5 (50 l): free\nLocker 6 (80 l): free");
        test("wrong: missing argument and unknown command",
             LOCKERS + "put Aliya\ntake\nhello",
             "Error: wrong format of the command put\nError: wrong format of the command take\n"
             + "Error: unknown command hello");
        test("wrong: take the same student twice",
             LOCKERS + "put Aliya 15\ntake Aliya\ntake Aliya",
             "Aliya -> locker 2 (20 l)\nAliya took the bag from locker 2\nError: Aliya has no locker");
        test("wrong: locker size 0 in the input (Task 1)",
             "3\n10 0 30",
             "Error: a locker size must be 1-100");
        test("wrong: locker size 101 in the input",
             "2\n10 101",
             "Error: a locker size must be 1-100");
        test("wrong: barcode with 5 digits and with a letter",
             LOCKERS + "day 23078\nday 23a789",
             "Error: a barcode must have 6 digits\nError: a barcode must have only digits");

        // ----- the question of Task 3 (departures) -----
        test("question: best fit refuses C after A leaves (see the report)",
             "2\n10 20\nput A 5\nput B 8\ntake A\nput C 15",
             "A -> locker 1 (10 l)\nB -> locker 2 (20 l)\nA took the bag from locker 1\n"
             + "Error: no free locker for C");

        // ----- classes directly (not through Main) -----
        testThrows("class: new Locker(1, 0) is rejected", new Runnable(){
            public void run(){ new Locker(1, 0); }
        });
        testThrows("class: new Student(\"A\", 101) is rejected", new Runnable(){
            public void run(){ new Student("A", 101); }
        });
        testThrows("class: setBagSize(0) is rejected", new Runnable(){
            public void run(){ new Student("A", 5).setBagSize(0); }
        });
        testThrows("class: a locker room can not get more lockers than its capacity", new Runnable(){
            public void run(){
                LockerRoom room = new LockerRoom(1);
                room.addLocker(10);
                room.addLocker(20);
            }
        });
        testThrows("class: a bag does not fit into a small locker (Locker.put)", new Runnable(){
            public void run(){ new Locker(1, 10).put(new Student("A", 11)); }
        });

        System.out.println();
        System.out.println(passed + " of " + number + " tests passed");
    }

    // Runs Main with the input and compares its output with the expected text.
    // The first lines of the output are the lockers printed after the start;
    // they are cut off, because every test is about the commands after them.
    private static void test(String name, String input, String expected){
        String output = runMain(input + "\n");
        int lockersCount = Integer.parseInt(input.split("\n")[0].trim());
        String actual = cutFirstLines(output, lockersCount);
        // the Task 1 tests have no commands: compare the whole output
        if (input.split("\n").length <= 2){
            actual = output.trim();
            if (!actual.startsWith("Error")){
                actual = cutFirstLines(output, 0);
            }
        }
        report(name, input, expected, actual.trim().equals(expected.trim()), actual);
    }

    private static void testThrows(String name, Runnable code){
        boolean thrown = false;
        try {
            code.run();
        } catch (IllegalArgumentException e){
            thrown = true;
        } catch (IllegalStateException e){
            thrown = true;
        }
        report(name, "(direct call)", "an exception", thrown,
               thrown ? "an exception" : "no exception");
    }

    private static void report(String name, String input, String expected,
                               boolean ok, String actual){
        number++;
        if (ok){
            passed++;
        }
        System.out.println("#" + number + " " + name + "  ->  " + (ok ? "PASS" : "FAIL"));
        if (!ok){
            System.out.println("   input:    " + input.replace("\n", " | "));
            System.out.println("   expected: " + expected.replace("\n", " | "));
            System.out.println("   actual:   " + actual.replace("\n", " | "));
        }
    }

    private static String cutFirstLines(String text, int lines){
        String[] parts = text.split("\n");
        String result = "";
        for (int i = lines; i < parts.length; i++){
            result += parts[i] + "\n";
        }
        return result;
    }

    private static String runMain(String input){
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            System.setOut(new PrintStream(buffer));
            Main.main(new String[0]);
        } catch (RuntimeException e){
            buffer.write(0);   // a crash makes the test fail
            System.setOut(oldOut);
            System.out.println("CRASH: " + e);
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
        return buffer.toString();
    }
}
