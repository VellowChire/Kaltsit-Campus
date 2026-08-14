package com.tmall.campus.bizwebview.plugin;

import android.app.Activity;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.view.View;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.R$id;
import com.tmall.campus.webview.annotations.Version;
import com.tmall.campus.webview.base.BaseWebViewFragment;
import com.tmall.campus.webview.base.WebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: CampusWebAppJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/CampusWebAppJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CampusWebAppJsBridge extends WVApiPlugin {
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f5  */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        Logger.d$default(Logger.INSTANCE, "CampusWebApp", "execute: " + action, null, 4, null);
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1359487137) {
                if (iHashCode != -902144318) {
                    if (iHashCode == 799862101 && action.equals("setNaviBarHidden")) {
                        Activity top2 = ActivityStack.INSTANCE.getTop();
                        if (top2 instanceof WebViewActivity) {
                            try {
                                if (params == null) {
                                    params = "";
                                }
                                ((WebViewActivity) top2).setNaviBarHidden(new JSONObject(params).getBoolean("hidden"));
                                if (callback != null) {
                                    WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                                }
                            } catch (Exception unused) {
                                if (callback != null) {
                                    WindVaneExtensionsKt.safeError$default(callback, null, 1, null);
                                }
                            }
                        } else if (callback != null) {
                            WindVaneExtensionsKt.safeError$default(callback, null, 1, null);
                        }
                    }
                } else if (action.equals("setStatusBarMode")) {
                    Activity top3 = ActivityStack.INSTANCE.getTop();
                    if (top3 instanceof WebViewActivity) {
                        try {
                            if (params == null) {
                                params = "";
                            }
                            String string = new JSONObject(params).getString(Constants.KEY_MODE);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            ((WebViewActivity) top3).setStatusBarMode(string);
                            if (callback != null) {
                                WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                            }
                        } catch (Exception unused2) {
                            if (callback != null) {
                                WindVaneExtensionsKt.safeError$default(callback, null, 1, null);
                            }
                        }
                    } else if (callback != null) {
                        WindVaneExtensionsKt.safeError$default(callback, null, 1, null);
                    }
                }
            } else if (action.equals("hideLoadingView")) {
                Object webview = callback != null ? callback.getWebview() : null;
                View view = webview instanceof View ? (View) webview : null;
                Object tag = view != null ? view.getTag(R$id.container) : null;
                if (tag instanceof BaseWebViewFragment) {
                    BaseWebViewFragment baseWebViewFragment = (BaseWebViewFragment) tag;
                    if (Intrinsics.areEqual(baseWebViewFragment.getLoadType(), "backToSchool")) {
                        baseWebViewFragment.hideBackToSchool();
                    } else {
                        baseWebViewFragment.hideLoading();
                    }
                }
                if (callback != null) {
                    WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                }
            }
        } else if (callback != null) {
            WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        }
        return true;
    }
}
