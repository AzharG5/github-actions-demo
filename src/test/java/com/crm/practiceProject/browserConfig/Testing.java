package com.crm.practiceProject.browserConfig;

import java.util.Arrays;
import java.util.List;

public class Testing {

    public static void main(String[] args) {

        String str1="Tst Billing\n" +
                "200000\n" +
                "02721736\n" +
                "GBP United Kingdom";   

        str1= str1.replaceAll("\\s+","");

        String str2="Tst Billing\n" +
                "200000\n" +
                "0 2 7 2 1 7 3 6\n" +
                "02721736\n" +
                "GBP United Kingdom";

        str2= str2.replaceAll("\\s+","");

        Store.setOldViewRecentValues("key1",str1);
        List<String> fields = Arrays.asList("key1");

        for(String fieldName : fields){

            Store.setOldViewRecentValuesOnPage(fieldName,str2);
        }
        System.out.println("getOldViewRecentValues: "+Store.getOldViewRecentValues());
        System.out.println("getOldViewRecentValuesOnPage : "+Store.getOldViewRecentValuesOnPage());


        boolean oldPartialMatch = Store.getOldViewRecentValuesOnPage().entrySet().stream()
                .allMatch(e -> {
                    String globalValue = Store.getOldViewRecentValues().get(e.getKey());
                    // check if PAGE value contains GLOBAL value
                    return globalValue != null && e.getValue().contains(globalValue);
                });

        if (oldPartialMatch) {
            System.out.println("Partial Matching");
        } else {
            System.out.println("No Matching");
        }


       /* if (oldPartialMatch) {
            System.out.println("Partial Matching");
        } else {
            System.out.println("No Matching");
        }*/

    }
}
