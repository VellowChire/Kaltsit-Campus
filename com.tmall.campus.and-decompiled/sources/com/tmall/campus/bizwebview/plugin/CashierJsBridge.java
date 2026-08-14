package com.tmall.campus.bizwebview.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.cashier.CashierTracker;
import com.tmall.campus.launcher.mtop.CashierRequestRedirect;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: CashierJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/CashierJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "startPay", "", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCashierJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CashierJsBridge.kt\ncom/tmall/campus/bizwebview/plugin/CashierJsBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
public final class CashierJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "startPay")) {
            startPay(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    public final void startPay(String params, WVCallBackContext callback) {
        if (params != null) {
            try {
                if (params.length() != 0) {
                    JSONObject jSONObject = new JSONObject(params);
                    List array = JSON.parseArray(jSONObject.getString("bizOrderIds"), String.class);
                    boolean z = jSONObject.has("showSuccessPage") ? jSONObject.getBoolean("showSuccessPage") : true;
                    String string = jSONObject.has("userSite") ? jSONObject.getString("userSite") : "TAO_BAO";
                    CashierRequestRedirect.redirectToTaoBao(Intrinsics.areEqual(string, "TAO_BAO"));
                    WVCallbackManager.INSTANCE.openUriForResult(getContext(), "/base/cashier", callback, TuplesKt.m86450to("bizOrderIds", array), TuplesKt.m86450to("userSite", string), TuplesKt.m86450to("showSuccessPage", Boolean.valueOf(z)));
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (callback != null) {
                    WindVaneExtensionsKt.safeError(callback, e.getMessage());
                }
                CashierTracker.INSTANCE.warn("startPay", String.valueOf(e.getMessage()));
                return;
            }
        }
        if (callback != null) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
        }
    }
}
