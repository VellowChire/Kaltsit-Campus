package com.taobao.android.dinamic_v35;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface IViewProps {
    void copyProperties(IViewProps iViewProps);

    IViewProps deepClone();

    void updateDoubleValue(long j, double d);

    void updateIntValue(long j, int i);

    void updateListValue(long j, JSONArray jSONArray);

    void updateLongValue(long j, long j2);

    void updateMapValue(long j, JSONObject jSONObject);

    void updateObjValue(long j, Object obj);

    void updateStringValue(long j, String str);
}
