import java.util.ArrayList;

public class ArrayVsArrayListDemo
{
    public static void main(String[] args)
    {
        // ARRAY EXAMPLE
        String[] arrayNames = new String[3];

        arrayNames[0] = "Karon";
        arrayNames[1] = "Andre";
        arrayNames[2] = "Robert";

        System.out.println("Array example:");

        for (int i = 0; i < arrayNames.length; i++)
        {
            System.out.println(arrayNames[i]);
        }

        System.out.println();

        // ARRAYLIST EXAMPLE
        ArrayList<String> arrayListNames = new ArrayList<String>();

        arrayListNames.add("Karon");
        arrayListNames.add("Andre");
        arrayListNames.add("Robert");

        arrayListNames.add("Calvin");

        arrayListNames.remove("Andre");

        System.out.println("ArrayList example:");

        for (int i = 0; i < arrayListNames.size(); i++)
        {
            System.out.println(arrayListNames.get(i));
        }

        System.out.println();

        System.out.println("Array length: " + arrayNames.length);
        System.out.println("ArrayList size: " + arrayListNames.size());
    }
}