package PrivatePackage;

// class PrivatePackageChildClass extends PrivatePackageTest {
//     PrivatePackageChildClass() {
//         super(); // This will cause a compile-time error because the constructor is private.
//         System.out.println("PrivatePackageChildClass constructor called.");
//     }
// }

public class PrivatePackageTest1 {
    public static void main(String[] args) {
        // Attempting to create an instance of PrivatePackageTest from the same package
        // This will result in a compile-time error because the constructor is private.
        // PrivatePackageTest obj = new PrivatePackageChildClass(); // Uncommenting this line will cause an error
        System.out.println("Cannot access PrivatePackageTest constructor from PrivatePackageChildClass.");
    }
}