package com.taobao.android.weex_ability.windvane;

import android.content.Context;
import android.taobao.windvane.webview.IWVWebView;
import android.view.View;
import android.webkit.ValueCallback;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.MUSInstance;

/* JADX INFO: loaded from: classes6.dex */
public class WXWindVaneWebView implements IWVWebView {
    private static final String TAG = "WXWindVaneWebView";
    private String mDataOnActive = null;
    private MUSInstance mMusInstance;

    @Override // android.taobao.windvane.webview.IWVWebView
    public boolean _post(Runnable runnable) {
        return false;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void addJsObject(String str, Object obj) {
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public boolean back() {
        return false;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void clearCache() {
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void evaluateJavascript(String str) {
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public Object getJsObject(String str) {
        return null;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void hideLoadingView() {
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void loadUrl(String str) {
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void refresh() {
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void setUserAgentString(String str) {
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void showLoadingView() {
    }

    public WXWindVaneWebView(MUSInstance mUSInstance) {
        this.mMusInstance = mUSInstance;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public String getUrl() {
        MUSInstance mUSInstance = this.mMusInstance;
        if (mUSInstance instanceof MUSDKInstance) {
            return ((MUSDKInstance) mUSInstance).getInstanceEnv("bundleUrl");
        }
        return null;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void fireEvent(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = (JSONObject) JSON.parse(str2);
        for (String str3 : jSONObject2.keySet()) {
            jSONObject.put(str3, (Object) jSONObject2.getString(str3));
        }
        this.mMusInstance.sendInstanceMessage(str, jSONObject);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public String getDataOnActive() {
        return this.mDataOnActive;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void setDataOnActive(String str) {
        this.mDataOnActive = str;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public View getView() {
        return this.mMusInstance.getRenderRoot();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public Context getContext() {
        MUSInstance mUSInstance = this.mMusInstance;
        return mUSInstance == null ? MUSEnvironment.getApplication() : mUSInstance.getUIContext();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public String getUserAgentString() {
        return MUSEnvironment.getConfig("system", "userAgent");
    }

    public void destroy() {
        this.mMusInstance = null;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public Context _getContext() {
        return getContext();
    }

    public MUSInstance getMusInstance() {
        return this.mMusInstance;
    }
}
