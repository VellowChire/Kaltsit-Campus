package com.tmall.campus.webview;

import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.webview.monitor.WVBridgeMonitor;
import com.tmall.campus.webview.monitor.WVMethodContext;
import com.tmall.campus.webview.mtop.H5LoginStatusDispatcher;
import com.tmall.campus.webview.mtop.MegaJsbInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: WVBridgeEngineDelegate.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002J \u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002J(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0017J\n\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/webview/WVBridgeEngineDelegate;", "Landroid/taobao/windvane/jsbridge/WVBridgeEngine;", "webView", "Landroid/taobao/windvane/webview/IWVWebView;", "(Landroid/taobao/windvane/webview/IWVWebView;)V", "getMethodContext", "Lcom/tmall/campus/webview/monitor/WVMethodContext;", "name", "", RemoteMessageConst.MessageBody.PARAM, "reqId", "url", "injectMegaMtopAccountSite", "nativeCall", "", "version", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WVBridgeEngineDelegate extends WVBridgeEngine {

    @NotNull
    private final IWVWebView webView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WVBridgeEngineDelegate(@NotNull IWVWebView webView) {
        super(webView);
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
    }

    @Override // android.taobao.windvane.jsbridge.WVBridgeEngine
    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public void nativeCall(@NotNull String name, @NotNull String param, @NotNull String reqId, @NotNull String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        Intrinsics.checkNotNullParameter(url, "url");
        WVBridgeMonitor.INSTANCE.onBridgeRequest(getMethodContext(name, param, reqId, url));
        super.nativeCall(name, injectMegaMtopAccountSite(name, param, url), reqId, url);
    }

    private final String injectMegaMtopAccountSite(String name, String param, String url) {
        String lowerCase;
        try {
            if (Intrinsics.areEqual(name, "WVMega.call")) {
                MegaJsbInfo megaJsbInfo = (MegaJsbInfo) JSON.parseObject(param, MegaJsbInfo.class);
                String ability = megaJsbInfo.getAbility();
                if (ability != null) {
                    lowerCase = ability.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (Intrinsics.areEqual(lowerCase, "mtop") && Intrinsics.areEqual(megaJsbInfo.getAction(), "requestData")) {
                    String options = megaJsbInfo.getOptions();
                    if (options == null) {
                        options = "";
                    }
                    JSONObject jSONObject = new JSONObject(options);
                    if (H5LoginStatusDispatcher.useTBLoginStatus(jSONObject.optString("api"), url)) {
                        jSONObject.put("accountSite", "taobao");
                    } else {
                        jSONObject.put("accountSite", "tmall-campus");
                    }
                    megaJsbInfo.setOptions(jSONObject.toString());
                    String jSONString = JSON.toJSONString(megaJsbInfo);
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    return jSONString;
                }
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "WVBridgeEngineDelegate", "injectMegaMtopAccountSite " + e.getMessage(), null, 4, null);
        }
        return param;
    }

    private final WVMethodContext getMethodContext(String name, String param, String reqId, String url) {
        if (TextUtils.isEmpty(name)) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) name, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            return null;
        }
        WVMethodContext wVMethodContext = new WVMethodContext();
        wVMethodContext.objectName = (String) listSplit$default.get(0);
        wVMethodContext.methodName = (String) listSplit$default.get(1);
        wVMethodContext.webview = this.webView;
        wVMethodContext.token = reqId;
        wVMethodContext.params = param;
        wVMethodContext.setUrl(url);
        return wVMethodContext;
    }

    @Override // android.taobao.windvane.jsbridge.WVBridgeEngine
    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    @Nullable
    public String version() {
        return super.version();
    }
}
