package com.kwad.components.offline.api.core.network.model;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.network.EmptyResultData;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.response.model.BaseResultData;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CommonOfflineCompoResultData extends BaseOfflineCompoResultData {
    private static final int CODE_RESULT_OK = 1;
    private static final long serialVersionUID = 7464537023322307192L;
    public String cookie;
    public String errorMsg;
    public String extra;
    public boolean hasAd;
    public long llsid;
    private boolean mKeepOriginResponse;
    public JSONObject originResponseData;
    public int result;
    private boolean mNotifyFailOnResultError = true;
    private BaseResultData mBaseResultData = new EmptyResultData();

    public boolean isDataEmpty() {
        return false;
    }

    public void parseJson(@Nullable JSONObject jSONObject) {
        Object obj;
        String responseData;
        if (jSONObject == null) {
            return;
        }
        if (this.mBaseResultData == null) {
            this.mBaseResultData = new EmptyResultData();
        }
        this.mBaseResultData.parseJson(jSONObject);
        BaseResultData baseResultData = this.mBaseResultData;
        this.llsid = baseResultData.llsid;
        this.result = baseResultData.result;
        this.hasAd = baseResultData.hasAd;
        this.errorMsg = baseResultData.errorMsg;
        this.extra = baseResultData.extra;
        this.cookie = baseResultData.cookie;
        if (this.mKeepOriginResponse) {
            this.originResponseData = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objNextValue = null;
                try {
                    obj = jSONObject.get(next);
                } catch (JSONException unused) {
                    obj = null;
                }
                if ((obj instanceof String) && (responseData = C14538d.getResponseData((String) obj)) != null) {
                    try {
                        objNextValue = new JSONTokener(responseData).nextValue();
                    } catch (JSONException unused2) {
                    }
                }
                if (objNextValue != null) {
                    try {
                        this.originResponseData.put(next, objNextValue);
                    } catch (JSONException unused3) {
                    }
                } else {
                    this.originResponseData.put(next, obj);
                }
            }
        }
    }

    public JSONObject toJson() {
        BaseResultData baseResultData = this.mBaseResultData;
        return baseResultData == null ? new JSONObject() : baseResultData.toJson();
    }

    public boolean isResultOk() {
        return this.result == 1;
    }

    public boolean hasData() {
        return this.hasAd;
    }

    public void setKeepOriginResponse(boolean z) {
        this.mKeepOriginResponse = z;
    }

    public void setNotifyFailOnResultError(boolean z) {
        this.mNotifyFailOnResultError = z;
    }

    public boolean notifyFailOnResultError() {
        return this.mNotifyFailOnResultError;
    }
}
