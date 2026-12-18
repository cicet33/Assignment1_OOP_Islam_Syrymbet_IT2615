public class LockerRoom{
    private Locker[] lockers;
    private int count;
    
    public LockerRoom(int capacity){
	if (capacity < 1){
	    throw new IllegalArgumentException("capacity must be positive");
	}
	lockers = new Locker[capacity];
	this.count = 0;
    }

    public void addLocker(int size){
	if (count > lockers.length){
	    throw new IllegalArgumentException("locker room is full");
	}
	
	lockers[count] = new Locker(count + 1, size);
	count++;
    }

    public void put(Student student){
	for (int i = 0; i < count; i++){
	    if (lockers[i].isFree()){
		if (student.isOwning == false){
		    lockers[i].put(student);
		}
	    }
	}
    }
    
}
