/**
 * A student who comes to the gym with one bag.
 * The class only stores the data and checks that it is valid.
 * Which locker the student gets is decided by LockerRoom.
 */
public class Student{

    private static final int MIN_BAG = 1;
    private static final int MAX_BAG = 100;

    private String name;
    private int bagSize;

    public Student(String name, int bagSize){
        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("a student must have a name");
        }
        checkBagSize(bagSize);
        this.name = name;
        this.bagSize = bagSize;
    }

    public void setBagSize(int size){
        checkBagSize(size);
        this.bagSize = size;
    }

    public String getName(){
        return name;
    }

    public int getBagSize(){
        return bagSize;
    }

    // One place for the check, so the constructor and the setter
    // can not disagree about what a valid bag is.
    private static void checkBagSize(int size){
        if (size < MIN_BAG || size > MAX_BAG){
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }
    }
}
