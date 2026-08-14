package com.tmall.campus.weex2.module;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexMethod;
import com.taobao.android.weex.WeexModule;
import com.taobao.android.weex.WeexModuleInterface;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.takuad.insertad.TakuInsertAdManager;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.weex2.WeexActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeexBridgeModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u001c\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u001a\u0010\u000e\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001e\u0010\u0011\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002J\u001c\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\u001c\u0010\u0018\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u001c\u0010\u0019\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/weex2/module/WeexBridgeModule;", "Lcom/taobao/android/weex/WeexModule;", "()V", "navigator", "Lcom/tmall/campus/route/INavigator;", "weexModuleInterface", "Lcom/taobao/android/weex/WeexModuleInterface;", "getAdResource", "", "params", "Lcom/alibaba/fastjson/JSONObject;", "callback", "Lcom/taobao/android/weex/WeexCallback;", "getInsertAdResource", "invokeError", "message", "", "invokeSuccess", "data", "onInit", "moduleName", "api", "onJSThreadDestroy", "onMainThreadDestroy", "open", "uploadSlsInfo", "Companion", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWeexBridgeModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeexBridgeModule.kt\ncom/tmall/campus/weex2/module/WeexBridgeModule\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,250:1\n29#2:251\n*S KotlinDebug\n*F\n+ 1 WeexBridgeModule.kt\ncom/tmall/campus/weex2/module/WeexBridgeModule\n*L\n71#1:251\n*E\n"})
public final class WeexBridgeModule implements WeexModule {

    @NotNull
    private static final String TAG = "WeexBridgeModule";

    @Nullable
    private INavigator navigator;

    @Nullable
    private WeexModuleInterface weexModuleInterface;

    @Override // com.taobao.android.weex.WeexModule
    public void onInit(@Nullable String moduleName, @Nullable WeexModuleInterface api) {
        this.weexModuleInterface = api;
        this.navigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        Logger.d$default(Logger.INSTANCE, TAG, "WeexBridgeModule initialized", null, 4, null);
    }

    @Override // com.taobao.android.weex.WeexModule
    public void onJSThreadDestroy() {
        Logger.d$default(Logger.INSTANCE, TAG, "onJSThreadDestroy", null, 4, null);
    }

    @Override // com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
        Logger.d$default(Logger.INSTANCE, TAG, "onMainThreadDestroy", null, 4, null);
        this.weexModuleInterface = null;
        this.navigator = null;
    }

    @WeexMethod(uiThread = true)
    public final void open(@Nullable JSONObject params, @Nullable WeexCallback callback) {
        String string;
        WeexInstance weexModuleInterface;
        Context context = null;
        if (params != null) {
            try {
                string = params.getString(ContentProviderManager.PROVIDER_URI);
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, TAG, "open error: " + e.getMessage(), null, 4, null);
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                invokeError(callback, message);
                return;
            }
        } else {
            string = null;
        }
        if (string != null && !StringsKt__StringsJVMKt.isBlank(string)) {
            WeexModuleInterface weexModuleInterface2 = this.weexModuleInterface;
            if (weexModuleInterface2 != null && (weexModuleInterface = weexModuleInterface2.getInstance()) != null) {
                context = weexModuleInterface.getContext();
            }
            if (context == null) {
                Logger.e$default(Logger.INSTANCE, TAG, "open: context is null", null, 4, null);
                invokeError(callback, "context is null");
                return;
            }
            Logger.d$default(Logger.INSTANCE, TAG, "open: uri = " + string, null, 4, null);
            INavigator iNavigator = this.navigator;
            if (iNavigator != null) {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                iNavigator.openPage(context, uri);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ContentProviderManager.PROVIDER_URI, (Object) string);
            invokeSuccess(callback, jSONObject);
            return;
        }
        Logger.e$default(Logger.INSTANCE, TAG, "open: uri is null or blank", null, 4, null);
        invokeError(callback, "uri is null or blank");
    }

    @WeexMethod(uiThread = false)
    public final void getAdResource(@Nullable JSONObject params, @Nullable WeexCallback callback) {
        try {
            if (params == null) {
                Logger.e$default(Logger.INSTANCE, TAG, "getAdResource: params is null", null, 4, null);
                invokeError(callback, "params is null");
                return;
            }
            String string = params.getString("node");
            String string2 = params.getString("programNode");
            Logger logger = Logger.INSTANCE;
            Logger.d$default(logger, TAG, "getAdResource: node = " + string + ", programNode = " + string2, null, 4, null);
            String adid$default = CampusAd.getAdid$default(string, string2, null, null, 12, null);
            boolean z = (adid$default == null || StringsKt__StringsJVMKt.isBlank(adid$default)) ? false : true;
            Logger.d$default(logger, TAG, "getAdResource result: adid = " + adid$default + ", hasAdResource = " + z, null, 4, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adResource", Boolean.valueOf(z));
            if (adid$default == null) {
                adid$default = "";
            }
            jSONObject.put("adid", (Object) adid$default);
            invokeSuccess(callback, jSONObject);
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, TAG, "getAdResource error: " + e.getMessage(), null, 4, null);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            invokeError(callback, message);
        }
    }

    @WeexMethod(uiThread = false)
    public final void uploadSlsInfo(@Nullable JSONObject params, @Nullable WeexCallback callback) {
        try {
            if (params == null) {
                Logger.e$default(Logger.INSTANCE, TAG, "uploadSlsInfo: params is null", null, 4, null);
                invokeError(callback, "params is null");
                return;
            }
            String string = params.getString("module");
            String string2 = params.getString("subpoint");
            String string3 = params.getString("eventId");
            if (string != null && !StringsKt__StringsJVMKt.isBlank(string) && string2 != null && !StringsKt__StringsJVMKt.isBlank(string2) && string3 != null && !StringsKt__StringsJVMKt.isBlank(string3)) {
                Intrinsics.checkNotNull(string3);
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string3);
                int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                String string4 = params.getString("arg1");
                String str = "";
                if (string4 == null) {
                    string4 = "";
                }
                String string5 = params.getString("arg2");
                if (string5 == null) {
                    string5 = "";
                }
                String string6 = params.getString("arg3");
                if (string6 != null) {
                    str = string6;
                }
                Logger logger = Logger.INSTANCE;
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNull(string2);
                logger.info(string, string2, iIntValue, true, string4, string5, str);
                invokeSuccess$default(this, callback, null, 2, null);
                return;
            }
            Logger.e$default(Logger.INSTANCE, TAG, "uploadSlsInfo: required params missing", null, 4, null);
            invokeError(callback, "module, subpoint or eventId is missing");
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, TAG, "uploadSlsInfo error: " + e.getMessage(), null, 4, null);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            invokeError(callback, message);
        }
    }

    @WeexMethod(uiThread = true)
    public final void getInsertAdResource(@Nullable JSONObject params, @Nullable WeexCallback callback) {
        WeexInstance weexInstance;
        try {
            if (params == null) {
                Logger.e$default(Logger.INSTANCE, TAG, "getInsertAdResource: params is null", null, 4, null);
                invokeError(callback, "params is null");
                return;
            }
            String string = params.getString("node");
            String string2 = params.getString("programNode");
            Logger logger = Logger.INSTANCE;
            Logger.d$default(logger, TAG, "getInsertAdResource: node = " + string + ", programNode = " + string2, null, 4, null);
            WeakReference<WeexInstance> weexInstanceRef = WeexActivity.INSTANCE.getWeexInstanceRef();
            Context context = (weexInstanceRef == null || (weexInstance = weexInstanceRef.get()) == null) ? null : weexInstance.getContext();
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            if (fragmentActivity == null) {
                Logger.e$default(logger, TAG, "getInsertAdResource: context is null", null, 4, null);
                invokeError(callback, "context is null");
                return;
            }
            String adid$default = CampusAd.getAdid$default(string, null, null, null, 14, null);
            if (adid$default != null && !StringsKt__StringsJVMKt.isBlank(adid$default)) {
                CampusAd.INSTANCE.show(fragmentActivity, null, adid$default, (32 & 8) != 0 ? null : null, (32 & 16) != 0 ? null : fragmentActivity.getSupportFragmentManager(), (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? null : null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adResource", Boolean.TRUE);
                jSONObject.put("adid", (Object) adid$default);
                invokeSuccess(callback, jSONObject);
                return;
            }
            String adid$default2 = CampusAd.getAdid$default(null, string2, null, null, 13, null);
            if (adid$default2 != null && !StringsKt__StringsJVMKt.isBlank(adid$default2)) {
                TakuInsertAdManager takuInsertAdManager = TakuInsertAdManager.INSTANCE;
                Intrinsics.checkNotNull(string2);
                takuInsertAdManager.loadWeexInsertAd(string2, fragmentActivity);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adResource", Boolean.valueOf((adid$default2 == null || StringsKt__StringsJVMKt.isBlank(adid$default2)) ? false : true));
            jSONObject2.put("adid", (Object) adid$default);
            invokeSuccess(callback, jSONObject2);
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, TAG, "getInsertAdResource error: " + e.getMessage(), null, 4, null);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            invokeError(callback, message);
        }
    }

    public static /* synthetic */ void invokeSuccess$default(WeexBridgeModule weexBridgeModule, WeexCallback weexCallback, JSONObject jSONObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        weexBridgeModule.invokeSuccess(weexCallback, jSONObject);
    }

    private final void invokeSuccess(WeexCallback callback, JSONObject data) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", (Object) "success");
            if (data != null) {
                jSONObject.put("data", (Object) data);
            }
            if (callback != null) {
                callback.invoke(jSONObject);
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, TAG, "invokeSuccess error: " + e.getMessage(), null, 4, null);
        }
    }

    private final void invokeError(WeexCallback callback, String message) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", (Object) "fail");
            jSONObject.put("message", (Object) message);
            if (callback != null) {
                callback.invoke(jSONObject);
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, TAG, "invokeError error: " + e.getMessage(), null, 4, null);
        }
    }
}
