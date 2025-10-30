package src;

// 抽象类的具体方法可以直接使用，抽象方法需要重写才能使用
// 抽象类是半成品，里面的抽象方法要在子类中重写，子类继承抽象类的基础上扩展新功能。可以只重写部分方法。
abstract class Animal {
    String name;
    // 构造方法，使用使用了name的地方会初始化传过来的name
    Animal(String name){this.name = name;}
    // 说，但未实现，继承使用的时候需要实现
    abstract void sound();
    // 可以具体实现，也可以不具体实现
    void eat() { System.out.println(name + "正在吃饭"); }
}
