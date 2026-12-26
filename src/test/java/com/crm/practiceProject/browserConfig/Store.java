package com.crm.practiceProject.browserConfig;

import java.util.HashMap;

public class Store {

private static final ThreadLocal<HashMap<String,String>> oldViewRecentValues = ThreadLocal.withInitial(HashMap::new);

private static final ThreadLocal<HashMap<String,String>> newViewRecentValues =  ThreadLocal.withInitial(HashMap::new);



private static final ThreadLocal<HashMap<String,String>> oldViewRecentValuesOnPage =  ThreadLocal.withInitial(HashMap::new);


private static final ThreadLocal<HashMap<String,String>> newViewRecentValuesOnPage =  ThreadLocal.withInitial(HashMap::new);



    public static void setOldViewRecentValues(String key, String value){

        oldViewRecentValues.get().put(key,value);
    }

    public static HashMap<String,String> getOldViewRecentValues(){

       return oldViewRecentValues.get();
    }

    public static void setNewViewRecentValues(String key, String value){

        newViewRecentValues.get().put(key,value);
    }

    public static HashMap<String,String> getNewViewRecentValues(){

        return newViewRecentValues.get();
    }


    public static void setOldViewRecentValuesOnPage(String key, String value){

        oldViewRecentValuesOnPage.get().put(key,value);
    }

    public static HashMap<String,String> getOldViewRecentValuesOnPage(){

        return oldViewRecentValuesOnPage.get();
    }


    public static void setNewViewRecentValuesOnPage(String key, String value){

        newViewRecentValuesOnPage.get().put(key,value);
    }

    public static HashMap<String,String> getNewViewRecentValuesOnPage(){

        return newViewRecentValuesOnPage.get();
    }



}
