package cn.bugstack.design;

public class Singleton_04 {
//这个静态内部类单例模式是最优雅的实现之一：
//线程安全：JVM 类加载机制保证
//延迟加载：用时才创建
//高性能：无同步开销
//代码简洁：易于理解和维护
    private static class SingletonHolder {
        private static Singleton_04 instance = new Singleton_04();
    }
    //延迟加载：只有在第一次访问 SingletonHolder.instance 时才会加载这个类
    //线程安全：类的加载过程是线程安全的，由 JVM 保证

    private Singleton_04() {
    }

    public static Singleton_04 getInstance() {
        return SingletonHolder.instance;
    }

}
