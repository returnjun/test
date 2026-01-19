package cn.bugstack.design.util;

import java.util.*;

public class TopicRandomUtil {

    /**
     * 乱序Map元素，记录对应答案key
     * @param option 题目
     * @param key    答案
     * @return Topic 乱序后 {A=c., B=d., C=a., D=b.}
     */
    static public Topic random(Map<String, String> option, String key) {
        Set<String> keySet = option.keySet();//获取了ABCD
        ArrayList<String> keyList = new ArrayList<String>(keySet);
        Collections.shuffle(keyList);//已经随机的选项
        HashMap<String, String> optionNew = new HashMap<String, String>();
        int idx = 0;
        String keyNew = "";
        for (String next : keySet) {//打乱顺序后的选项D B C A    KEY=A
            String randomKey = keyList.get(idx++);//D
            if (key.equals(next)) {//如果当前随机的选项就是打乱之前的正确答案
                keyNew = randomKey;//是的话记录当前这个
            }
            optionNew.put(randomKey, option.get(next));//传入选项 和 内容
        }
        return new Topic(optionNew, keyNew);
    }
}
