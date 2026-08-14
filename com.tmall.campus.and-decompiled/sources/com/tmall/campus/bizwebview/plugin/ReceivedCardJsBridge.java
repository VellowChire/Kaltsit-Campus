package com.tmall.campus.bizwebview.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IWVWebView;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.p1499ui.bean.CardInfo;
import com.tmall.campus.p1499ui.widget.dialog.CampusCardDialog;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReceivedCardJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/ReceivedCardJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "receivedCard", "", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ReceivedCardJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "receivedCard")) {
            receivedCard(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    public final void receivedCard(String params, WVCallBackContext callback) {
        IWVWebView webview;
        if (params != null) {
            try {
                if (params.length() != 0) {
                    Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
                    AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                    CardInfo cardInfo = (CardInfo) JSON.parseObject(params, CardInfo.class);
                    if (appCompatActivity == null) {
                        if (callback != null) {
                            WindVaneExtensionsKt.safeError$default(callback, "activity is null", null, null, 6, null);
                            return;
                        }
                        return;
                    } else {
                        CampusCardDialog.Companion companion = CampusCardDialog.INSTANCE;
                        Intrinsics.checkNotNull(cardInfo);
                        companion.newInstance(appCompatActivity, cardInfo).show();
                        WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (callback != null) {
                    WindVaneExtensionsKt.safeError(callback, e.getMessage());
                    return;
                }
                return;
            }
        }
        if (callback != null) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
        }
    }
}
