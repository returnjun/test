package cn.bugstack.design;

import cn.bugstack.design.mq.create_account;
import com.alibaba.fastjson.JSON;

public class create_accountMqService {
    // 这是一个消息处理器，接收JSON格式的消息并处理
    public void onMessage(String message) {


        create_account mq = JSON.parseObject(message, create_account.class);
        // 使用JSON库（如FastJSON）将JSON字符串转为Java对象
        // 要求：create_account类必须有与JSON字段对应的属性和getter/setter
        mq.getNumber();
        mq.getAccountDate();

        // ... 处理自己的业务
    }

}
