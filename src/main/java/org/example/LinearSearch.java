package org.example;
import java.util.ArrayList ;
public class LinearSearch {


    public void findTargetUsingLS(ArrayList<Integer> arrayList, int target)
    {
        boolean found = false  ;
        for (int arg : arrayList) {
            if (arg == target) {
                found = true;
                break;

            }

        }
        if(found)
        {
            System.out.println("Element has been found") ;
        }
        else
        {
            System.out.println("Element has not been found");
        }
    }
}
