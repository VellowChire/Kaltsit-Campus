package com.alibaba.analytics.core.logbuilder;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class LogPriorityMgr implements SystemConfigMgr.IKVChangeListener {
    public static LogPriorityMgr instance;
    public Map<String, String> mLogLevelMap = Collections.synchronizedMap(new HashMap());

    public LogPriorityMgr() {
        SystemConfigMgr.getInstance().register("loglevel", this);
        onChange("loglevel", SystemConfigMgr.getInstance().get("loglevel"));
    }

    public static synchronized LogPriorityMgr getInstance() {
        try {
            if (instance == null) {
                instance = new LogPriorityMgr();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public String getLogLevel(String str) {
        String configLogLevel = getConfigLogLevel(str);
        return !TextUtils.isEmpty(configLogLevel) ? configLogLevel : "3";
    }

    public String getConfigLogLevel(String str) {
        return this.mLogLevelMap.get(str);
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        this.mLogLevelMap.clear();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString)) {
                    this.mLogLevelMap.put(next, strOptString);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
