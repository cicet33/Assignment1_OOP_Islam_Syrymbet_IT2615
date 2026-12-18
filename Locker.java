/**
 * One locker. It knows its number, its size and who keeps a bag in it.
 * owner == null means that the locker is free.
 */
public class Locker{

    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 100;

    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size){
        if (number < 1){
            throw new IllegalArgumentException("a locker number must be positive");
        }
        if (size < MIN_SIZE || size > MAX_SIZE){
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree(){
        return owner == null;
    }

    // Puts the student's bag into this locker.
    // The locker itself refuses a null student, an occupied locker
    // and a bag that is bigger than the locker.
    public void put(Student student){
        if (student == null){
            throw new IllegalArgumentException("a student is required");
        }
        if (!isFree()){
            throw new IllegalStateException("locker " + number + " is occupied");
        }
        if (student.getBagSize() > size){
            throw new IllegalArgumentException("the bag does not fit into locker " + number);
        }
        owner = student;
    }

    // Empties the locker. Taking from a free locker is harmless.
    public void take(){
        owner = null;
    }

    // Free liters: the whole locker if it is free, otherwise what the bag leaves.
    public int getEmptySpace(){
        return isFree() ? size : size - owner.getBagSize();
    }

    public int getNumber(){
        return number;
    }

    public int getSize(){
        return size;
    }

    public Student getOwner(){
        return owner;
    }

    // Short line, used by "status":
    // "Locker 4 (30 l): Dias, bag 25 l"  or  "Locker 1 (10 l): free"
    public String toString(){
        String line = "Locker " + number + " (" + size + " l): ";
        if (isFree()){
            return line + "free";
        }
        return line + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    // Long line, used by "report": the same, plus the empty space of an occupied locker.
    public String toReportLine(){
        if (isFree()){
            return toString();
        }
        return toString() + ", empty " + getEmptySpace() + " l";
    }
}
