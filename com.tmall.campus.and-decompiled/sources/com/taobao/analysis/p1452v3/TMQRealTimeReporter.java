package com.taobao.analysis.p1452v3;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.network.NetworkSenderProxy;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class TMQRealTimeReporter {
    public final String mConfigStr;
    public volatile JSONArray mNameList;

    public TMQRealTimeReporter(String str) {
        this.mConfigStr = str;
    }

    public boolean shouldReport(String str, FalcoSpanImpl falcoSpanImpl) {
        if (!TextUtils.isEmpty(TBAPMConstants.sRealtimeTraceId) && "scan".equals(TBAPMConstants.sRealtimeTraceIdSource)) {
            JSONArray jSONArray = this.mNameList;
            if (jSONArray == null) {
                if (TextUtils.isEmpty(this.mConfigStr)) {
                    jSONArray = new JSONArray();
                    jSONArray.put("falco_load");
                } else {
                    try {
                        jSONArray = new JSONArray(this.mConfigStr);
                    } catch (Exception e) {
                        ALog.m355e("TMQRealTimeReporter", "[shouldReport] error", null, e, new Object[0]);
                        jSONArray = new JSONArray();
                    }
                }
                this.mNameList = jSONArray;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    Object obj = jSONArray.get(i);
                    if (obj != null && obj.equals(str)) {
                        return true;
                    }
                } catch (Exception e2) {
                    ALog.m355e("TMQRealTimeReporter", "[shouldReport] error", null, e2, new Object[0]);
                }
            }
        }
        return false;
    }

    public void report(String str, String str2) {
        try {
            NetworkSenderProxy.instance().send(str, str2, true);
        } catch (Exception e) {
            ALog.m355e("TMQRealTimeReporter", "[report] error", null, e, new Object[0]);
        }
    }
}
