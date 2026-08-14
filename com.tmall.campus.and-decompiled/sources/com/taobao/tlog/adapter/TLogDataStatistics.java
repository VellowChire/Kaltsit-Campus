package com.taobao.tlog.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTHitBuilders;
import com.taobao.tao.log.statistics.ITLogStatistics;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TLogDataStatistics implements ITLogStatistics {
    private static final String TAG = "TLogDataStatistics";
    private static String TLOG_MODULE = "TLOG_STATISTICS";
    private Context mContext;

    public TLogDataStatistics(Context context) {
        this.mContext = context;
    }

    @Override // com.taobao.tao.log.statistics.ITLogStatistics
    public void event(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
        uTCustomHitBuilder.setEventPage(TLOG_MODULE);
        uTCustomHitBuilder.setProperty(TimeDisplaySetting.TIME_DISPLAY_SETTING, String.valueOf(System.currentTimeMillis()));
        if (map != null) {
            uTCustomHitBuilder.setProperties(map);
        }
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = map == null ? "" : map.toString();
        Log.d(TAG, String.format("tlog_ut: eventName=%s, data=%s", objArr));
        eventToDP2(str, map);
    }

    private void eventToDP2(String str, Map<String, String> map) {
        try {
            if (!str.startsWith("ut_tlog_file_upload_") && !str.startsWith("ut_tlog_arup_")) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("event=");
            sb.append(str);
            sb.append(";");
            sb.append("ts=");
            sb.append(System.currentTimeMillis());
            sb.append(";");
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    sb.append(entry.getKey());
                    sb.append("=");
                    sb.append(entry.getValue());
                    sb.append(";");
                }
            }
            AppMonitor.Alarm.commitSuccess(TLOG_MODULE, "TLOG_UPLOAD", sb.toString());
        } catch (Exception e) {
            Log.e(TAG, "eventToDP2", e);
        }
    }
}
