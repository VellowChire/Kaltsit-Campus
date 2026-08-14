package com.alibaba.analytics.core;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.UTRealtimeConfBiz;
import com.alibaba.analytics.core.logbuilder.LogPriorityMgr;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.store.LogStoreMgr;
import com.alibaba.analytics.core.sync.UploadLogFromCache;
import com.alibaba.analytics.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LogProcessor {
    public static void process(Map<String, String> map) {
        String strRemove;
        boolean z;
        Logger.m1870sd();
        if (map != null) {
            String str = map.get(LogField.EVENTID.toString());
            if (!map.containsKey("_priority") && ("2201".equalsIgnoreCase(str) || "2202".equalsIgnoreCase(str))) {
                map.put("_priority", "4");
            }
            if (!map.containsKey("_priority")) {
                strRemove = "3";
            } else {
                strRemove = map.remove("_priority");
            }
            String configLogLevel = LogPriorityMgr.getInstance().getConfigLogLevel(str);
            if (!TextUtils.isEmpty(configLogLevel)) {
                strRemove = configLogLevel;
            }
            if (map.containsKey("_sls")) {
                map.remove("_sls");
                z = true;
            } else {
                z = false;
            }
            int topicId = UTRealtimeConfBiz.getInstance().isRealtimeLogSampled() ? UTRealtimeConfBiz.getInstance().getTopicId(map) : 0;
            Log log = new Log(strRemove, null, str, map);
            if (topicId > 0) {
                Logger.m1865d("", "topicId", Integer.valueOf(topicId));
                log.setTopicId(topicId);
                UploadLogFromCache.getInstance().addLog(log);
            }
            if (z) {
                LogStoreMgr.getInstance().addLogAndSave(log);
            } else {
                LogStoreMgr.getInstance().add(log);
            }
        }
    }
}
