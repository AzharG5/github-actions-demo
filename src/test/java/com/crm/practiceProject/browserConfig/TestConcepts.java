package com.crm.practiceProject.browserConfig;

public class TestConcepts {

    String name, collegeName;

    static String Branch="CS";


    public void admission(String name, String collegeName){

        this.name=name;
        this.collegeName=collegeName;


    }

    public void display(){
        System.out.println(name);
        System.out.println(collegeName);
    }


    public static void main(String[] args) {

        TestConcepts t1 =  new TestConcepts();
        t1.admission("Azhar","SIET");
        t1.display();
        System.out.println(TestConcepts.Branch);

        TestConcepts t2 =  new TestConcepts();
       // t2.admission("Neha","SECAB");  // Each object gives default values to instance variables and create separate copy
        t2.display();                       // For separate object null values are showing for instance variables
        System.out.println(TestConcepts.Branch);
    }





}
