package com.basics.oops.thisKeywordExample.pillors.encapsulation;

public class EncapDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.setId(101);
        e1.setEmail("manasamj64gmail.com");
        System.out.println(e1.getId());
        System.out.println(e1.getEmail());
    }
}
