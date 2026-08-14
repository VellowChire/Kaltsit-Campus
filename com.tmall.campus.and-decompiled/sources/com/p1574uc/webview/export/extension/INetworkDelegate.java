package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.export.WebView;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class INetworkDelegate implements IExtender {
    public static final int OBSERVE_ALL = 7;
    public static final int OBSERVE_DEFAULT = 3;
    public static final int OBSERVE_FINISH = 4;
    public static final int OBSERVE_NONE = 0;
    public static final int OBSERVE_REQUEST = 1;
    public static final int OBSERVE_RESPONSE = 2;

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static abstract class IRequestData implements IExtender {
        public abstract Map<String, String> getExtraInfo();

        public abstract Map<String, String> getHeaders();

        public abstract String getMethod();

        public abstract String getUrl();

        @Override // com.p1574uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public abstract void removeHeader(String str);

        public abstract void setExtraInfo(String str, String str2);

        public abstract void setHeader(String str, String str2);

        public abstract void setUrl(String str);
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static abstract class IResponseData implements IExtender {
        public abstract Map<String, String> getExtraInfo();

        public abstract String[] getHeaderNames();

        public abstract String[] getHeaderValues();

        public abstract Map<String, String> getHeaders();

        public abstract int getStatusCode();

        public abstract String getUrl();

        @Override // com.p1574uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public abstract void setExtraInfo(String str, String str2);

        public abstract void setHeader(String str, String str2);
    }

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    @Deprecated
    public void onBeforeSendRequest(IRequestData iRequestData) {
    }

    @Deprecated
    public void onCompleted(String str, Map<String, String> map) {
    }

    @Deprecated
    public void onError(String str, int i, Map<String, String> map) {
    }

    @Deprecated
    public void onResponseReceived(IResponseData iResponseData) {
    }

    public void onBeforeSendRequest(WebView webView, IRequestData iRequestData) {
        onBeforeSendRequest(iRequestData);
    }

    public void onResponseReceived(WebView webView, IResponseData iResponseData) {
        onResponseReceived(iResponseData);
    }

    public void onCompleted(WebView webView, String str, Map<String, String> map) {
        onCompleted(str, map);
    }

    public void onError(WebView webView, String str, int i, Map<String, String> map) {
        onError(str, i, map);
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile INetworkDelegate sInstance;

        public static void set(int i, INetworkDelegate iNetworkDelegate) {
            try {
                Sdk2CoreHost.impl().setNetworkDelegate(i, iNetworkDelegate);
                sInstance = iNetworkDelegate;
            } catch (Throwable th) {
                Log.m81522w("NetworkDelegate", "set failed", th);
            }
        }

        public static INetworkDelegate get() {
            return sInstance;
        }
    }
}
