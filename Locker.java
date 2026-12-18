public class Locker{
    private int number;
    private int size;
    private Student owner;
    
    public Locker(int number, int size){
	if (number < 1) {
	    throw new IllegalArgumentException("number must be positive");
	}
	if (size < 1 || size > 100){
	    throw new IllegalArgumentException("locker size must be 1..100");
	}
	
	this.number = number;
	this.size = size;
    }

    public boolean isFree(){
	return this.owner == null;
    }

    public void put(Student student){
	this.owner = student;
	student.setOwning();
    }
    public void take(){
	this.owner = null;
    }

    public int getEmptySpace(){
	return isFree() ? size : size - owner.getBagSize();
    }

    public int getNumber(){
	return this.number;
    }

    public int getSize(){
	return this.size;
    }
}
