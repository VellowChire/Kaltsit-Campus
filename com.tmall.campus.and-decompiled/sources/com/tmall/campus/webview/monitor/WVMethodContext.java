package com.tmall.campus.webview.monitor;

import android.os.SystemClock;
import android.taobao.windvane.jsbridge.WVCallMethodContext;
import com.taobao.android.ultron.datamodel.util.TimeTrace;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WVMethodContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/webview/monitor/WVMethodContext;", "Landroid/taobao/windvane/jsbridge/WVCallMethodContext;", "", "calculateDuration", "()J", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "url", "Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", TimeTrace.STAGE_NETWORK, "J", "<init>", "()V", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WVMethodContext extends WVCallMethodContext {
    public final long requestTime = SystemClock.elapsedRealtime();

    @Nullable
    public String url;

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    public final long calculateDuration() {
        return SystemClock.elapsedRealtime() - this.requestTime;
    }

    @NotNull
    public String toString() {
        return "WVMethodContext{url='" + this.url + "', method=" + this.method + ", objectName='" + this.objectName + "', methodName='" + this.methodName + "', params='" + this.params + "', token='" + this.token + "'}";
    }
}
