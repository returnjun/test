package cn.bugstack.design;

public class Singleton_02 {

    private static Singleton_02 instance;

    private Singleton_02() {
    }
//带锁的懒汉模式
    public static synchronized Singleton_02 getInstance(){
        if (null != instance) return instance;
        instance = new Singleton_02();
        return instance;
    }
//synchronized 保证多线程环境下的线程安全，防止创建多个实例。
//    同一时间只有一个线程能进入该方法
//    第一个线程创建实例后，后续线程直接返回已创建的实例
    //每次调用 getInstance() 都需要获取锁
    //实际上只有在第一次创建实例时需要同步
}
