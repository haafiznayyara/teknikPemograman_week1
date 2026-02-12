/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tes;

import java.util.Scanner;
import java.math.BigInteger;

/**
 *
 * @author HAAFIZ
 */
public class DataTypes_1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int banyakData = scan.nextInt();
        for(int i=0; i<banyakData; i++){
            
            System.out.println("");
            BigInteger angka = scan.nextBigInteger();
            System.out.println("can be fitted in :");
            if(angka.compareTo(BigInteger.valueOf(Byte.MIN_VALUE)) >= 0 && angka.compareTo(BigInteger.valueOf(Byte.MAX_VALUE)) <= 0){
                System.out.println(" * byte");
            }
            if(angka.compareTo(BigInteger.valueOf(Short.MIN_VALUE)) >= 0 && angka.compareTo(BigInteger.valueOf(Short.MAX_VALUE)) <= 0){
                System.out.println(" * short");
            }
            if(angka.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) >= 0 && angka.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) <= 0){
                System.out.println(" * int");
            }
            if(angka.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) >= 0 && angka.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0){
                System.out.println(" * long");
            }
            else{
                System.out.println("cant be fitted anywhere");
            }
        }
    }
}