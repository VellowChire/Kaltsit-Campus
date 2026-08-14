package com.tmall.campus.webview.monitor;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.webview.WebTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HybridMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/webview/monitor/HybridMonitor;", "Lcom/tmall/campus/webview/monitor/IBridgeCallbackMonitor;", "()V", "bridgeMonitor", "", "wvContext", "Lcom/tmall/campus/webview/monitor/WVMethodContext;", "callback", "", "isSuccess", "", "mtopMonitor", "onCallback", "success", "Companion", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class HybridMonitor implements IBridgeCallbackMonitor {
    @Override // com.tmall.campus.webview.monitor.IBridgeCallbackMonitor
    public void onCallback(@NotNull WVMethodContext wvContext, @NotNull String callback, boolean success) {
        Intrinsics.checkNotNullParameter(wvContext, "wvContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Intrinsics.areEqual("MtopWVPlugin.send", wvContext.objectName + '.' + wvContext.methodName)) {
            mtopMonitor(wvContext, callback, success);
        } else {
            bridgeMonitor(wvContext, callback, success);
        }
    }

    public final void bridgeMonitor(WVMethodContext wvContext, String callback, boolean isSuccess) {
        String str = wvContext.objectName;
        if (Intrinsics.areEqual("WVTBUserTrack", str)) {
            return;
        }
        long jCalculateDuration = wvContext.calculateDuration();
        WebTracker webTracker = WebTracker.INSTANCE;
        Intrinsics.checkNotNull(str);
        String methodName = wvContext.methodName;
        Intrinsics.checkNotNullExpressionValue(methodName, "methodName");
        String params = wvContext.params;
        Intrinsics.checkNotNullExpressionValue(params, "params");
        webTracker.reportJSB(str, isSuccess, methodName, params, callback, String.valueOf(jCalculateDuration));
    }

    public final void mtopMonitor(WVMethodContext wvContext, String callback, boolean isSuccess) {
        if (ConfigUtils.readBoolConfig("mtop_bridge_log_enable", true)) {
            String string = JSON.parseObject(wvContext.params).getString("api");
            Logger logger = Logger.INSTANCE;
            String objectName = wvContext.objectName;
            Intrinsics.checkNotNullExpressionValue(objectName, "objectName");
            Intrinsics.checkNotNull(string);
            String params = wvContext.params;
            Intrinsics.checkNotNullExpressionValue(params, "params");
            logger.info("MtopBridge", "send", 0, isSuccess, objectName, string, params, callback, String.valueOf(wvContext.calculateDuration()));
        }
    }
}
