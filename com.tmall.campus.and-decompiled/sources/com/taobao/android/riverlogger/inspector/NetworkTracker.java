package com.taobao.android.riverlogger.inspector;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.riverlogger.RVLLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkTracker {
    private final String _requestId;
    private final String _sessionId;
    public JSONObject initiator;
    public String type;

    public NetworkTracker(@NonNull String str) {
        this.type = "Other";
        this._sessionId = str;
        this._requestId = RVLLog.generateID("NetReq");
        setInitiatorWithType("other");
    }

    public NetworkTracker(@NonNull String str, @Nullable String str2) {
        this.type = "Other";
        this._sessionId = str;
        if (TextUtils.isEmpty(str2)) {
            this._requestId = RVLLog.generateID("NetReq");
        } else {
            this._requestId = str2;
        }
        setInitiatorWithType("other");
    }

    public void setInitiatorWithType(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        this.initiator = jSONObject;
        try {
            jSONObject.put("type", str);
        } catch (JSONException unused) {
        }
    }

    public String getRequestId() {
        return this._requestId;
    }

    public static void setLoader(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4) {
        if (!Inspector.connected() || TextUtils.isEmpty(str)) {
            return;
        }
        InspectorNativeAgent.networkSetLoader(str, str2, str3, str4);
    }

    public void requestWillBeSent(NetworkRequest networkRequest) {
        if (!Inspector.connected() || networkRequest == null) {
            return;
        }
        InspectorNativeAgent.networkRequestWillBeSent(this._sessionId, this._requestId, this.type, this.initiator, networkRequest);
    }

    public void requestServedFromCache() {
        if (Inspector.connected()) {
            InspectorNativeAgent.networkRequestServedFromCache(this._sessionId, this._requestId);
        }
    }

    public void redirectResponseReceived(@NonNull NetworkResponse networkResponse) {
        if (!Inspector.connected() || networkResponse == null) {
            return;
        }
        InspectorNativeAgent.networkRedirectResponseReceived(this._sessionId, this._requestId, networkResponse);
    }

    public void responseReceived(@NonNull NetworkResponse networkResponse) {
        if (!Inspector.connected() || networkResponse == null) {
            return;
        }
        InspectorNativeAgent.networkResponseReceived(this._sessionId, this._requestId, this.type, networkResponse);
    }

    public void dataReceived(@NonNull byte[] bArr) {
        if (!Inspector.connected() || bArr == null) {
            return;
        }
        InspectorNativeAgent.networkDataReceived(this._sessionId, this._requestId, bArr, 0L);
    }

    public void dataReceived(@NonNull byte[] bArr, long j) {
        if (!Inspector.connected() || bArr == null) {
            return;
        }
        InspectorNativeAgent.networkDataReceived(this._sessionId, this._requestId, bArr, j);
    }

    public void loadingFinished() {
        if (Inspector.connected()) {
            InspectorNativeAgent.networkLoadingFinished(this._sessionId, this._requestId, 0, 0L);
        }
    }

    public void loadingFinished(int i, long j) {
        if (Inspector.connected()) {
            InspectorNativeAgent.networkLoadingFinished(this._sessionId, this._requestId, i, j);
        }
    }

    public void loadingFailed(@NonNull String str) {
        if (Inspector.connected()) {
            InspectorNativeAgent.networkLoadingFailed(this._sessionId, this._requestId, this.type, str, null, 0L);
        }
    }

    public void loadingFailed(@NonNull String str, @Nullable JSONObject jSONObject, long j) {
        if (Inspector.connected()) {
            InspectorNativeAgent.networkLoadingFailed(this._sessionId, this._requestId, this.type, str, jSONObject, j);
        }
    }
}
