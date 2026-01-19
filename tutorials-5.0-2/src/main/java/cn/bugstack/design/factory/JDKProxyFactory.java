package cn.bugstack.design.factory;

import cn.bugstack.design.workshop.ICacheAdapter;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

public class JDKProxyFactory {

    /*<T> - 返回的代理对象类型
    Class<T> cacheClazz - 要代理的接口Class  告诉方法"我要为哪个接口创建代理"
    Class<? extends ICacheAdapter> cacheAdapter - 缓存适配器实现类的Class*/
    public static <T> T getProxy(Class<T> cacheClazz, Class<? extends ICacheAdapter> cacheAdapter) throws Exception {
        InvocationHandler handler = new JDKInvocationHandler(cacheAdapter.newInstance());//这样的效果是看起来 cacheAdapter 接口的所有方法都已经实现了
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();//不同的类加载器加载的类可能互相不可见，因此必须指定类加载器
        return (T) Proxy.newProxyInstance(//JDK在运行时动态生成了一个新的类
                classLoader,// 1. 谁负责加载代理类
                new Class[]{cacheClazz},// 2. 代理类要实现哪些接口
                handler);// 3. 代理类的方法如何实现
    }
//    cacheAdapter.newInstance() - 通过反射创建缓存适配器实例
//    new JDKInvocationHandler(...) - 创建调用处理器，传入适配器实例
//    Thread.currentThread().getContextClassLoader() - 使用当前线程的上下文类加载器
    //Proxy.newProxyInstance(...)：JDK动态代理的工厂方法
    //classLoader：使用哪个类加载器来加载代理类   handler：当调用代理对象的方法时，由哪个处理器处理
}



//使用上下文类加载器是为了在复杂的类加载器环境中，确保动态代理能正确看到和加载所有相关的类，这是Java企业级应用中的最佳实践。