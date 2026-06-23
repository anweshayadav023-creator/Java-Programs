import java.util.*;
class BinaryS{
   
    public static void main(){
       Scanner sc= new Scanner(System.in);
       int A[][]= new int[4][4]; int s=0;
       for(int i=0; i<4; i++){
           for(int j=0; j<4; j++){
               System.out.println("Enter a no.");
               A[i][j]= sc.nextInt();
           }
       }
       
       for(int i=0; i<4; i++){
           for(int j=0; j<4; j++){
               if(i==0 || i==3)
               {if(j==0 || j==3)
                {System.out.print(A[i][j]+" ");s=s+A[i][j];}
                  else
                  System.out.print("  ");
                
                }else
             System.out.print("  ");}  System.out.println();
           }
          System.out.print("Sum="+s);  
       }
       
        }
    
