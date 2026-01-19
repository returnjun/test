package cn.bugstack.design;

import com.alibaba.fastjson.JSON;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/**
 * @author 小傅哥，微信：fustack
 * @description
 * @date 2022/4/2
 * @github https://github.com/fuzhengwei/CodeDesignTutorials
 * @Copyright 公众号：bugstack虫洞栈 | 博客：https://bugstack.cn - 沉淀、分享、成长，让自己和他人都能有所收获！
 */
public class MQAdapter {

    public static RebateInfo filter(String strJson, Map<String, String> link) throws Exception {
        return filter(JSON.parseObject(strJson, Map.class), link);//JSON.parseObject的功能就是JSON 格式的字符串反序列化为 Java 对象。
        // 1. 接收JSON字符串
        // 2. 使用JSON库（如FastJSON）将字符串解析为Map
        // 3. 调用第二个方法进行转换
    }

    public static RebateInfo filter(Map obj, Map<String, String> link) throws Exception {
        RebateInfo rebateInfo = new RebateInfo();// 创建目标对象
        for (String key : link.keySet()) {// 遍历映射关系
            // 1. 根据映射关系获取源数据
            Object val = obj.get(link.get(key));
            // 2. 反射调用setter方法赋值
            RebateInfo.class.getMethod("set" + key.substring(0, 1).toUpperCase() + key.substring(1),
                    String.class)
                    .invoke(rebateInfo, val.toString());
        }
        return rebateInfo;
    }
}
