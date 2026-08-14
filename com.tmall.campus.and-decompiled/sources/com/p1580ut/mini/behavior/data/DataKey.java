package com.p1580ut.mini.behavior.data;

import com.alibaba.analytics.core.model.LogField;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class DataKey {
    private Map<String, String> mDataKeyMap;

    public static class SingletonHolder {
        private static DataKey instance = new DataKey();

        private SingletonHolder() {
        }
    }

    public static DataKey getInstance() {
        return SingletonHolder.instance;
    }

    private DataKey() {
        HashMap map = new HashMap();
        map.put("eid", LogField.EVENTID.toString());
        map.put("pg", LogField.PAGE.toString());
        map.put("arg1", LogField.ARG1.toString());
        map.put("arg2", LogField.ARG2.toString());
        map.put("arg3", LogField.ARG3.toString());
        this.mDataKeyMap = Collections.unmodifiableMap(map);
    }

    public String getDataKey(String str) {
        String str2 = this.mDataKeyMap.get(str);
        return (str2 == null || str2.length() == 0) ? str : str2;
    }
}
