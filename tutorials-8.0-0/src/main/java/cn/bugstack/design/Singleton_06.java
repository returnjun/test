package cn.bugstack.design;

import java.util.concurrent.atomic.AtomicReference;

public class Singleton_06 {
    //使用 AtomicReference + CAS（Compare And Swap） 实现的单例模式
    private static final AtomicReference<Singleton_06> INSTANCE = new AtomicReference<Singleton_06>();
    // AtomicReference 原子引用，保证操作的原子性

    private static Singleton_06 instance;

    private Singleton_06() {
    }

    public static final Singleton_06 getInstance() {
        for (; ; ) {
            //INSTANCE.get() 是 AtomicReference 类的核心方法，它的作用是原子性地获取当前存储的引用值。
            Singleton_06 instance = INSTANCE.get();
            // compareAndSet(期望值, 新值)
            if (null != instance) return instance;
            INSTANCE.compareAndSet(null, new Singleton_06());
            // 原子操作：如果 INSTANCE 的当前值是 null，就设置为 new Singleton_06()
            // 否则什么都不做
            return INSTANCE.get();
        }
    }

}
