package com.training.objects;

class PersonClassMember {
    private String name;        // instance variable
    private static int count;   // class variable

    PersonClassMember(String aName) { // constructor
        name = aName;
        PersonClassMember.count++;
    }
    public String getName() { // instance method
        return name;
    }
    public void setName(String aName) { // instance method
        name = aName;
    }
    public static int getCount() { // class method
        return PersonClassMember.count;
    }
}

class PersonInstanceMember {
    private String name;    // variable  de instancia
    private int count;      // variable de instancia

    PersonInstanceMember(String aName) { // constructor
        name = aName;
        count++;
    }

    public String getName() { // metodo de instancia
        return name;
    }

    public void setName(String aName) { // metodo de instancia
        name = aName;
    }

    public int getCount() { // instance method
        return count;
    }
}

public class PersonExample {
    public static void main(String[] args) {
        instanceMemberDemo();
        classMemberDemo();
    }

    public static void instanceMemberDemo() {
        PersonInstanceMember p1 = new PersonInstanceMember("Maaike");
        PersonInstanceMember p2 = new PersonInstanceMember("Sean");
        System.out.println(p1.getName()); // Maaike
        System.out.println(p2.getName()); // Sean
        p1.setName("Maaike van Putten");
        p2.setName("Sean Kennedy");
        System.out.println(p1.getName()); // Maaike van Putten
        System.out.println(p2.getName()); // Sean Kennedy
    }

    public static void classMemberDemo() {
        PersonClassMember p1 = new PersonClassMember("Maaike");
        PersonClassMember p2 = new PersonClassMember("Sean");
        System.out.println(PersonClassMember.getCount()); // 2
    }
}
