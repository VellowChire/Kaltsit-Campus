package com.smartdigimkt.sdk.api;

import android.content.Context;
import com.smartdigimkt.p1430w4.C19181a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface IOdHandler {
    boolean checkDebuggerDevice(Context context, String str);

    String fillCDataParam(String str);

    void fillRequestData(JSONObject jSONObject, C19181a c19181a, int i);

    void fillTestDeviceData(JSONObject jSONObject, C19181a c19181a);

    String getUniqueId(Context context);

    void initDeviceInfo(Context context);
}
