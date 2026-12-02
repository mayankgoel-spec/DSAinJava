package org.example;
import java.util.Scanner ;
import java.util.ArrayList ;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter target value :") ;
        int target = scanner.nextInt();
        System.out.print("Enter value of n :") ;
        int n = scanner.nextInt();
        System.out.print("Enter elements: ");


        ArrayList<Integer> arrayList =  new ArrayList<>() ;
        for (int i =0;i<n;i++)
        {
            arrayList.add(scanner.nextInt());


        }
        LinearSearch ls = new LinearSearch() ;
        ls.findTargetUsingLS(arrayList, target);





    }
}
