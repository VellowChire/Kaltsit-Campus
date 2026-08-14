package com.tmall.campus.bizwebview.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.widget.AIAssistantWidgetProvider2x2;
import com.tmall.campus.community.widget.AIAssistantWidgetProvider4x2;
import com.tmall.campus.community.widget.AIFortuneWidgetProvider;
import com.tmall.campus.p1499ui.appwidget.AppWidgetHelper;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.campus.webview.annotations.Version;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: WidgetJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J$\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002J&\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\u0012\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\u0013\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/WidgetJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "addWidget", "", "params", "", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "addWidgetBySystem", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "widgetClassName", "checkWidgetExist", "", "className", IMUSWeexWatchAdapter.RECORD_EXECUTE, "action", "isWidgetAdded", "saveDataForWidget", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWidgetJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetJsBridge.kt\ncom/tmall/campus/bizwebview/plugin/WidgetJsBridge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,167:1\n1855#2,2:168\n*S KotlinDebug\n*F\n+ 1 WidgetJsBridge.kt\ncom/tmall/campus/bizwebview/plugin/WidgetJsBridge\n*L\n70#1:168,2\n*E\n"})
public final class WidgetJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 104792645) {
                if (iHashCode != 1192560998) {
                    if (iHashCode == 1933704594 && action.equals("isWidgetAdded")) {
                        isWidgetAdded(params, callback);
                        return true;
                    }
                } else if (action.equals("saveDataForWidget")) {
                    saveDataForWidget(params, callback);
                    return true;
                }
            } else if (action.equals("addWidget")) {
                addWidget(params, callback);
                return true;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void isWidgetAdded(String params, WVCallBackContext callback) {
        boolean zCheckWidgetExist;
        IWVWebView webview;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        if (context == null) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
                return;
            }
            return;
        }
        if (params == null || StringsKt__StringsJVMKt.isBlank(params)) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            List<String> array = JSON.parseArray(new JSONObject(params).getJSONArray("widgetTypeList").toString(), String.class);
            List list = array;
            if (list != null && !list.isEmpty()) {
                Intrinsics.checkNotNull(array);
                boolean z = false;
                for (String str : array) {
                    if (str != null) {
                        int iHashCode = str.hashCode();
                        if (iHashCode != -1491158195) {
                            if (iHashCode == -319419889) {
                                if (str.equals("AI_ASSISTANT_SMALL")) {
                                    zCheckWidgetExist = checkWidgetExist(context, Reflection.getOrCreateKotlinClass(AIAssistantWidgetProvider2x2.class).getQualifiedName());
                                }
                            } else {
                                zCheckWidgetExist = (iHashCode == 121407036 && str.equals("AI_FORTUNE_TELLING")) ? checkWidgetExist(context, Reflection.getOrCreateKotlinClass(AIFortuneWidgetProvider.class).getQualifiedName()) : true;
                            }
                        } else if (str.equals("AI_ASSISTANT_MEDIUM")) {
                            zCheckWidgetExist = checkWidgetExist(context, Reflection.getOrCreateKotlinClass(AIAssistantWidgetProvider4x2.class).getQualifiedName());
                        }
                    }
                    z |= zCheckWidgetExist;
                }
                jSONObject.put("added", z);
                WindVaneExtensionsKt.safeSuccess(callback, jSONObject);
                return;
            }
            WindVaneExtensionsKt.safeError(callback, (String) null);
        } catch (Exception e) {
            WindVaneExtensionsKt.safeError(callback, e.getMessage());
        }
    }

    public final boolean checkWidgetExist(Context context, String className) {
        if (className == null || StringsKt__StringsJVMKt.isBlank(className)) {
            return false;
        }
        return AppWidgetHelper.INSTANCE.isAppWidgetExist(context, className);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0089 A[Catch: Exception -> 0x005a, TRY_LEAVE, TryCatch #0 {Exception -> 0x005a, blocks: (B:16:0x0021, B:18:0x002f, B:25:0x0043, B:28:0x004c, B:31:0x005c, B:33:0x0064, B:34:0x0072, B:37:0x007b, B:38:0x0089), top: B:45:0x0021 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addWidget(String params, WVCallBackContext callback) {
        IWVWebView webview;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        if (context == null) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
                return;
            }
            return;
        }
        if (params == null || StringsKt__StringsJVMKt.isBlank(params)) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            return;
        }
        try {
            String string = new JSONObject(params).getString("widgetType");
            if (string == null) {
                WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            } else {
                int iHashCode = string.hashCode();
                if (iHashCode != -1491158195) {
                    if (iHashCode != -319419889) {
                        if (iHashCode == 121407036 && string.equals("AI_FORTUNE_TELLING")) {
                            addWidgetBySystem(context, Reflection.getOrCreateKotlinClass(AIFortuneWidgetProvider.class).getQualifiedName(), callback);
                        } else {
                            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
                        }
                    } else if (string.equals("AI_ASSISTANT_SMALL")) {
                        addWidgetBySystem(context, Reflection.getOrCreateKotlinClass(AIAssistantWidgetProvider2x2.class).getQualifiedName(), callback);
                    }
                } else if (string.equals("AI_ASSISTANT_MEDIUM")) {
                    addWidgetBySystem(context, Reflection.getOrCreateKotlinClass(AIAssistantWidgetProvider4x2.class).getQualifiedName(), callback);
                } else {
                    WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
                }
            }
        } catch (Exception e) {
            WindVaneExtensionsKt.safeError(callback, e.getMessage());
        }
    }

    public final void addWidgetBySystem(Context context, String widgetClassName, WVCallBackContext callback) {
        if (widgetClassName == null || StringsKt__StringsJVMKt.isBlank(widgetClassName)) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
            }
        } else {
            AppWidgetHelper.INSTANCE.addAppWidget(context, widgetClassName);
            if (callback != null) {
                WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
            }
        }
    }

    public final void saveDataForWidget(String params, WVCallBackContext callback) {
        IWVWebView webview;
        if (((callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext()) == null) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
                return;
            }
            return;
        }
        if (params == null || StringsKt__StringsJVMKt.isBlank(params)) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(params);
            String string = jSONObject.getString("key");
            String string2 = jSONObject.getString("value");
            if (string != null && !StringsKt__StringsJVMKt.isBlank(string) && string2 != null && !StringsKt__StringsJVMKt.isBlank(string2)) {
                KVPreferences kVPreferences = KVPreferences.INSTANCE;
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNull(string2);
                kVPreferences.put(string, string2);
                WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                return;
            }
            WVResult RET_PARAM_ERR = WVResult.RET_PARAM_ERR;
            Intrinsics.checkNotNullExpressionValue(RET_PARAM_ERR, "RET_PARAM_ERR");
            WindVaneExtensionsKt.safeError(callback, RET_PARAM_ERR);
        } catch (Exception e) {
            WindVaneExtensionsKt.safeError(callback, e.getMessage());
        }
    }
}
