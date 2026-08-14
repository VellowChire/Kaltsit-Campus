package com.taobao.themis.web.runtime;

import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class WebViewInitDataInterface implements Serializable {
    private final JSONObject mInitData;

    public WebViewInitDataInterface(JSONObject jSONObject) {
        this.mInitData = jSONObject;
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public String getInitData() {
        try {
            return this.mInitData.toJSONString();
        } catch (Exception unused) {
            return "";
        }
    }
}
