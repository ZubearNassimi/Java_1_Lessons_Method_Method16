package Lessons.Method;

public class Method16
{
    public static void main (String[]args)
    {
        int myArray[] = new int [5];

        myArray[0] = 10;
        myArray[1] = 20;
        myArray[2] = 30;
        myArray[3] = 40;
        myArray[4] = 50;

        System.out.println("\nPrinting integer array before passing to a function");
        for (int i = 0; i < myArray.length; i++)
            System.out.println(" Index " + i + " of the array have value = " + myArray[i]);

        modified(myArray);

        System.out.println("\nPrinting integer array after passing to the function");
        for (int i = 0; i < myArray.length; i++)
            System.out.println(" Index " + i + " of the array have value = " + myArray[i]);
    }

    static void modified(int junk[])
    {
        for(int i=0; i<junk.length; i++)
            junk[i] = 100;
    }
}
// It does not matter what the data type is inside and array
// whether its integer, double or String when you passed it to a method
// It will always pass by reference.
