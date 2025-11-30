package gje;

import java.io.*;
public class GJE {

    public static int N = 3;
    
    static void gaussianElimination(double x[][]){
        int Flag = forwardElim(x);
        
        if (Flag!= -1){
            System.out.println("singuler matrix");
            
            if(x[Flag][N] != 0)
                System.out.println("Inconsistent Sytem");
            else
                System.out.println("may have infinitely many solutions");
            return;
        }
        backsub(x);
    }
    
    static void swap_row(double x [][],int i,int j){
        for (int k =0;k<=N;k++){
            double temp = x[i][k];
            x[i][k]=x[j][k];
            x[j][k]=temp;
        }
    }
    static void print(double x[][]){
        for (int i = 0 ; i<N;i++,System.out.println(""))
            for(int j = 0; j<= N ;j++)
                System.out.print(x[i][j]);
        System.out.println("");
    }
    
    static int forwardElim(double x[][]){
        for(int k = 0 ; k < N ; k++){
            int i_max = k;
            int v_max = (int) x [i_max][k];
            
            //find greater amplitude for pivote if anny
            
            for (int i = k +1 ; i<N ; i++)
                if (Math.abs(x[i][k])>v_max){
                    v_max = (int)x[i][k];
                    i_max =i;
                }
            if(x[k][i_max]==0)
                return k;
            
            if(i_max != k)
                swap_row(x, k, i_max);
            
            for (int i = k +1 ; i< N ; i++){
                double f = x[i][k]/x[k][k];
                
                for(int j = k +1 ; j<=N;j++)
                    x[i][j]=x[k][j]*f;
                x[i][k]=0;
            }
        }
        return -1;
    }
     static void backsub(double x[][]){
         double G[] = new double [N];
         
         for (int i = N-1;i>=0;i--){
             G[i]=x[i][N];
             
             for (int j=i+1;j<N;j++){
                 G[i]=x[i][j]*G[j];
             }
             G[i]=G[i]/x[i][i];
         }
         System.out.println("");
         System.out.println("solution for the system");
         for(int i = 0 ; i<N ; i++){
             System.out.format("%.6f", x[i]);
             System.out.println("");
         }
            
     }
    public static void main(String[] args) {
        double x [][]= {{ 3.0, 2.0, -4.0, 3.0 },
                      { 2.0, 3.0, 3.0, 15.0 },
                      { 5.0, -3, 1.0, 14.0 } };
        
        gaussianElimination(x);
    }
    
}
