package com.byazt.p634rp;

import com.byazt.p721vl.InterfaceC10342vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.lg */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9813lg {
    void onAdEventReport(String str, String str2, String str3, String str4);

    void onAdEventReport(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, InterfaceC10342vf interfaceC10342vf);

    void onAppLogMiscEvent(String str, JSONObject jSONObject);

    void onExceptionEvent(String str, JSONObject jSONObject, Throwable th);

    void onStatsEvent(String str, JSONObject jSONObject);

    void onStatsEvent(String str, JSONObject jSONObject, JSONObject jSONObject2);
}
