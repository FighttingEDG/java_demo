package src;

// 继承抽象类
class Cat extends Animal {
    // 子类构造方法，必须调用父类构造方法初始化 name
    Cat(String name) {
        super(name);// 调用父类构造方法
    }

    // 父类的抽象方法必须重写
    @Override
    void sound() {
        System.out.println("喵喵喵");
    }
}
