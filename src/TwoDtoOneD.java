import java.util.Scanner;

public class Vote {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int[]age=new int[10];
        System.out.println("Enter"+age.length+"ages:");
        for(int i=0;i<age.length;i++) {
            age[i] = sc.nextInt();
        }
        for(int i=0;i<age.length;i++){
            int studentAge=age[i];

            if(studentAge<0) {
                System.out.println("Invalid age");
            }

            }
        }
    }
