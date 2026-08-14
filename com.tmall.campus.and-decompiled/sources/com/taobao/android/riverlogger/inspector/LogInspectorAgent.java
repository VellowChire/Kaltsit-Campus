package com.taobao.android.riverlogger.inspector;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.riverlogger.RVLLevel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class LogInspectorAgent {
    public void addEntry(@NonNull String str, RVLLevel rVLLevel, @NonNull String str2) {
        if (!Inspector.connected() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        InspectorNativeAgent.logAddEntry(str, rVLLevel, str2, null);
    }

    public void addEntry(@NonNull String str, RVLLevel rVLLevel, @NonNull String str2, @Nullable JSONObject jSONObject) {
        if (!Inspector.connected() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        InspectorNativeAgent.logAddEntry(str, rVLLevel, str2, jSONObject);
    }
}
