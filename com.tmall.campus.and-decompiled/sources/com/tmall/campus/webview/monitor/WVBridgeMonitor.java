package com.tmall.campus.webview.monitor;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mtopsdk.security.util.SignConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WVBridgeMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/webview/monitor/WVBridgeMonitor;", "", "Lcom/tmall/campus/webview/monitor/IBridgeCallbackMonitor;", "callbackMonitor", "", "registerCallbackMonitor", "(Lcom/tmall/campus/webview/monitor/IBridgeCallbackMonitor;)V", "Lcom/tmall/campus/webview/monitor/WVMethodContext;", "methodContext", "onBridgeRequest", "(Lcom/tmall/campus/webview/monitor/WVMethodContext;)V", "", SignConstants.MIDDLE_PARAM_REQUEST_ID, "callback", "", "success", "onBridgeCallback", "(Ljava/lang/String;Ljava/lang/String;Z)V", "", "callbackMonitorSet", "Ljava/util/Set;", "Lcom/tmall/campus/webview/monitor/IBridgeRequestMonitor;", "requestMonitorSet", "", "wvContextMap", "Ljava/util/Map;", "<init>", "()V", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWVBridgeMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WVBridgeMonitor.kt\ncom/tmall/campus/webview/monitor/WVBridgeMonitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public final class WVBridgeMonitor {

    @NotNull
    public static final WVBridgeMonitor INSTANCE = new WVBridgeMonitor();

    @NotNull
    public static final Set<IBridgeCallbackMonitor> callbackMonitorSet = new LinkedHashSet();

    @NotNull
    public static final Set<IBridgeRequestMonitor> requestMonitorSet = new LinkedHashSet();

    @NotNull
    public static final Map<String, WVMethodContext> wvContextMap = new LinkedHashMap();

    public final void registerCallbackMonitor(@NotNull IBridgeCallbackMonitor callbackMonitor) {
        Intrinsics.checkNotNullParameter(callbackMonitor, "callbackMonitor");
        Set<IBridgeCallbackMonitor> set = callbackMonitorSet;
        if (set.contains(callbackMonitor)) {
            return;
        }
        set.add(callbackMonitor);
    }

    public final void onBridgeRequest(@Nullable WVMethodContext methodContext) {
        if (methodContext == null) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this) {
            try {
                Map<String, WVMethodContext> map = wvContextMap;
                String token = methodContext.token;
                Intrinsics.checkNotNullExpressionValue(token, "token");
                map.put(token, methodContext);
                Set<IBridgeRequestMonitor> set = requestMonitorSet;
                if (set.isEmpty()) {
                    return;
                }
                Iterator<IBridgeRequestMonitor> it = set.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(it.next());
                }
                Unit unit = Unit.INSTANCE;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    ((IBridgeRequestMonitor) it2.next()).onRequest(methodContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onBridgeCallback(@NotNull String requestId, @NotNull String callback, boolean success) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this) {
            try {
                WVMethodContext wVMethodContextRemove = wvContextMap.remove(requestId);
                if (wVMethodContextRemove == null) {
                    return;
                }
                Iterator<IBridgeCallbackMonitor> it = callbackMonitorSet.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(it.next());
                }
                Unit unit = Unit.INSTANCE;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    ((IBridgeCallbackMonitor) it2.next()).onCallback(wVMethodContextRemove, callback, success);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
