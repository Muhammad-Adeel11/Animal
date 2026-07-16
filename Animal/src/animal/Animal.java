
package animal;

public class Animal {
public String Name;
public int id;
    public Animal(String Name, int id) {
        this.Name = Name;
        this.id = id;
    }
    public String getName() {
        return Name;
    }
    public void setName(String Name) {
        System.out.println("Set the name in super class:");
        this.Name = Name;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
         System.out.println("Set id in super class: ");
        this.id = id;
    }
    
    class Dog extends Animal{
       public int Id;
        public Dog(int Id, String Name, int id) {
            super(Name, id);
            this.Id = Id;
        }
       
        public int getI() {
            return Id;
        }

     
        public void setI(int Id) {
            this.Id = Id;
        }
    }

    public static void main(String[] args) {
        // TODO code application logic here
        Animal A = new Animal ("Awais", 007);
        
        System.out.println(A.getName());
        System.out.println(A.getId());
       
      //  Dog  D= new Dog();
    }
}
