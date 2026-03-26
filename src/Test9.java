
public class Test9 {
   public static void main(String args[]){ 
      Animal1 a = new Animal1();
      Mammal1 m = new Mammal1();
      Reptile1 r = new Reptile1();
      Dog1 d = new Dog1();
 
      System.out.println(m instanceof Animal1);
      System.out.println(d instanceof Mammal1);
      System.out.println(d instanceof Animal1);
      System.out.println(m instanceof Dog1);
      System.out.println(a instanceof Dog1);
      System.out.println(a instanceof Mammal1);

      System.out.println(r instanceof Animal1);
      System.out.println(r instanceof Reptile1);

   } 
}




