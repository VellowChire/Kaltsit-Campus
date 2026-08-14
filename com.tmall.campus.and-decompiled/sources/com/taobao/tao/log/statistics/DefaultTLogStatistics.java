package com.taobao.tao.log.statistics;

import android.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultTLogStatistics implements ITLogStatistics {
    private static final String TAG = "DefaultTLogStatistics";

    @Override // com.taobao.tao.log.statistics.ITLogStatistics
    public void event(String eventName, Map<String, String> data) {
        Object[] objArr = new Object[2];
        objArr[0] = eventName;
        objArr[1] = data != null ? data.toString() : "";
        Log.i(TAG, String.format("TLog UT: eventName=%s, data=%s", objArr));
    }
}
