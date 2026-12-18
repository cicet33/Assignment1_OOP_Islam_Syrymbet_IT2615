public class Student{

    private String name;
    private int bagSize;
    private boolean owning = false;
    
    public Student(String name, int bagSize){
	this.name = name;
	this.bagSize = bagSize;
    }

    public void setBagSize(int size){
	bagSize = size;
    }

    public String getName(){
	return name;
    }
    public int getBagSize(){
	return bagSize;
    }

    public boolean isOwning(){
	return owning;
    }

    public void setOwning(){
	owning = true;
    }
    
}
