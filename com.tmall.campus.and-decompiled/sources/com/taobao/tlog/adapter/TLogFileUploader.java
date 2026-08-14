package com.taobao.tlog.adapter;

import android.content.Context;
import com.taobao.tao.log.upload.FileUploadManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class TLogFileUploader {
    private static boolean isValid = true;

    @Deprecated
    public static void uploadLogFile(Context context, String str) {
    }

    @Deprecated
    public static void uploadLogFile(Context context, Map<String, Object> map) {
    }

    @Deprecated
    public static void uploadLogFile(Context context, String str, String str2, Map<String, String> map) {
        if (isValid) {
            FileUploadManager.uploadCurrentLog(str, str2, map, null);
        }
    }

    @Deprecated
    public static void uploadLogFile(Context context, Map<String, Object> map, String str) {
        if (isValid) {
            HashMap map2 = new HashMap();
            if (map != null) {
                Object obj = map.get("type");
                if ((obj instanceof String) && "exception".equalsIgnoreCase((String) obj)) {
                    return;
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (entry.getValue() instanceof String) {
                        map2.put(key, (String) entry.getValue());
                    }
                }
            }
            FileUploadManager.uploadCurrentLog("FEEDBACK", "taobao4android_feedback_21646297", map2, null);
        }
    }
}
