public class task_10 {
    public static void main(String []arg)
    {
        double [] myList = {1.5,6.7,3.4,7.1,2.1,5.3};

        //Printing all the Array Elements
        System.out.println("The Elements of Array are: ");
        for(int i=0 ; i< myList.length ; i++)
        {
            System.out.print(myList[i] + " ");
        }
        System.out.println();

        //Finding Sum of all Array Elements
        double sum=0;
        for(int i=0 ; i< myList.length ; i++)
        {
            sum+=myList[i];
        }
        System.out.print("The Sum of Elements of Array is: " + sum);
        System.out.println();

        //Finding Largest Element of Array
        double Max=myList[0];
        for(int i=0 ; i < myList.length ; i++)
        {
            if(myList[i]>Max)
            {
                Max=myList[i];
            }
        }
        System.out.println("The Maximum Element of Array is: " + Max);
    
    }
}
