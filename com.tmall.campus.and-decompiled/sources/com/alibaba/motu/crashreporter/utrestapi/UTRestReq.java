package com.alibaba.motu.crashreporter.utrestapi;

import android.content.Context;
import com.alibaba.motu.crashreporter.CrashReporter;
import com.alibaba.motu.crashreporter.LogUtil;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UTRestReq {
    public static boolean sendLog(Context context, String str, int i, Object obj, Object obj2, Object obj3, Map<String, Object> map) {
        try {
            HashMap map2 = new HashMap();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    try {
                        map2.put(entry.getKey(), entry.getValue().toString());
                    } catch (Exception e) {
                        LogUtil.m1943w("build extData", e);
                    }
                }
            }
            return sendLog(context, System.currentTimeMillis(), str, i, obj, obj2, obj3, map2);
        } catch (Exception e2) {
            LogUtil.m1941e("sendLog", e2);
            return false;
        }
    }

    public static boolean sendLog(Context context, long j, String str, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        try {
            if (StringUtils.isBlank(CrashReporter.getInstance().getProperty("APP_KEY")) || StringUtils.isBlank(CrashReporter.getInstance().getProperty("APP_VERSION"))) {
                return false;
            }
            return SendService.getInstance().sendRequest(null, j, str, i, obj, obj2, obj3, map).booleanValue();
        } catch (Exception e) {
            LogUtil.m1941e("sendLog", e);
            return false;
        }
    }

    public static String sendLogByUrl(String str, Context context, long j, String str2, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        if (str == null) {
            return "url is null";
        }
        try {
            if (StringUtils.isBlank(CrashReporter.getInstance().getProperty("APP_KEY"))) {
                return "no appkey";
            }
            if (StringUtils.isBlank(CrashReporter.getInstance().getProperty("APP_VERSION"))) {
                return "no appVersion";
            }
            return SendService.getInstance().sendRequestByUrl(str, j, str2, i, obj, obj2, obj3, map);
        } catch (Exception e) {
            LogUtil.m1941e("sendLogByUrl", e);
            return null;
        }
    }
}
