package src;

// 实现类，接口要被实现
public class Bird implements Flyable{
    // 实现接口的抽象方法
    @Override
    public void fly() {
        System.out.println("鸟在飞");
    }
}
