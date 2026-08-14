package com.p1574uc.webview.export;

import com.baidu.mobads.sdk.internal.C5750cb;
import com.p1574uc.webview.base.annotations.Api;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class WebResourceResponse {
    private InputStream mData;
    private String mEncoding;
    private Map<String, String> mHeaders;
    private String mMimeType;
    private String mReasonPhrase;
    private int mStatusCode;

    public boolean isRedirect() {
        return false;
    }

    public WebResourceResponse(String str, String str2, InputStream inputStream) {
        this.mMimeType = str;
        this.mEncoding = str2;
        this.mData = inputStream;
        this.mReasonPhrase = C5750cb.f21390k;
        this.mStatusCode = 200;
    }

    public WebResourceResponse(String str, String str2, int i, String str3, Map<String, String> map, InputStream inputStream) {
        this(str, str2, inputStream);
        setStatusCodeAndReasonPhrase(i, str3);
        setResponseHeaders(map);
    }

    public void setMimeType(String str) {
        this.mMimeType = str;
    }

    public String getMimeType() {
        return this.mMimeType;
    }

    public void setEncoding(String str) {
        this.mEncoding = str;
    }

    public String getEncoding() {
        return this.mEncoding;
    }

    public void setData(InputStream inputStream) {
        this.mData = inputStream;
    }

    public InputStream getData() {
        return this.mData;
    }

    public String getReasonPhrase() {
        return this.mReasonPhrase;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public void setStatusCodeAndReasonPhrase(int i, String str) {
        this.mReasonPhrase = str;
        this.mStatusCode = i;
    }

    public Map<String, String> getResponseHeaders() {
        return this.mHeaders;
    }

    public void setResponseHeaders(Map<String, String> map) {
        this.mHeaders = map;
    }
}
