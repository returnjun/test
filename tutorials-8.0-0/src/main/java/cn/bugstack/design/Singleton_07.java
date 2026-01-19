package cn.bugstack.design;

public enum Singleton_07 {
//枚举单例模式，也是最推荐的单例实现方式
    INSTANCE;// JVM 保证线程安全地创建
    //等价于：public static final Singleton_07 INSTANCE = new Singleton_07();

    public void test(){
        System.out.println("hi~");
    }

}

/*
// 编译后相当于：
public final class Singleton_07 extends Enum<Singleton_07> {
    // 1. 静态常量实例
    public static final Singleton_07 INSTANCE;

    // 2. 私有构造方法
    private Singleton_07(String name, int ordinal) {
        super(name, ordinal);
    }

    // 3. 静态初始化块（JVM保证线程安全）
    static {
        INSTANCE = new Singleton_07("INSTANCE", 0);
    }

    // 4. 你的方法
    public void test() {
        System.out.println("hi~");
    }
}*/
