/**
 * All lockers of the gym. The rules of the assignment live here:
 *   rule 2: a student gets the smallest free locker that fits the bag,
 *           on equal sizes the smaller number wins, no locker means refusal;
 *   rule 3: one student can have only one locker at a time.
 */
public class LockerRoom{

    private Locker[] lockers;
    private int count;   // how many lockers are already added

    public LockerRoom(int capacity){
        if (capacity < 1){
            throw new IllegalArgumentException("the capacity must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    // Adds a locker with the next number (1, 2, 3, ...).
    // If the size is wrong, the Locker constructor throws and count stays the same.
    public void addLocker(int size){
        if (count >= lockers.length){
            throw new IllegalStateException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    // Gives the student a locker and returns it.
    public Locker put(Student student){
        if (student == null){
            throw new IllegalArgumentException("a student is required");
        }
        if (search(student.getName()) != null){
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = findBestLocker(student);
        if (best == null){
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    // Takes the bag of the student back and returns the locker that became free.
    public Locker take(String name){
        Locker locker = getLockerOf(name);
        locker.take();
        return locker;
    }

    // The locker of the student. Throws if the student has no locker.
    public Locker getLockerOf(String name){
        Locker locker = search(name);
        if (locker == null){
            throw new IllegalStateException(name + " has no locker");
        }
        return locker;
    }

    // All lockers, one per line (used by "status").
    public String status(){
        String text = "";
        for (int i = 0; i < count; i++){
            text += lockers[i].toString();
            if (i < count - 1){
                text += "\n";
            }
        }
        return text;
    }

    // All lockers with empty space and the totals (used by "report").
    public String report(){
        String text = "";
        for (int i = 0; i < count; i++){
            text += lockers[i].toReportLine() + "\n";
        }
        int bags = getBagsVolume();
        int occupied = getOccupiedVolume();
        text += "Occupied lockers: " + getOccupiedCount() + " of " + count + "\n";
        text += "Free volume: " + getFreeVolume() + " l\n";
        text += "Occupied volume: " + occupied + " l (bags " + bags
                + " l, empty " + (occupied - bags) + " l)";
        return text;
    }

    public int getCount(){
        return count;
    }

    public int getOccupiedCount(){
        int result = 0;
        for (int i = 0; i < count; i++){
            if (!lockers[i].isFree()){
                result++;
            }
        }
        return result;
    }

    // Total size of the free lockers.
    public int getFreeVolume(){
        int result = 0;
        for (int i = 0; i < count; i++){
            if (lockers[i].isFree()){
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    // Total size of the occupied lockers (the bag plus the empty space).
    public int getOccupiedVolume(){
        int result = 0;
        for (int i = 0; i < count; i++){
            if (!lockers[i].isFree()){
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    // Total size of the bags that are in the lockers now.
    public int getBagsVolume(){
        int result = 0;
        for (int i = 0; i < count; i++){
            if (!lockers[i].isFree()){
                result += lockers[i].getOwner().getBagSize();
            }
        }
        return result;
    }

    // Rule 2. We go through the lockers in the order of their numbers
    // and replace the best one only if we meet a STRICTLY smaller locker.
    // So on equal sizes the first one, i.e. the smaller number, stays.
    private Locker findBestLocker(Student student){
        Locker best = null;
        for (int i = 0; i < count; i++){
            Locker locker = lockers[i];
            boolean fits = locker.isFree() && locker.getSize() >= student.getBagSize();
            if (fits && (best == null || locker.getSize() < best.getSize())){
                best = locker;
            }
        }
        return best;
    }

    // The locker where this name keeps a bag, or null.
    private Locker search(String name){
        for (int i = 0; i < count; i++){
            Locker locker = lockers[i];
            if (!locker.isFree() && locker.getOwner().getName().equals(name)){
                return locker;
            }
        }
        return null;
    }
}
