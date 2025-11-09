/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;

public class OP3 {
    public static void quicksort(int[] a, int lb, int ub) {
        if (lb < ub) { 
            int j = partition(a, lb, ub); 
            quicksort(a, lb, j - 1); 
            quicksort(a, j + 1, ub); 
        }
    }
    public static int partition(int[] a, int lb, int ub) {
        int i = lb + 1;
        int j = ub;
        int key = a[lb]; 

        while (i <= j) {
            while (i <= j && a[i] < key) {
                i++;
            }
            while (j >= i && a[j] > key) {
                j--;
            }
            if (i < j) {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                i++;
                j--;
            } else {
                break;
            }
        }
        int temp = a[lb];
        a[lb] = a[j];
        a[j] = temp;

        return j; 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        quicksort(a, 0, n - 1);
        System.out.println("Sorted array:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

