import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
     DataFetcher dataFetcher;

     Scanner sc = new Scanner(System.in);
     System.out.println("Type number 1 for data from array list");
     System.out.println("Type number 2 for data from the hashset");
     System.out.println("\nEnter the number");

     int num = sc.nextInt();

     if(num==1){
        dataFetcher = new ArrayListFile();
     }else if(num==2){
        dataFetcher = new HashmapFile();
     }else{
        System.out.println("Invalid");
        return;
    
     }
     
     dataFetcher.fetch();
     sc.close();
    

     
    }
    
}

      