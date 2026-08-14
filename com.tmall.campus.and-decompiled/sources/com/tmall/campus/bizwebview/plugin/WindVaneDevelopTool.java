package com.tmall.campus.bizwebview.plugin;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.WVDevelopTool;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.orange.ConfigCenter;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WindVaneDevelopTool.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/WindVaneDevelopTool;", "Landroid/taobao/windvane/jsbridge/api/WVDevelopTool;", "()V", "configCenterData", "", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WindVaneDevelopTool extends WVDevelopTool {
    @Override // android.taobao.windvane.jsbridge.api.WVDevelopTool, android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@NotNull String action, @NotNull String params, @Nullable WVCallBackContext callback) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!Intrinsics.areEqual("configCenterData", action)) {
            return true;
        }
        configCenterData(callback);
        return true;
    }

    public final void configCenterData(WVCallBackContext callback) {
        WVResult wVResult = new WVResult();
        wVResult.setData(ConfigCenter.getInstance().getIndexAndConfigs());
        if (callback != null) {
            callback.success(wVResult);
        }
    }
}
