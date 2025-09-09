package src;

public class Main {
    public static void main(String[] args) {
        // 创建Cat对象
        Cat cat = new Cat("十一");
        
        // 调用继承的方法
        System.out.println("猫的名字: " + cat.name);
        cat.eat();  // 调用父类的具体方法
        
        // 调用重写的抽象方法
        cat.sound();


        // ----------------------------
        Bird bird = new Bird();
        bird.fly();
    }
}
