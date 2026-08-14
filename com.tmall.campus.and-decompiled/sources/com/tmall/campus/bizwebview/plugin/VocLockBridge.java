package com.tmall.campus.bizwebview.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IWVWebView;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VocLockBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J&\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\u0010\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/VocLockBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "activate", "", RemoteMessageConst.MessageBody.PARAM, "", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "battery", "disconnect", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", DXBindingXConstant.RESET, "params", "unlock", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VocLockBridge extends WVApiPlugin {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String param, @Nullable WVCallBackContext callback) {
        Log.d("VocLockJsBridge", "execute: action: " + action);
        if (action != null) {
            switch (action.hashCode()) {
                case -1655974669:
                    if (action.equals("activate")) {
                        activate(param, callback);
                        return true;
                    }
                    break;
                case -840442044:
                    if (action.equals("unlock")) {
                        unlock(param, callback);
                        return true;
                    }
                    break;
                case -331239923:
                    if (action.equals("battery")) {
                        battery(param, callback);
                        return true;
                    }
                    break;
                case 108404047:
                    if (action.equals(DXBindingXConstant.RESET)) {
                        reset(param, callback);
                        return true;
                    }
                    break;
                case 530405532:
                    if (action.equals("disconnect")) {
                        disconnect(callback);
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

    public final void unlock(String param, WVCallBackContext callback) {
        IWVWebView webview;
        Context context;
        if (callback == null || (webview = callback.getWebview()) == null || (context = webview.getContext()) == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new VocLockBridge$unlock$1$1(param, callback, context, null), 3, (Object) null);
    }

    public final void activate(String param, WVCallBackContext callback) {
        IWVWebView webview;
        Context context;
        if (callback == null || (webview = callback.getWebview()) == null || (context = webview.getContext()) == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new VocLockBridge$activate$1$1(param, callback, context, null), 3, (Object) null);
    }

    public final void reset(String params, WVCallBackContext callback) {
        IWVWebView webview;
        Context context;
        if (callback == null || (webview = callback.getWebview()) == null || (context = webview.getContext()) == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new VocLockBridge$reset$1$1(params, callback, context, null), 3, (Object) null);
    }

    public final void battery(String param, WVCallBackContext callback) {
        IWVWebView webview;
        Context context;
        if (callback == null || (webview = callback.getWebview()) == null || (context = webview.getContext()) == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new VocLockBridge$battery$1$1(param, callback, context, null), 3, (Object) null);
    }

    private final void disconnect(WVCallBackContext callback) {
        IWVWebView webview;
        Context context;
        if (callback == null || (webview = callback.getWebview()) == null || (context = webview.getContext()) == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new VocLockBridge$disconnect$1$1(callback, null), 3, (Object) null);
    }
}
