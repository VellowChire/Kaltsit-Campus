package com.tmall.campus.webview.monitor;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IBridgeCallbackMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/webview/monitor/IBridgeCallbackMonitor;", "", "onCallback", "", "wvContext", "Lcom/tmall/campus/webview/monitor/WVMethodContext;", "callback", "", "success", "", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface IBridgeCallbackMonitor {
    void onCallback(@NotNull WVMethodContext wvContext, @NotNull String callback, boolean success);
}
