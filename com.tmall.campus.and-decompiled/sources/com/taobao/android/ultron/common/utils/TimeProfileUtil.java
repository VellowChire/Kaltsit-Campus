package com.taobao.android.ultron.common.utils;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import java.util.HashMap;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes6.dex */
public class TimeProfileUtil {
    public static final String KEY_ULTRON_PROFILE = "ultronProfile";
    public static final String TAG = "UltronPerformance";
    private static TimeProfileListener timeProfileListener;
    private static HashMap<String, Long> sStartTraceIdMap = new HashMap<>();
    private static HashMap<String, Long> sStageTraceIdMap = new HashMap<>();
    public static boolean sLogTimeProfile = false;

    public interface TimeProfileListener {
        void end(String str, String str2, long j);

        void stage(String str, String str2, long j);

        void stageFromStart(String str, String str2, long j);

        void start(String str, String str2);
    }

    public static void setTimeProfileListener(TimeProfileListener timeProfileListener2) {
        sLogTimeProfile = true;
        timeProfileListener = timeProfileListener2;
    }

    public static void start(String str, String str2) {
        if (sLogTimeProfile) {
            UnifyLog.m78505e(TAG, "开始-" + str + ResponseProtocolType.COMMENT + str2);
            sStartTraceIdMap.put(str, Long.valueOf(System.currentTimeMillis()));
            TimeProfileListener timeProfileListener2 = timeProfileListener;
            if (timeProfileListener2 != null) {
                timeProfileListener2.start(str, str2);
            }
        }
    }

    public static void stage(String str, String str2) {
        if (sLogTimeProfile) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = sStageTraceIdMap.get(str);
            if (l == null) {
                l = sStartTraceIdMap.get(str);
            }
            if (l != null && l.longValue() > 0) {
                long jLongValue = jCurrentTimeMillis - l.longValue();
                UnifyLog.m78505e(TAG, "过程-" + str + ResponseProtocolType.COMMENT + str2 + ", 耗时: " + jLongValue);
                TimeProfileListener timeProfileListener2 = timeProfileListener;
                if (timeProfileListener2 != null) {
                    timeProfileListener2.stage(str, str2, jLongValue);
                }
            } else {
                UnifyLog.m78505e(TAG, "过程-" + str + ResponseProtocolType.COMMENT + str2 + ", no time");
                TimeProfileListener timeProfileListener3 = timeProfileListener;
                if (timeProfileListener3 != null) {
                    timeProfileListener3.stage(str, str2, 0L);
                }
            }
            sStageTraceIdMap.put(str, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static void stageFromStart(String str, String str2) {
        if (sLogTimeProfile) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = sStartTraceIdMap.get(str);
            if (l == null) {
                TimeProfileListener timeProfileListener2 = timeProfileListener;
                if (timeProfileListener2 != null) {
                    timeProfileListener2.stageFromStart(str, str2, 0L);
                }
                UnifyLog.m78505e(TAG, "开始至过程-" + str + ResponseProtocolType.COMMENT + str2 + ", no time");
                return;
            }
            if (l.longValue() > 0) {
                long jLongValue = jCurrentTimeMillis - l.longValue();
                TimeProfileListener timeProfileListener3 = timeProfileListener;
                if (timeProfileListener3 != null) {
                    timeProfileListener3.stageFromStart(str, str2, jLongValue);
                }
                UnifyLog.m78505e(TAG, "开始至过程-" + str + ResponseProtocolType.COMMENT + str2 + ", 耗时: " + jLongValue);
            }
            sStageTraceIdMap.put(str, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static void end(String str, String str2) {
        if (sLogTimeProfile) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = sStageTraceIdMap.get(str);
            Long l2 = sStartTraceIdMap.get(str);
            if (l != null && l.longValue() > 0) {
                long jLongValue = jCurrentTimeMillis - l.longValue();
                TimeProfileListener timeProfileListener2 = timeProfileListener;
                if (timeProfileListener2 != null) {
                    timeProfileListener2.end(str, str2, 0L);
                }
                UnifyLog.m78505e(TAG, "结束-" + str + ResponseProtocolType.COMMENT + str2 + ", 耗时: " + jLongValue);
            }
            if (l2 != null && l2.longValue() > 0) {
                long jLongValue2 = jCurrentTimeMillis - l2.longValue();
                TimeProfileListener timeProfileListener3 = timeProfileListener;
                if (timeProfileListener3 != null) {
                    timeProfileListener3.end(str, str2, jLongValue2);
                }
                UnifyLog.m78505e(TAG, "从开始到结束" + str + ResponseProtocolType.COMMENT + str2 + ", 总耗时: " + jLongValue2);
            }
            sStageTraceIdMap.remove(str);
            sStartTraceIdMap.remove(str);
        }
    }

    public static String processSwitch(Context context, Uri uri) {
        String queryParameter;
        if (context == null || uri == null || (queryParameter = uri.getQueryParameter(KEY_ULTRON_PROFILE)) == null) {
            return null;
        }
        sLogTimeProfile = Boolean.TRUE.toString().equals(queryParameter);
        String str = "更新开关: ultronProfile is " + sLogTimeProfile;
        Toast.makeText(context.getApplicationContext(), str, 0).show();
        return str;
    }
}
