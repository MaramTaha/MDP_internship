import java.util.Scanner;

public class FirstProject {
static Scanner scn = new Scanner(System.in);
//#region Methods
public static void problem_1(){
    System.out.println("problem_1");
    System.out.println("Enter your name: ");
    String name = scn.nextLine();
    greet(name);
    System.out.println("----------------------------------------------------");
}
public static void greet(String name){
System.out.println("Hello, " + name + "!");
}

public static void problem_2(){
 System.out.println("problem_2");
    System.out.println("Enter two numbers: ");
    int num1 = scn.nextInt();
    int num2 = scn.nextInt();
    System.out.println("Sum = "+ add(num1,num2));
    System.out.println("----------------------------------------------------");

}
public static int add(int num1,int num2){
    return num1 + num2;
}

public static void problem_3(){
System.out.println("problem_3");
    System.out.println("Enter a number: ");
    int num = scn.nextInt();
    if ( isPositive(num) ){
        System.out.println("The number is positive.");
    } else {
        System.out.println("The number is Negative.");
    }
    System.out.println("----------------------------------------------------");
}
public static boolean isPositive(int num){
if ( num > 0 ){
        return true;
    } else {
        return false;
    }
}

public static void problem_4 (){
    System.out.println("problem_4");
    int[] arr = new int[3] ;
    System.out.println("Enter 3 numbers");
    System.out.println("The Greater number is " +findMax (arr));
    System.out.println("----------------------------------------------------");
}
public static int findMax(int[] arr){
        int ans = -1000000;
 
for (int i =0 ;i<3 ;i++){
     arr[i]= scn.nextInt();
     if ( arr[i]> ans ){
        ans = arr[i];
     }
    }
    return ans;
}

public static void problem_5(){
    System.out.println("problem_5");
    printHelloWorld();
    System.out.println("----------------------------------------------------");
}
public static void printHelloWorld(){
    System.out.println("Hello World !" );

}

public static void problem_6(){
    System.out.println("problem_6");
    System.out.println("Enter a word: ");
    String word =scn.next();
    System.out.println("The first character is: " + getInitial(word));
    System.out.println("----------------------------------------------------");

}
public static char getInitial(String word){
    return word.charAt(0);
}

public static void problem_7(){
    System.out.println("problem_7");
    System.out.println("Enter a number: ");
    int num = scn.nextInt();
    String ans = (isEven(num)) ? "The number is even." : "The number is odd.";
    System.out.println(ans);
    System.out.println("----------------------------------------------------");

}
public static boolean isEven(int num){
if ( num %2 ==0 ){
        return true;
    } else {
        return false;
    }
}

public static void problem_8(){
    System.out.println("problem_8");
    System.out.println("Enter two strings: ");
    String str1 = scn.nextLine();
    String str2 = scn.nextLine();
    concatStrings(str1,str2);
    System.out.println("----------------------------------------------------");

}
public static void concatStrings(String str1, String str2){
    System.out.println(str1 + str2);
}

public static void problem_9(){
    System.out.println("problem_9");
    System.out.println("Enter array of 5 numbers: ");
    int[] arr = new int[5];
    for (int i = 0; i < arr.length; i++) {
        arr[i] = scn.nextInt();
    }
    int sum = sumArray(arr);
    System.out.println("The sum of the array is: " + sum);
    
    System.out.println("----------------------------------------------------");

}
public static int sumArray(int [] arr){
    int sum = 0;
    for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
    }
    return sum;
}

public static void problem_10(){
    System.out.println("problem_10");
    System.out.println("Enter a number: ");
    int n = scn.nextInt();
    printSqured(n);
    System.out.println("----------------------------------------------------");

}
public static void printSqured(int n ){
for ( int i = 1; i <= n; i++) {
        System.out.println(i * i);
    }
    
}
//#endregion 

//#region Loops
public static void problem_11(){
    System.out.println("problem_11");
    System.out.println("Enter numbers to calculate their sum *(enter a negative number to stop): ");
    int sum = 0;
        while ( true){
           int n =  scn.nextInt();
           if ( n < 0){
            break;
           }
           sum +=n;
        }
        System.out.println(sum);
        System.out.println("----------------------------------------------------");
    
}
public static void problem_12(){
    System.out.println("problem_12");
    System.out.println("The prime numbers between 1 and 100 are: ");
    
    for(int j =0 ; j<100;j++){
      boolean  isPrime = true;
            for ( int i =2; i <= Math.sqrt(j); i++){
                if ( j %i == 0){
                    isPrime = false;
                    break;
                }
                    

            }
            if ( isPrime == true ){
        System.out.println(j);
            }
            }
        System.out.println("----------------------------------------------------");
}
public static void problem_13(){
    System.out.println("problem_13");
    System.out.println("Enter num 1: ");
    int num1 = scn.nextInt();
    System.out.println("Enter num 2: ");
    int num2 = scn.nextInt();
    System.out.println("Enter opretor: ");
    char operator = scn.next().charAt(0);
    float result = 0;
    switch (operator) {
        case '+':
            result = num1 + num2;
            break;
        case '-':
            result = num1 - num2;
            break;
        case '*':
            result = num1 * num2;
            break;
        case '/':
            result = num1 / num2;
            break;
        default:
            System.out.println("Invalid input");
            return;
    }
    System.out.println("Ans: " + result);
    System.out.println("----------------------------------------------------");
}
public static void problem_14(){
    System.out.println("problem_14");
    System.out.println("Enter String");
    String s = scn.next();
    int sum =0;
    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (c == 'a' || c == 'e' || c == 'o' || c == 'i' || c == 'u'){
            sum ++;
        }
    }
    System.out.println("Number of vowels in the String =  "+sum);
    System.out.println("----------------------------------------------------");
}
public static void problem_15 (){
    System.out.println("problem_15");
    System.out.println("Enter String");
    String s = scn.next();
    String newS ="";
for (int i = s.length()-1; i >=0; i--) {
        newS+=s.charAt(i);
}
System.out.println("Reversed String : "+ newS);
System.out.println("----------------------------------------------------");
}
public static void problem_16(){
    System.out.println("problem_16");
    System.out.println( "Enter a number :");
    int num = scn.nextInt();
    int sum =0;
    for (int i = 0 ;i< num;i++){
        if ( i %2 !=0){
            sum += i;
        }
    }
    System.out.println("Sum of ODD numbers = "+ sum);
    System.out.println("----------------------------------------------------");
}
public static void problem_17(){
    System.out.println("problem_17");
    boolean cont = true;
    
    do { 
        System.out.println("Enter two numbers to calculate their sum ");
        int num1 = scn.nextInt();
        int num2 = scn.nextInt();
        int sum = num1+num2;
        System.out.println("Sum = "+sum);
        System.out.println( "Do you wish to perform another operation ?");
        String ans = scn.next();
        if (ans.equalsIgnoreCase("NO")){
            cont =false;
        }
    } while (cont);
    System.out.println("----------------------------------------------------");
}
public static void problem_18(){
    System.out.println("problem_18");
    System.out.println("Enter number ");
    int n = scn.nextInt();
    for(int i =1 ;i<=10;i++){
        System.out.println(n + "x"+i +"="+ i*n);
    }
    System.out.println("----------------------------------------------------");
}
//#endregion


public static void main(String[] args) {
        problem_1();
        problem_2();
        problem_3();
        problem_4();
        problem_5();
        problem_6();
        problem_7();
        problem_8();
        problem_9();
        problem_10();
        problem_11();
        problem_12();
        problem_13();
        problem_14();
        problem_15();
        problem_16();
        problem_17();
        problem_18();

    }
}