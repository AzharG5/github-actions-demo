package com.crm.practiceProject.browserConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        /*String str ="Test Automation";

        Map<Character,Integer> countOfoccurence = new HashMap<>();


        String[] words = str.split(" ");



        for(String word :  words){


            char[] character = word.toLowerCase().toCharArray();

            for(char ch : character){


                if(countOfoccurence.containsKey(ch)){



                    countOfoccurence.put(ch, countOfoccurence.get(ch) + 1);

                }else{

                    countOfoccurence.put(ch , 1);

                }


            }

        }


        for(Map.Entry<Character,Integer> entry : countOfoccurence.entrySet()){




            System.out.println(entry.getKey()+ ":"  +entry.getValue());


        }*/


       /* String str ="Test Automation";

        String reverseString = "";

        String singleWord="";

        String[] words = str.split(" ");


        for(int i=0; i< words.length; i++){


            singleWord = words[i];


            for(int j=singleWord.length()-1 ; j>=0 ; j--){



                reverseString+= singleWord.charAt(j);


                if(j==0){


                    reverseString+=" ";
                }

            }
        }


        System.out.println("Reverse String "+ reverseString);*/

       // Program to print the alphabet in pyramid pattern

        /* output
            A
           ABA
          ABCBA
         ABCDCBA
        ABCDEDCBA
     */

        Scanner sc = new Scanner(System.in);
       int rows = sc.nextInt();


       // print the alphabet pyramid pattern
       for(int i = 1; i <= rows; i++){


          // print the leading space for alignment
           for(int j = i; j < rows; j++){

               System.out.print(" ");
           }

          //Print increasing alphabet sequence
           char ch = 'A';

           for(int j = 1; j <= i; j++){

               System.out.print(ch);
               ch++;
           }

           //Print decreasing alphabet sequence

           ch -= 2;  // Move one step back to start the reverse pattern

           for(int j = 1; j < i; j++){

               System.out.print(ch);
               ch--;
           }

           // Move to next line after printing each row

           System.out.println();
       }

       sc.close();






    }


}



