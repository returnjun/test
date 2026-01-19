package cn.bugstack.design.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OrderService {

    private Logger logger = LoggerFactory.getLogger(POPOrderService.class);
    //通过 POPOrderService.class 作为参数，创建专门为该类配置的 Logger 实例
    //这样日志输出时会自动包含类名信息，便于追踪日志来源

    public long queryUserOrderCount(String userId){
        logger.info("自营商家，查询用户的订单是否为首单：{}", userId);
        return 10L;
    }

}
