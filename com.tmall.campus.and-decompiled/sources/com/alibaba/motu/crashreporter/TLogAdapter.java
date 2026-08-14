package com.alibaba.motu.crashreporter;

import com.taobao.tao.log.TLog;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TLogAdapter {
    public static void log(String str, Object... objArr) {
        try {
            TLog.loge("CrashReport", str, format2String(objArr));
        } catch (Throwable unused) {
        }
    }

    public static String format2String(Object... objArr) {
        String string;
        if (objArr != null && objArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    if (obj instanceof Map) {
                        string = map2Json((Map) obj);
                    } else {
                        string = obj.toString();
                    }
                    sb.append("->");
                    sb.append(string);
                }
            }
            return sb.toString();
        }
        return "";
    }

    public static String map2Json(Map map) {
        return new JSONObject((Map<?, ?>) map).toString();
    }
}
