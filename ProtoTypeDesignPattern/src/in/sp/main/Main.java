package in.sp.main;

import in.sp.deepCopy.Address;
import in.sp.deepCopy.Student;

public class Main {

    public static void main(String[] args) {
        System.out.println("===== Shallow Copy Test =====");
        Address address1 = new Address("101-A", "MG Road", "Pune", "Pune", 411001);
        Student originalForShallow = new Student(1, "John Doe", "john@example.com", 9876543210L, address1);
        Student shallowCopyStudent = originalForShallow.shallowCopy();

        System.out.println("Same Student reference? " + (originalForShallow == shallowCopyStudent));
        System.out.println("Same Address reference? " + (originalForShallow.getAddress() == shallowCopyStudent.getAddress()));

        // Modify address through shallow copy
        shallowCopyStudent.getAddress().setCity("Mumbai");
        shallowCopyStudent.getAddress().setPincode(400001);

        System.out.println("Original after modifying shallow copy's address : " + originalForShallow);
        System.out.println("Shallow copy after modifying address            : " + shallowCopyStudent);

        System.out.println("\n===== Deep Copy Test =====");
        Address address2 = new Address("202-B", "Brigade Road", "Bengaluru", "Bengaluru Urban", 560001);
        Student originalForDeep = new Student(2, "Jane Doe", "jane@example.com", 9123456780L, address2);
        Student deepCopyStudent = originalForDeep.copy();

        System.out.println("Same Student reference? " + (originalForDeep == deepCopyStudent));
        System.out.println("Same Address reference? " + (originalForDeep.getAddress() == deepCopyStudent.getAddress()));

        // Modify address through deep copy
        deepCopyStudent.getAddress().setCity("Delhi");
        deepCopyStudent.getAddress().setPincode(110001);

        System.out.println("Original after modifying deep copy's address    : " + originalForDeep);
        System.out.println("Deep copy after modifying address               : " + deepCopyStudent);
    }
}
