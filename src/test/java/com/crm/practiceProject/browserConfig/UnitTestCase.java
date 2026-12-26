package com.crm.practiceProject.browserConfig;

import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UnitTestCase {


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
/*Store.setOldViewRecentValues("key2","Goundi");
Store.setOldViewRecentValues("key3","Engineer");*/

//Store.setNewViewRecentValues("key1","Azhar_Edit");
//Store.setNewViewRecentValues("key2","Goundi_Edit");
//Store.setNewViewRecentValues("key3","Engineer_Edit");


List<String> fields = Arrays.asList("key1");

for(String fieldName : fields){

    Store.setOldViewRecentValuesOnPage(fieldName,str2);
   // Store.setNewViewRecentValuesOnPage(fieldName,"Azhar_Edit123");

}
        System.out.println("getOldViewRecentValues: "+Store.getOldViewRecentValues());
        System.out.println("getOldViewRecentValuesOnPage : "+Store.getOldViewRecentValuesOnPage());
        /*System.out.println("New value after Edit: "+Store.getNewViewRecentValues());
        System.out.println("New value on view recent page: "+Store.getNewViewRecentValuesOnPage());*/


  /*  if(Store.getOldViewRecentValues().entrySet().containsAll(Store.getOldViewRecentValuesOnPage().entrySet())*//* &&
           Store.getNewViewRecentValues().entrySet().contains(Store.getNewViewRecentValuesOnPage().entrySet()*//*){

        System.out.println("Matching");

    }else{

        System.out.println("No Matching");
    }*/

   /* boolean oldPartialMatch = Store.getOldViewRecentValues().entrySet().stream()
            .allMatch(e -> {
                String globalValue = Store.getOldViewRecentValuesOnPage().get(e.getKey());
                return globalValue != null && globalValue.contains(e.getValue());
            });*/


    boolean oldPartialMatch = Store.getOldViewRecentValuesOnPage().entrySet().stream()
            .allMatch(e -> {
                String globalValue = Store.getOldViewRecentValues().get(e.getKey());
                return globalValue != null && globalValue.contains(e.getValue());
            });





 /*   boolean newPartialMatch = Store.getNewViewRecentValuesOnPage().entrySet().stream()
            .allMatch(e -> {
                String globalValue = Store.getNewViewRecentValues().get(e.getKey());
                return globalValue != null && e.getValue().contains(globalValue);
            });*/


    if (oldPartialMatch) {
        System.out.println("Partial Matching");
    } else {
        System.out.println("No Matching");
    }




   /* if(Store.getOldViewRecentValuesOnPage().entrySet().contains(Store.getOldViewRecentValues().entrySet()) &&
            Store.getNewViewRecentValuesOnPage().entrySet().contains( Store.getNewViewRecentValues().entrySet()) ){

        System.out.println("Matching");

    }else{

        System.out.println("No Matching");
    }*/

    }
}
