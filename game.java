import  java.util.*;
public class game {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr1[]=new int[n];
        int arr2[]=new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
            arr2[i]=i+1;

        }
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));


        int co=0;
        int or[]=arr2.clone();
        while(true){
            int temp[]=arr2.clone();
            for(int i=0;i<n;i++){
                arr2[arr1[i]-1]=temp[i];
            }
            co++;
            
            if(Arrays.equals(arr2,or)){
                break;
            }
        
    
    }
    System.out.println(co);
    }
}