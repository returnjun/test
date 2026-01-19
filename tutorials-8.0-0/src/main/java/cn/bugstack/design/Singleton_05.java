package cn.bugstack.design;

public class Singleton_05 {

    private static volatile Singleton_05 instance;//加上static相同类公用一个static参数
//1. memory = allocate();    // 1.分配内存
//2. ctorInstance(memory);   // 2.初始化对象
//3. instance = memory;      // 3.引用指向内存（禁止重排序过这一步）就是加上volatile的作用
//JVM的重排序可能是1 3 2，加上volatile禁止指令重排序以后这个顺序就一定变成1 2 3
//如果先指向内存但是没有初始化对象的时候有别的地方调用就可能会返回一个null的对象
    private Singleton_05() {
    }

    public static Singleton_05 getInstance(){
       if(null != instance) return instance;//第一次检查无锁
       synchronized (Singleton_05.class){// 加上了锁     同步代码块
           if (null == instance){
               instance = new Singleton_05();
                // 编译后相当于：
                // memory = allocate();          // 1.分配内存
                // ctorInstance(memory);         // 2.初始化
                //
                // StoreStore屏障（禁止普通写与volatile写重排序）
                // ↓
                // instance = memory;           // 3.赋值（volatile写）
                // ↓
                // StoreLoad屏障（禁止volatile写与后面的读/写重排序）
           }
       }
       return instance;
    }
}
