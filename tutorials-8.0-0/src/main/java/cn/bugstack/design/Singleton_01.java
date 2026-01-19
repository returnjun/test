package cn.bugstack.design;

public class Singleton_01 {

    private static Singleton_01 instance;

    private Singleton_01() {
    }

    public static Singleton_01 getInstance(){
        if (null != instance) return instance;
        instance = new Singleton_01();
        return instance;
    }//懒汉模式需要的时候在创建，懒得创建在使用的时候才会创建
}
//主要就是如果两个程序同时调用那么就会重复创建产生错误