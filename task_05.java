/*17. Create a code that stores the first 10 prime numbers in an array. Then using arithmetic, in a loop of 
your choice, calculate the square and the cube of each prime number and display appropriately. 
Show code and output here. */

public class task_17{
    public static void main( String [] arg )
    {
        int[] myarr = new int[10];
        int counter = 0;
        int p = 0;

        for (int i = 2; counter != 10; i++) {
            boolean isPrime = true;
            for (int j = 2; j < i; j++)
             {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                myarr[p] = i;
                p++;
                counter++;
            }
        }
        System.out.println("The First 10 Prime Numbers are: ");
        for (int i = 0; i < myarr.length; i++) {
            System.out.print(myarr[i] + " ") ;
        }
        System.out.println();
        System.out.println();

    for(int i=0;i<10;i++)
    {
        
        System.out.println("Number " + myarr[i] + " : ");
        System.out.println("Square of the number " + myarr[i] + " is " + (myarr[i]*myarr[i]));
        System.out.println("Cube of the number " + myarr[i] + " is " + (myarr[i]*myarr[i]*myarr[i]));
        System.out.println("--------------------------------");
        System.out.println();
    }
}
}
