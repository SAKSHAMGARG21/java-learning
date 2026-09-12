interface A {
    void show();
}

interface B extends A {
    default void show() { // 'default' key work is used to provide implementation of method in interface
        System.out.println("Class A from B");
    }
}

interface C extends A {
    default void show() {
        System.out.println("Class A from C");
    }
}

class D implements B, C {  // ERROR: Java does NOT support multiple class implementation

    // SOLUTION: Implement show() yourself
    public void show() {
        System.out.println("Class D implementing A via B and C");
    }
}

public class Test {
    public static void main(String[] args) {
        D obj = new D();
        obj.show();  // No ambiguity now
    }
}