package cn.bugstack.design.factory;

import cn.bugstack.design.redis.cluster.EGM;
import cn.bugstack.design.util.ClassLoaderUtils;
import cn.bugstack.design.workshop.ICacheAdapter;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/**
 * @author 小傅哥，微信：fustack
 * @description
 * @date 2022/3/17
 * @github https://github.com/fuzhengwei/CodeDesignTutorials
 * @Copyright 公众号：bugstack虫洞栈 | 博客：https://bugstack.cn - 沉淀、分享、成长，让自己和他人都能有所收获！
 */
public class JDKInvocationHandler implements InvocationHandler {
//实现了 InvocationHandler 接的核心接口口，这是JDK动态代理，用于在方法调用前后插入自定义逻辑

    private ICacheAdapter cacheAdapter;//持有缓存适配器实例，这是实际执行缓存操作的对象

    public JDKInvocationHandler(ICacheAdapter cacheAdapter) {
        this.cacheAdapter = cacheAdapter;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        return ICacheAdapter.class.getMethod(method.getName(), ClassLoaderUtils.getClazzByArgs(args)).invoke(cacheAdapter, args);
    }
    //下面是看起来好理解的invoke函数，这个函数可以实现你传入相应的数据参数，然后我根据
/*
* public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
    // 1. 获取方法参数类型
    Class<?>[] parameterTypes = ClassLoaderUtils.getClazzByArgs(args);

    // 2. 从 ICacheAdapter 接口中获取对应的方法
    Method targetMethod = ICacheAdapter.class.getMethod(method.getName(), parameterTypes);

    // 3. 在 cacheAdapter 实例上执行该方法
    return targetMethod.invoke(cacheAdapter, args);
}
* */
}
