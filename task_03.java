//Calculating the Length of String input by User

import java.util.Scanner;

public class task_8 {
    public static void main(String []arg)
    {
        Scanner scn= new Scanner(System.in);
        
        System.out.println("Enter a String : ");
        String mystring = scn.nextLine();

    //  String mystring = "Hello World";

        int length = mystring.length();
        System.out.println();
        System.out.println("The String is : \"" + mystring + "\"");
        System.out.println("The Length of the String is : " + length);

        scn.close();
    }
}
