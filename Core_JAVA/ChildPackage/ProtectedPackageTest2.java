package ChildPackage;
import ParentPackage.ProtectedPackageTest; 

class ProtectedPackageTest2 {
    public void accessProtectedField(ProtectedPackageTest pkg, String value) {
       // pkg.protectedField = value; // Accessing protected field from another package (will cause a compile-time error)
    }
}