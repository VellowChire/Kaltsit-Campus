package com.tmall.campus.bizwebview.plugin;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IWVWebView;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.tmall.campus.bizwebview.plugin.bean.AuthSetting;
import com.tmall.campus.bizwebview.plugin.bean.SystemInfo;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.map.bean.LatLon;
import com.tmall.campus.map.service.ILocationService;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.InstallAppUtil;
import com.tmall.campus.utils.NetworkUtils;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.utils.notification.NotificationUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: DeviceJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(2)
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001c\u0010\u0010\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0012R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/DeviceJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "getLocationJob", "Lkotlinx/coroutines/Job;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "getAuthInfo", "", "getMyLocationBySystem", "getSystemInfo", "isAppInstalled", "requestMyLocation", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DeviceJsBridge extends WVApiPlugin {

    @Nullable
    public Job getLocationJob;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<String[]> CAMERA_PERMISSION$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String[]>() { // from class: com.tmall.campus.bizwebview.plugin.DeviceJsBridge$Companion$CAMERA_PERMISSION$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String[] invoke() {
            return new String[]{"android.permission.CAMERA"};
        }
    });

    @NotNull
    public static final Lazy<String[]> BLUETOOTH_PERMISSION$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String[]>() { // from class: com.tmall.campus.bizwebview.plugin.DeviceJsBridge$Companion$BLUETOOTH_PERMISSION$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String[] invoke() {
            return new String[]{"android.permission.BLUETOOTH"};
        }
    });

    @NotNull
    public static final Lazy<String[]> LOCATION_PERMISSION$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String[]>() { // from class: com.tmall.campus.bizwebview.plugin.DeviceJsBridge$Companion$LOCATION_PERMISSION$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String[] invoke() {
            return new String[]{C12995g.f54646g, C12995g.f54647h};
        }
    });

    @NotNull
    public static final Lazy<String[]> STORAGE_PERMISSION$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String[]>() { // from class: com.tmall.campus.bizwebview.plugin.DeviceJsBridge$Companion$STORAGE_PERMISSION$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String[] invoke() {
            return new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
        }
    });

    @NotNull
    public static final Lazy<ILocationService> locationService$delegate = LazyKt__LazyJVMKt.lazy(new Function0<ILocationService>() { // from class: com.tmall.campus.bizwebview.plugin.DeviceJsBridge$Companion$locationService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ILocationService invoke() {
            return (ILocationService) DRouter.build(ILocationService.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: compiled from: DeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0012\u0010\u000bR\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001a\u0010\u000bR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/DeviceJsBridge$Companion;", "", "()V", "ACTION_GET_AUTH_INFO", "", "ACTION_GET_MY_LOCATION", "ACTION_IS_APP_INSTALLED", "ACTION_SYSTEM_INFO", "BLUETOOTH_PERMISSION", "", "getBLUETOOTH_PERMISSION", "()[Ljava/lang/String;", "BLUETOOTH_PERMISSION$delegate", "Lkotlin/Lazy;", "CAMERA_PERMISSION", "getCAMERA_PERMISSION", "CAMERA_PERMISSION$delegate", "LOCATION_PERMISSION", "getLOCATION_PERMISSION", "LOCATION_PERMISSION$delegate", "PARAM_APP_NAME", "PLATFORM_ANDROID", "PLUGIN_NAME", "RESULT_LATITUDE", "RESULT_LONGITUDE", "STORAGE_PERMISSION", "getSTORAGE_PERMISSION", "STORAGE_PERMISSION$delegate", "locationService", "Lcom/tmall/campus/map/service/ILocationService;", "getLocationService", "()Lcom/tmall/campus/map/service/ILocationService;", "locationService$delegate", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final String[] getCAMERA_PERMISSION() {
            return (String[]) DeviceJsBridge.CAMERA_PERMISSION$delegate.getValue();
        }

        public final String[] getBLUETOOTH_PERMISSION() {
            return (String[]) DeviceJsBridge.BLUETOOTH_PERMISSION$delegate.getValue();
        }

        public final String[] getLOCATION_PERMISSION() {
            return (String[]) DeviceJsBridge.LOCATION_PERMISSION$delegate.getValue();
        }

        public final String[] getSTORAGE_PERMISSION() {
            return (String[]) DeviceJsBridge.STORAGE_PERMISSION$delegate.getValue();
        }

        public final ILocationService getLocationService() {
            return (ILocationService) DeviceJsBridge.locationService$delegate.getValue();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        Logger.d$default(Logger.INSTANCE, "DeviceJsBridge", "execute: " + action, null, 4, null);
        if (action != null) {
            switch (action.hashCode()) {
                case -785129492:
                    if (action.equals("getAuthInfo")) {
                        getAuthInfo(callback);
                        return true;
                    }
                    break;
                case 344806259:
                    if (action.equals("getSystemInfo")) {
                        getSystemInfo(callback);
                        return true;
                    }
                    break;
                case 978035875:
                    if (action.equals("isAppInstalled")) {
                        isAppInstalled(params, callback);
                        return true;
                    }
                    break;
                case 2064145783:
                    if (action.equals("getMyLocation")) {
                        getMyLocationBySystem(callback);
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

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.DeviceJsBridge$getAuthInfo$1 */
    /* JADX INFO: compiled from: DeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.DeviceJsBridge$getAuthInfo$1", m86453f = "DeviceJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215321(WVCallBackContext wVCallBackContext, Continuation<? super C215321> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215321(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PermissionState permissionState;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$callback.getWebview().getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                WVCallBackContext wVCallBackContext = this.$callback;
                Companion companion = DeviceJsBridge.INSTANCE;
                PermissionState permissionState2 = RTPermissions.getPermissionState(activity, companion.getLOCATION_PERMISSION());
                PermissionState permissionState3 = RTPermissions.getPermissionState(activity, companion.getSTORAGE_PERMISSION());
                PermissionState permissionState4 = RTPermissions.getPermissionState(activity, companion.getCAMERA_PERMISSION());
                PermissionState permissionState5 = RTPermissions.getPermissionState(activity, companion.getBLUETOOTH_PERMISSION());
                if (NotificationUtils.INSTANCE.isNotificationEnable()) {
                    permissionState = PermissionState.ALLOWED;
                } else {
                    permissionState = PermissionState.DENY;
                }
                AuthSetting authSetting = new AuthSetting(RTPermissions.getPermissionStateValue(permissionState2), RTPermissions.getPermissionStateValue(permissionState3), RTPermissions.getPermissionStateValue(permissionState4), RTPermissions.getPermissionStateValue(permissionState5), RTPermissions.getPermissionStateValue(permissionState));
                Logger.d$default(Logger.INSTANCE, "DeviceJsBridge", "getAuthInfo: " + authSetting, null, 4, null);
                WindVaneExtensionsKt.safeSuccess(wVCallBackContext, new JSONObject(JSON.toJSONString(authSetting)));
            }
            return Unit.INSTANCE;
        }
    }

    public final void getAuthInfo(WVCallBackContext callback) {
        if (callback != null) {
            try {
                WindVaneExtensionsKt.launch$default(callback, null, null, new C215321(callback, null), 3, null);
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
            }
        }
    }

    public final void getSystemInfo(WVCallBackContext callback) {
        try {
            AppInfo appInfo = AppInfo.INSTANCE;
            String utdid = appInfo.getUtdid();
            DeviceUtils deviceUtils = DeviceUtils.INSTANCE;
            int screenWidth = deviceUtils.getScreenWidth();
            int screenHeight = deviceUtils.getScreenHeight();
            String language = deviceUtils.getLanguage();
            String appVersionName = appInfo.getAppVersionName();
            int statusBarHeightInDP = deviceUtils.getStatusBarHeightInDP();
            boolean zIsBluetoothEnabled = deviceUtils.isBluetoothEnabled();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SystemInfo systemInfo = new SystemInfo(utdid, screenWidth / screenHeight, screenWidth, screenHeight, language, appVersionName, MUSConfig.ANDROID, statusBarHeightInDP, zIsBluetoothEnabled, deviceUtils.isLocationEnabled(context), NetworkUtils.INSTANCE.isWifiConnected());
            if (callback != null) {
                WindVaneExtensionsKt.safeSuccess(callback, new JSONObject(JSON.toJSONString(systemInfo)));
            }
        } catch (Exception unused) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
            }
        }
    }

    public final void getMyLocationBySystem(WVCallBackContext callback) {
        IWVWebView webview;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
                return;
            }
            return;
        }
        try {
            Job job = this.getLocationJob;
            if (job == null || (job != null && job.isCompleted())) {
                this.getLocationJob = WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C215331(activity, this, callback, null), 2, null);
            }
        } catch (Exception unused) {
            Log.d("DeviceJsBridge", "getMyLocationBySystem: error");
            WindVaneExtensionsKt.safeError(callback, (String) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.DeviceJsBridge$getMyLocationBySystem$1 */
    /* JADX INFO: compiled from: DeviceJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.DeviceJsBridge$getMyLocationBySystem$1", m86453f = "DeviceJsBridge.kt", m86454i = {}, m86455l = {148, 159, 160}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ WVCallBackContext $callback;
        int label;
        final /* synthetic */ DeviceJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215331(Activity activity, DeviceJsBridge deviceJsBridge, WVCallBackContext wVCallBackContext, Continuation<? super C215331> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.this$0 = deviceJsBridge;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215331(this.$activity, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Activity activity = this.$activity;
                Companion companion = DeviceJsBridge.INSTANCE;
                if (!RTPermissions.checkPermission(activity, companion.getLOCATION_PERMISSION())) {
                    if (!RTPermissions.checkPermission(this.$activity, companion.getLOCATION_PERMISSION()) && ((Boolean) KVPreferences.INSTANCE.get(companion.getLOCATION_PERMISSION()[0], Boxing.boxBoolean(false))).booleanValue() && !RTPermissions.shouldShowRequestRationale(this.$activity, companion.getLOCATION_PERMISSION())) {
                        WindVaneExtensionsKt.safeError(this.$callback, (String) null);
                        return Unit.INSTANCE;
                    }
                    this.label = 2;
                    obj = RTPermissions.requestLocation(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    DeviceJsBridge deviceJsBridge = this.this$0;
                    WVCallBackContext wVCallBackContext = this.$callback;
                    this.label = 1;
                    if (deviceJsBridge.requestMyLocation(wVCallBackContext, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        DeviceJsBridge deviceJsBridge2 = this.this$0;
                        WVCallBackContext wVCallBackContext2 = this.$callback;
                        this.label = 3;
                        if (deviceJsBridge2.requestMyLocation(wVCallBackContext2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Object requestMyLocation(final WVCallBackContext wVCallBackContext, Continuation<? super Unit> continuation) {
        ILocationService locationService = INSTANCE.getLocationService();
        if (locationService == null) {
            return Unit.INSTANCE;
        }
        Context context = wVCallBackContext.getWebview().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Object myLocationByThirdParty = locationService.getMyLocationByThirdParty(context, new Function1<LatLon, Unit>() { // from class: com.tmall.campus.bizwebview.plugin.DeviceJsBridge.requestMyLocation.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LatLon latLon) {
                invoke2(latLon);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable LatLon latLon) {
                if (latLon != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("latitude", latLon.getLatitude());
                    jSONObject.put("longitude", latLon.getLongitude());
                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext, jSONObject);
                    return;
                }
                WindVaneExtensionsKt.safeError(wVCallBackContext, (String) null);
            }
        }, continuation);
        return myLocationByThirdParty == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? myLocationByThirdParty : Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void isAppInstalled(String params, WVCallBackContext callback) {
        boolean zIsAppInstalled;
        if (params == null || StringsKt__StringsJVMKt.isBlank(params)) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
                return;
            }
            return;
        }
        if (callback != null) {
            String strOptString = new JSONObject(params).optString("appName");
            if (strOptString != null) {
                switch (strOptString.hashCode()) {
                    case -1827670738:
                        zIsAppInstalled = !strOptString.equals("TAOBAO") ? false : InstallAppUtil.INSTANCE.isAppInstalled(Resource.getString(R$string.taobao_package_name));
                        break;
                    case -1738440922:
                        if (strOptString.equals("WECHAT")) {
                            zIsAppInstalled = InstallAppUtil.INSTANCE.isAppInstalled(Resource.getString(R$string.wechat_package_name));
                            break;
                        }
                        break;
                    case 486122361:
                        if (strOptString.equals("UNIONPAY")) {
                            zIsAppInstalled = InstallAppUtil.INSTANCE.isAppInstalled(Resource.getString(R$string.union_pay_package_name));
                            break;
                        }
                        break;
                    case 1933336138:
                        if (strOptString.equals("ALIPAY")) {
                            zIsAppInstalled = InstallAppUtil.INSTANCE.isAppInstalled(Resource.getString(R$string.alipay_package_name));
                            break;
                        }
                        break;
                }
            }
            WindVaneExtensionsKt.safeSuccess(callback, String.valueOf(zIsAppInstalled));
        }
    }
}
