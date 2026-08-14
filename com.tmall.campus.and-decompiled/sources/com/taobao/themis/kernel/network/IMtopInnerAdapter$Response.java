package com.taobao.themis.kernel.network;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMtopInnerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class IMtopInnerAdapter$Response implements Serializable {

    @Nullable
    private JSONObject data;

    @Nullable
    private String errorCode;

    @Nullable
    private String errorMsg;

    @Nullable
    private Map<String, ? extends List<String>> headers;

    @Nullable
    private byte[] rawData;
    private boolean success;

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }

    @Nullable
    public final String getErrorCode() {
        return this.errorCode;
    }

    public final void setErrorCode(@Nullable String str) {
        this.errorCode = str;
    }

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final void setErrorMsg(@Nullable String str) {
        this.errorMsg = str;
    }

    @Nullable
    public final JSONObject getData() {
        return this.data;
    }

    public final void setData(@Nullable JSONObject jSONObject) {
        this.data = jSONObject;
    }

    @Nullable
    public final byte[] getRawData() {
        return this.rawData;
    }

    public final void setRawData(@Nullable byte[] bArr) {
        this.rawData = bArr;
    }

    @Nullable
    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final void setHeaders(@Nullable Map<String, ? extends List<String>> map) {
        this.headers = map;
    }
}
