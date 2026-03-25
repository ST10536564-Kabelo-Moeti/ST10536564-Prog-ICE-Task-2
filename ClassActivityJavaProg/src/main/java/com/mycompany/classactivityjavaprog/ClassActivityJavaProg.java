package com.mycompany.classactivityjavaprog;
import java.util.Scanner;
public class ClassActivityJavaProg {

    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        char initial;
        int age;
        
        System.out.println("Enter your initial: ");
        initial = scan.next().charAt(0);
        System.out.println("Enter your age: ");
        age = scan.nextInt();
        System.out.println( Method2(initial, age));
        
    }
    
    static String Method2(char initial, int age)/* IS this supossed to return
            anything yes = write string no = don't (allows to create funtion header)
            
            should we give it anything for it to do it job, yes because it will
            need an initial and age ( creates space that hold an initial and an age)
            
            what is the function supposed to do? it is supposed to combine initaial
            & age into a string
            */
    {
       String Bonded;
       Bonded = initial + "" + age;//forces everything to be a String
       return Bonded;
    
    }
}
