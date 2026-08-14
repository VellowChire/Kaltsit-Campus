package com.p1580ut.mini.behavior.config;

import com.alibaba.analytics.core.config.UTClientConfigMgr;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.fastjson.JSON;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTBehaviorConfigListener implements UTClientConfigMgr.IConfigChangeListener {
    private static final String KEY = "ut_event";
    private static final String KEY_CONFIG_DIR = "config_dir";

    private UTBehaviorConfigListener() {
    }

    public static void init() {
        UTClientConfigMgr.getInstance().registerConfigChangeListener(new UTBehaviorConfigListener());
    }

    @Override // com.alibaba.analytics.core.config.UTClientConfigMgr.IConfigChangeListener
    public String getKey() {
        return KEY;
    }

    @Override // com.alibaba.analytics.core.config.UTClientConfigMgr.IConfigChangeListener
    public void onChange(String str) {
        parseConfig(str);
    }

    private void parseConfig(String str) {
        String str2;
        Logger.m1865d("UTBehaviorConfigListener", "parseConfig value", str);
        String str3 = "";
        if (!StringUtils.isEmpty(str)) {
            try {
                Map map = (Map) JSON.parseObject(str, Map.class);
                if (map == null || map.size() <= 0) {
                    str2 = "";
                } else {
                    str2 = "" + map.get(KEY_CONFIG_DIR);
                }
                j = StringUtils.isEmpty(str2) ? 0L : Long.parseLong(str2.substring(str2.lastIndexOf("/") + 1));
                str3 = str2;
            } catch (Exception unused) {
            }
        }
        UTBehaviorConfigMgr.updateConfig(str3, j);
    }
}
