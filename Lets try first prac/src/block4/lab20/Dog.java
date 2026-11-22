package block4.lab20;

import java.io.Serializable;

class Dog extends Animal implements Serializable {
    private static final long serialVersionUID = 1L;
    public Dog(String name) { super(name); }
}
