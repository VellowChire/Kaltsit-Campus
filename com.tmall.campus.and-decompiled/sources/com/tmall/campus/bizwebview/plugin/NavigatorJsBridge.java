package com.tmall.campus.bizwebview.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavigatorJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/NavigatorJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NavigatorJsBridge extends WVApiPlugin {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            switch (action.hashCode()) {
                case 3015911:
                    if (action.equals(C3793d.f5690u)) {
                        Navigator.INSTANCE.back(callback);
                        return true;
                    }
                    break;
                case 3127582:
                    if (action.equals("exit")) {
                        Navigator.INSTANCE.exit(callback);
                        return true;
                    }
                    break;
                case 3417674:
                    if (action.equals("open")) {
                        Navigator.INSTANCE.openPage(params, callback);
                        return true;
                    }
                    break;
                case 1789114534:
                    if (action.equals("openSetting")) {
                        Navigator.openSystemPage$default(Navigator.INSTANCE, null, "/system/settings", callback, 1, null);
                        return true;
                    }
                    break;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }
}
