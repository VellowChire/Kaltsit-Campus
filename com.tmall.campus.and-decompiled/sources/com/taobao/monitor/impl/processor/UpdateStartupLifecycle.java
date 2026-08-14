package com.taobao.monitor.impl.processor;

import android.text.TextUtils;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.network.UploadStorage;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class UpdateStartupLifecycle implements UploadStorage.UploadLifecycle {
    public final boolean isKillProcess;

    @Override // com.taobao.monitor.network.UploadStorage.UploadLifecycle
    public void onEnd() {
    }

    @Override // com.taobao.monitor.network.UploadStorage.UploadLifecycle
    public void onSend(String str, String str2) {
    }

    @Override // com.taobao.monitor.network.UploadStorage.UploadLifecycle
    public void onStart(boolean z) {
    }

    public UpdateStartupLifecycle(boolean z) {
        this.isKillProcess = z;
    }

    @Override // com.taobao.monitor.network.UploadStorage.UploadLifecycle
    public String onDataLoaded(File file, String str) {
        JSONObject jSONObject;
        if (!file.getName().startsWith("startup")) {
            return str;
        }
        String targetFileNameSuffix = getTargetFileNameSuffix();
        if (TextUtils.isEmpty(targetFileNameSuffix)) {
            return str;
        }
        if (!file.getName().endsWith(targetFileNameSuffix + ".json")) {
            return str;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            JSONObject jSONObject3 = jSONObject2.getJSONObject("value");
            if (jSONObject3 != null && (jSONObject = jSONObject3.getJSONObject("properties")) != null) {
                jSONObject.put("processKilled", this.isKillProcess);
            }
            return jSONObject2.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return str;
        }
    }

    public final String getTargetFileNameSuffix() {
        return Global.instance().getSp().getString("last_launch_session", "");
    }
}
