package ChildPackage;
import ParentPackage.ProtectedPackageTest;

class ProtectedPackageTestChild extends ProtectedPackageTest {
    public void accessProtectedField(String value) {
        this.protectedField = value;
    }

    public String getProtectedField() {
        return this.protectedField;
    }
}

public class ProtectedPackageTest1 {
    public static void main(String[] args) {
        ProtectedPackageTestChild child = new ProtectedPackageTestChild();
        child.accessProtectedField("Protected Value");
        System.out.println("Protected Field value is: " + child.getProtectedField());
    }
}
