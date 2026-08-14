package com.p1574uc.webview.export;

import android.net.Uri;
import com.p1574uc.webview.base.annotations.Api;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class WebResourceRequest {
    boolean mHasGesture;
    Map<String, String> mHeaders;
    boolean mIsForMainFrame;
    boolean mIsRedirect;
    String mMethod;
    Uri mUri;

    public WebResourceRequest(String str, Map<String, String> map, String str2, boolean z, boolean z2) {
        this.mMethod = str;
        this.mHeaders = map;
        this.mUri = Uri.parse(str2);
        this.mHasGesture = z;
        this.mIsForMainFrame = z2;
    }

    public WebResourceRequest(String str, Map<String, String> map, String str2, boolean z, boolean z2, boolean z3) {
        this.mIsRedirect = z3;
        this.mMethod = str;
        this.mHeaders = map;
        this.mUri = Uri.parse(str2);
        this.mHasGesture = z;
        this.mIsForMainFrame = z2;
    }

    public WebResourceRequest(String str, Map<String, String> map, Uri uri, boolean z, boolean z2) {
        this.mMethod = str;
        this.mHeaders = map;
        this.mUri = uri;
        this.mHasGesture = z;
        this.mIsForMainFrame = z2;
    }

    public WebResourceRequest(String str, String str2, Map<String, String> map) {
        this.mMethod = str;
        this.mHeaders = map;
        this.mUri = Uri.parse(str2);
    }

    public WebResourceRequest(String str, Map<String, String> map) {
        this("Get", str, map);
    }

    public String getMethod() {
        return this.mMethod;
    }

    public void setMethod(String str) {
        this.mMethod = str;
    }

    public Map<String, String> getRequestHeaders() {
        return this.mHeaders;
    }

    public void setRequestHeaders(Map<String, String> map) {
        this.mHeaders = map;
    }

    public Uri getUrl() {
        return this.mUri;
    }

    public void setUrl(String str) {
        this.mUri = Uri.parse(str);
    }

    public void setUrl(Uri uri) {
        this.mUri = uri;
    }

    public boolean hasGesture() {
        return this.mHasGesture;
    }

    public boolean isForMainFrame() {
        return this.mIsForMainFrame;
    }

    public boolean isRedirect() {
        return this.mIsRedirect;
    }

    public String toString() {
        return "method=" + this.mMethod + ",header=" + this.mHeaders + ",uri=" + this.mUri + ",hasGesture=" + this.mHasGesture + ",isForMainFrame=" + this.mIsForMainFrame;
    }
}
