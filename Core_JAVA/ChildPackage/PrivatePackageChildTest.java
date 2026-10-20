package ChildPackage;
// import PrivatePackage.PrivatePackageTest;

// class PrivatePackageChild extends PrivatePackageTest {
//     PrivatePackageChild() {
//         super(); // This will cause a compile-time error because the constructor is private.
//         System.out.println("PrivatePackageChild constructor called.");
//     }
// }
public class PrivatePackageChildTest {
    public static void main(String[] args) {
        // Attempting to create an instance of PrivatePackageTest from a different package
        // This will result in a compile-time error because the constructor is private.
        // PrivatePackageTest obj = new PrivatePackageChild(); // Uncommenting this line will cause an error
        System.out.println("Cannot access PrivatePackageTest class from ChildPackage.");
    }
}
