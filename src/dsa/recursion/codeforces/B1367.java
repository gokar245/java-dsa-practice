package dsa.recursion.codeforces;
import java.util.*;
public class B1367 {
        public static int ind(int n,int[] a,int i,int ev,int od){
            if(i==n) return ev==od?ev:-1;
            if(i%2!=a[i]%2){
                if(i%2==0) ev++;
                else od++;
            }
            return ind(n,a,i+1,ev,od);
        }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int t=sc.nextInt();
            while(t-->0){
                int n=sc.nextInt();
                int[] a=new int[n];

                for(int i=0;i<n;i++) a[i]=sc.nextInt();
                int i=0;
                System.out.println(ind(n,a,i,0,0));
            }
        }



}
