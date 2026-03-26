
public class Test10 {
   public static void main(String args[]){       
    Animal2 a1,a2,a3,a4;
    a1 = new Dog2();
     a2 = new Mammal2();
    a3 = new Reptile2();
      a4 = new Animal2();
 	   
      System.out.println(a1 instanceof Animal2);
      System.out.println(a1 instanceof Mammal2);
      System.out.println(a1 instanceof Reptile2);
      System.out.println(a1 instanceof Dog2);
      System.out.println(a2 instanceof Animal2);
      System.out.println(a2 instanceof Dog2);
      System.out.println(a2 instanceof Reptile2);
      System.out.println(a2 instanceof Mammal2);
      System.out.println(a3 instanceof Mammal2);
      System.out.println(a3 instanceof Animal2);
      System.out.println(a3 instanceof Dog2);
      System.out.println(a3 instanceof Reptile2);
      System.out.println(a4 instanceof Mammal2);
      System.out.println(a4 instanceof Dog2);
      System.out.println(a4 instanceof Animal2);
      System.out.println(a4 instanceof Reptile2);
   } 
} 




