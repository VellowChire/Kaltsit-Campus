package com.taobao.themis.kernel.adapter;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.basic.TMSAdapter;

/* JADX INFO: loaded from: classes7.dex */
public interface IMonitorAdapter extends TMSAdapter {
    void trackAlarm(boolean z, String str, String str2, String str3, String str4, String str5);

    void trackStat(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2);
}
