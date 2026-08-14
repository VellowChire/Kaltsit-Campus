package com.taobao.themis.kernel.metaInfo.appinfo.core.result;

import com.alibaba.ariver.resource.api.models.AppModel;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.metaInfo.appinfo.core.AppInfoStrategy;

/* JADX INFO: loaded from: classes7.dex */
public class AppInfoResult {
    public AppModel data;
    public String errorCode;
    public JSONObject errorInfo;
    public String errorMsg;
    public AppInfoStrategy strategy;
    public boolean success;

    public AppModel getData() {
        return this.data;
    }

    public AppInfoResult setData(AppModel appModel) {
        this.data = appModel;
        return this;
    }

    public AppInfoResult setStrategy(AppInfoStrategy appInfoStrategy) {
        this.strategy = appInfoStrategy;
        return this;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public AppInfoResult setErrorCode(String str) {
        this.errorCode = str;
        return this;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public AppInfoResult setErrorMsg(String str) {
        this.errorMsg = str;
        return this;
    }

    public JSONObject getErrorInfo() {
        return this.errorInfo;
    }

    public AppInfoResult setErrorInfo(JSONObject jSONObject) {
        this.errorInfo = jSONObject;
        return this;
    }

    public AppInfoResult(boolean z) {
        this.success = z;
    }
}
