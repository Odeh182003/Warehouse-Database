package application;

public class Maneger {
	 private  int id;
     private  String name;
     private  Department department;  // Reference to the related Department
public Maneger() {
	
}
     public Maneger(int id, String name, Department department) {
         this.id = id;
         this.name = name;
         this.department = department;
     }

     public int getId() {
         return id;
     }
     public void setId(int id) {
    	 this.id=id;
     }
     public String getName() {
         return name;
     }
     public void setName(String name) {
    	 this.name=name;
     }
     public Department getDepartment() {
         return department;
     }

     @Override
     public String toString() {
         return  id + "";
     }
 
}
