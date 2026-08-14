package com.taobao.zcache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ResourceRequest {
    public Map<String, String> _header;
    public String _referrer;
    public RequestType _requestType;
    public String _traceId;
    public final String _url;

    public ResourceRequest(@NonNull String str) {
        this._referrer = null;
        this._header = null;
        this._traceId = null;
        this._requestType = RequestType.Normal;
        this._url = str;
    }

    public ResourceRequest(@NonNull String str, @Nullable Map<String, String> map) {
        this._referrer = null;
        this._header = null;
        this._traceId = null;
        this._requestType = RequestType.Normal;
        this._url = str;
        this._header = map;
    }

    public String getUrl() {
        return this._url;
    }

    public String getReferrer() {
        return this._referrer;
    }

    public Map<String, String> getHeader() {
        return this._header;
    }

    public String getTraceId() {
        return this._traceId;
    }

    public RequestType getRequestType() {
        return this._requestType;
    }

    public void setRequestType(@Nullable RequestType requestType) {
        this._requestType = requestType;
    }
}
