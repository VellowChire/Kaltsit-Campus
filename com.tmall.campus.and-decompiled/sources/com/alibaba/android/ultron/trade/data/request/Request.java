package com.alibaba.android.ultron.trade.data.request;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Request implements Cloneable {
    public String mApiName;
    public String mApiVersion;
    public int mBizId;
    public String mDomain;
    public String mUnitStrategy;
    public boolean mUseWua;
    public boolean mNeedEcode = true;
    public boolean mNeedSession = true;
    public boolean mPostMethod = true;
    public Map<String, String> mParams = new HashMap();
    public Map<String, String> mHeaders = new HashMap();

    public static Request newInstance() {
        return new Request();
    }

    public void mergeRequest(Request request) {
        if (request != null) {
            if (!TextUtils.isEmpty(request.mDomain)) {
                this.mDomain = request.mDomain;
            }
            if (!TextUtils.isEmpty(request.mApiName)) {
                this.mApiName = request.mApiName;
            }
            if (!TextUtils.isEmpty(request.mApiVersion)) {
                this.mApiVersion = request.mApiVersion;
            }
            if (!TextUtils.isEmpty(request.mUnitStrategy)) {
                this.mUnitStrategy = request.mUnitStrategy;
            }
            appendParams(request.getParams());
            appendHeaders(request.getHeaders());
            this.mPostMethod = request.mPostMethod;
            this.mBizId = request.mBizId;
            this.mUseWua = request.mUseWua;
            this.mNeedEcode = request.mNeedEcode;
            this.mNeedSession = request.mNeedSession;
        }
    }

    public Request setApiName(String str) {
        this.mApiName = str;
        return this;
    }

    public Request setApiVersion(String str) {
        this.mApiVersion = str;
        return this;
    }

    public Request setHeaders(Map<String, String> map) {
        this.mHeaders = map;
        return this;
    }

    public Request appendHeaders(Map<String, String> map) {
        if (this.mHeaders != null) {
            if (map != null && !map.isEmpty()) {
                this.mHeaders.putAll(map);
            }
        } else {
            this.mHeaders = map;
        }
        return this;
    }

    public Request setParams(Map<String, String> map) {
        this.mParams = map;
        return this;
    }

    public Request appendParams(Map<String, String> map) {
        if (this.mParams != null && map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    String key = entry.getKey();
                    if ("exParams".equals(key)) {
                        processExparams(this.mParams, entry.getValue());
                    } else {
                        this.mParams.put(key, entry.getValue());
                    }
                }
            }
        } else {
            this.mParams = map;
        }
        return this;
    }

    public final void processExparams(Map<String, String> map, String str) {
        JSONObject jSONObject;
        if (map == null || str == null) {
            return;
        }
        String str2 = map.get("exParams");
        if (TextUtils.isEmpty(str2)) {
            map.put("exParams", str);
            return;
        }
        JSONObject object = null;
        try {
            jSONObject = JSON.parseObject(str2);
            try {
                object = JSON.parseObject(str);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.putAll(object);
        map.put("exParams", jSONObject.toJSONString());
    }

    public String getDomain() {
        return this.mDomain;
    }

    public String getApiName() {
        return this.mApiName;
    }

    public String getApiVersion() {
        return this.mApiVersion;
    }

    public String getUnitStrategy() {
        return this.mUnitStrategy;
    }

    public Map<String, String> getParams() {
        return this.mParams;
    }

    public Map<String, String> getHeaders() {
        return this.mHeaders;
    }

    public boolean isPostMethod() {
        return this.mPostMethod;
    }

    public int getBizId() {
        return this.mBizId;
    }

    public boolean isUseWua() {
        return this.mUseWua;
    }

    public boolean isNeedEcode() {
        return this.mNeedEcode;
    }

    public boolean isNeedSession() {
        return this.mNeedSession;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Request m86916clone() {
        try {
            Request request = (Request) super.clone();
            request.setParams(new HashMap(this.mParams));
            request.setHeaders(new HashMap(this.mHeaders));
            return request;
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return newInstance();
        }
    }
}
