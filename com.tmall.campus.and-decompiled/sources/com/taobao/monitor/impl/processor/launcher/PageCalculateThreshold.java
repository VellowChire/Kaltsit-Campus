package com.taobao.monitor.impl.processor.launcher;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class PageCalculateThreshold {
    public static Map<String, Float> sData = new ConcurrentHashMap();

    public static void setPageVisiblePercent(String str, String str2, float f) {
        check(str, f);
        if (str2 != null) {
            str = str + "_" + str2;
        }
        sData.put(str, Float.valueOf(f));
    }

    public static void setPageVisiblePercent(String str, float f) {
        setPageVisiblePercent(str, null, f);
    }

    public static float getPageVisiblePercent(String str, String str2) {
        if (str2 != null) {
            str = str + "_" + str2;
        }
        Float f = sData.get(str);
        if (f == null) {
            return 1.0f;
        }
        return f.floatValue();
    }

    public static float getPageVisiblePercent(String str) {
        return getPageVisiblePercent(str, null);
    }

    public static void check(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("pageName must not null");
        }
        if (f > 1.0f || f < 0.0f) {
            throw new IllegalArgumentException("percent must in [0,1]");
        }
    }
}
