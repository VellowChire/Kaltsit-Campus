package com.tmall.campus.webview;

import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.embed.WVEVManager;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSON;
import com.tmall.campus.webview.annotations.Version;
import com.tmall.campus.webview.utils.WVPluginUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.security.util.SignConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WVBridgeContainer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0007J\b\u0010\u000f\u001a\u00020\u0006H\u0007J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0007R\u0011\u0010\u0005\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/webview/WVBridgeContainer;", "", "webView", "Landroid/taobao/windvane/webview/IWVWebView;", "(Landroid/taobao/windvane/webview/IWVWebView;)V", SignConstants.MIDDLE_PARAM_ENV, "", "getEnv", "()Ljava/lang/String;", "version", "", "getVersion", "()I", "getEmbedViewVersion", "viewName", "getPluginList", "getPluginVersion", "pluginName", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WVBridgeContainer {

    @NotNull
    public final IWVWebView webView;

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public final int getVersion() {
        return 1;
    }

    public WVBridgeContainer(@NotNull IWVWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public final int getPluginVersion(@Nullable String pluginName) {
        Version version;
        if (TextUtils.isEmpty(pluginName)) {
            return 0;
        }
        try {
            Object jsObject = this.webView.getJsObject(pluginName);
            if (jsObject == null) {
                return 0;
            }
            version = (Version) jsObject.getClass().getAnnotation(Version.class);
        } catch (Exception e) {
            e.printStackTrace();
            version = null;
        }
        if (version != null) {
            return version.value();
        }
        return 1;
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    @NotNull
    public final String getPluginList() {
        String jSONString = JSON.toJSONString(WVPluginUtils.INSTANCE.getPluginList(this.webView));
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        return jSONString;
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public final int getEmbedViewVersion(@Nullable String viewName) {
        WVEVManager.WVEmbedViewInfo ev;
        Class<?> clsLoadClass;
        if (TextUtils.isEmpty(viewName) || (ev = WVEVManager.getEv(viewName)) == null) {
            return 0;
        }
        ClassLoader classLoader = ev.getClassLoader();
        try {
            if (classLoader == null) {
                clsLoadClass = Class.forName(ev.getClassName());
            } else {
                clsLoadClass = classLoader.loadClass(ev.getClassName());
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            clsLoadClass = null;
        }
        Version version = clsLoadClass != null ? (Version) clsLoadClass.getAnnotation(Version.class) : null;
        if (version != null) {
            return version.value();
        }
        return 1;
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    @NotNull
    public final String getEnv() {
        String strName;
        EnvEnum envEnum = GlobalConfig.env;
        return (envEnum == null || (strName = envEnum.name()) == null) ? "" : strName;
    }
}
