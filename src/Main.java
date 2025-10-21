import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println();

        Scanner sc = new Scanner(System.in);

        //1-Write a Java program that accept three numbers from the user and print the largest number .

        System.out.println("Enter three numbers to print largest number of them\nFirst number:");
        int first1 = sc.nextInt();
        System.out.println("Second number: ");
        int second1 = sc.nextInt();
        System.out.println("Third number: ");
        int third1 = sc.nextInt();
        System.out.println("Largest number is: ");

        if(first1 >= second1 && first1 >= third1){
            System.out.println(first1);
        }else if(second1 >= first1 && second1 >= third1){
            System.out.println(second1);
        }else {
            System.out.println(third1);
        }

        System.out.println();
        //2-Write a Java program that accept a String and a number from the user,then print the character in the given index .

        System.out.println("Enter a string then a number to get the Character of index of that string");
        System.out.println("String: ");
        sc.nextLine();
        String word14 = sc.nextLine();

        System.out.println("Index: ");
        int first2 = sc.nextInt();

        System.out.println("Character at index:("+first2+") is: "+word14.charAt(first2));


        System.out.println();
        //3-Write a program to enter the numbers till the user wants and at the end it should display the sum entered .

        System.out.println("Enter numbers to get their sum, press q to stop");
        int sum = 0;
        while (sc.hasNextInt()){
            sum += sc.nextInt();
        }

        System.out.println("Sum is: " + sum);


        System.out.println();
        //4-Write a Java program to find positive and negative numbers of a given array:

        int[] number = {10, -21 , 30, 31, -25};

        for (int n : number){
            if(n > 0){
                System.out.println(n + " Is Positive number");
            }else{
                System.out.println(n + " Is Negative number");
            }
        }
        System.out.println();

        //5-“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”

        ArrayList<String> names = new ArrayList<>();
        names.add("Tuwaiq");
        names.add("Bootcamp");
        names.add("Student");
        names.add("JAVA");

        int indexOfShortest = 0;
        for (int i = 0; i < names.size(); i++){
            if(names.get(i).length() > indexOfShortest){
                indexOfShortest = i;
            }
        }
        System.out.println(names.get(indexOfShortest));



    }
}