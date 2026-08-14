package com.taobao.android.weex_ability.mtop;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class MtopResult {
    public String callApi;
    private MUSCallback callback;
    private MUSCallback failure;
    private JSONObject fastResult;
    private int instanceId;
    private String retCode;
    private boolean success = false;
    private org.json.JSONObject result = new org.json.JSONObject();
    private String dataString = null;

    public MtopResult(MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        this.callback = mUSCallback;
        this.failure = mUSCallback2;
    }

    public void setDataString(String str) {
        this.dataString = str;
    }

    public void setFastResult(JSONObject jSONObject) {
        this.fastResult = jSONObject;
    }

    public void setData(org.json.JSONObject jSONObject) {
        if (jSONObject != null) {
            this.result = jSONObject;
        }
    }

    public void addData(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.result.put(str, str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void addData(String str, JSONArray jSONArray) {
        if (str == null || jSONArray == null) {
            return;
        }
        try {
            this.result.put(str, jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public String getRetCode() {
        return this.retCode;
    }

    public void setRetCode(String str) {
        this.retCode = str;
    }

    public MUSCallback getCallback() {
        return this.callback;
    }

    public MUSCallback getFailureCallback() {
        return this.failure;
    }

    public org.json.JSONObject getResult() {
        return this.result;
    }

    public String toString() {
        String str = this.dataString;
        return str != null ? str : this.result.toString();
    }

    public JSONObject getFastResult() {
        return this.fastResult;
    }

    public int getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(int i) {
        this.instanceId = i;
    }
}
