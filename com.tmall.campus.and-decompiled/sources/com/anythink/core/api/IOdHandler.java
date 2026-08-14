package com.anythink.core.api;

import android.content.Context;
import com.anythink.core.p215e.C5263b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface IOdHandler {
    boolean checkDebuggerDevice(Context context, String str);

    String fillCDataParam(String str);

    void fillRequestData(JSONObject jSONObject, C5263b c5263b, int i);

    void fillTestDeviceData(JSONObject jSONObject, C5263b c5263b);

    String getUniqueId(Context context);

    void initDeviceInfo(Context context);
}
