package com.tmall.campus.webview;

import android.taobao.windvane.WindVaneSDK;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.UCHASettings;
import android.taobao.windvane.config.WVAppParams;
import android.taobao.windvane.config.WVAppParamsManager;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVCookieConfig;
import android.taobao.windvane.config.WVDomainConfig;
import android.taobao.windvane.config.WVUCCoreConfig;
import android.taobao.windvane.config.WVURLConfig;
import android.taobao.windvane.export.adapter.IABFeatureAdapter;
import android.taobao.windvane.export.adapter.IDeviceAdapter;
import android.taobao.windvane.export.adapter.ILocalizationService;
import android.taobao.windvane.export.adapter.IZCacheAdapter;
import android.taobao.windvane.export.init.WindVaneSDKInitializer;
import android.taobao.windvane.extra.config.TBConfigManager;
import android.taobao.windvane.extra.jsbridge.TBUploadService;
import android.taobao.windvane.extra.p001uc.WVCoreSettings;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.jsbridge.api.WVAPI;
import android.taobao.windvane.jsbridge.api.WVCamera;
import android.taobao.windvane.monitor.WVMonitor;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.startup.PrestartUpProxy;
import android.taobao.windvane.util.ConfigStorage;
import android.taobao.windvane.webview.CoreEventCallback;
import com.didi.drouter.api.DRouter;
import com.p1574uc.webview.export.extension.GlobalSettings;
import com.p1574uc.webview.export.extension.SettingKeys;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.export.extension.WpkUtils;
import com.taobao.mtop.MtopWVPluginRegister;
import com.taobao.p1477uc.UCSoSettings;
import com.taobao.zcache.Environment;
import com.taobao.zcache.ZCache;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.webview.event.StandardEventDispatcher;
import com.tmall.campus.webview.internal.adapter.ABFeatureAdapter;
import com.tmall.campus.webview.internal.adapter.DeviceAdapter;
import com.tmall.campus.webview.internal.adapter.LocalizationService;
import com.tmall.campus.webview.internal.adapter.ZCacheAdapter;
import com.tmall.campus.webview.monitor.HybridMonitor;
import com.tmall.campus.webview.monitor.WVBridgeMonitor;
import com.tmall.campus.webview.utils.WebPFixUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebContainer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\nJ'\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/webview/WebContainer;", "", "Lcom/tmall/campus/webview/UrlLoadInterceptor;", "urlLoadInterceptor", "Lkotlin/Function0;", "", "afterInitTask", "initWindVane", "(Lcom/tmall/campus/webview/UrlLoadInterceptor;Lkotlin/jvm/functions/Function0;)V", "prepareWPKSDK", "()V", "", "isInited", "Z", "isInited$campus_webview_release", "()Z", "setInited$campus_webview_release", "(Z)V", "Lcom/tmall/campus/webview/UrlLoadInterceptor;", "getUrlLoadInterceptor$campus_webview_release", "()Lcom/tmall/campus/webview/UrlLoadInterceptor;", "setUrlLoadInterceptor$campus_webview_release", "(Lcom/tmall/campus/webview/UrlLoadInterceptor;)V", "<init>", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WebContainer {

    @NotNull
    public static final WebContainer INSTANCE = new WebContainer();
    public static volatile boolean isInited;

    @Nullable
    public static volatile UrlLoadInterceptor urlLoadInterceptor;

    public final boolean isInited$campus_webview_release() {
        return isInited;
    }

    @Nullable
    public final UrlLoadInterceptor getUrlLoadInterceptor$campus_webview_release() {
        return urlLoadInterceptor;
    }

    public final void initWindVane(@Nullable UrlLoadInterceptor urlLoadInterceptor2, @NotNull Function0<Unit> afterInitTask) {
        EnvEnum envEnum;
        Intrinsics.checkNotNullParameter(afterInitTask, "afterInitTask");
        WindVaneSDKInitializer.setUp(new WindVaneSDKInitializer.SetupParamsBuilder().registerAdapter(IABFeatureAdapter.class, new ABFeatureAdapter()).registerAdapter(IDeviceAdapter.class, new DeviceAdapter()).registerAdapter(ILocalizationService.class, new LocalizationService()).registerAdapter(IZCacheAdapter.class, new ZCacheAdapter()).build());
        U4Engine.enableLog(true, true);
        AppInfo appInfo = AppInfo.INSTANCE;
        int env = appInfo.getEnv();
        if (env == 0) {
            envEnum = EnvEnum.ONLINE;
        } else if (env == 1) {
            envEnum = EnvEnum.PRE;
        } else {
            envEnum = EnvEnum.DAILY;
        }
        WindVaneSDK.setEnvMode(envEnum);
        WVAppParams wVAppParams = new WVAppParams();
        wVAppParams.appKey = appInfo.getAppKey();
        wVAppParams.appTag = appInfo.getAPPTag();
        wVAppParams.appVersion = appInfo.getAppVersionName();
        wVAppParams.ucsdkappkeySec = new String[]{appInfo.getUcSdkAppDebugKey(), appInfo.getUcSdkAppReleaseKey()};
        wVAppParams.ttid = AppInfo.getTTID();
        wVAppParams.deviceId = appInfo.getUtdid();
        UCHASettings uCHASettings = new UCHASettings();
        uCHASettings.appid = "u5lxw7rv-9daf4qi2";
        uCHASettings.appSecret = "2b8ad32e4f386178";
        wVAppParams.ucHASettings = uCHASettings;
        WVAppParamsManager.getInstance().setParams(wVAppParams);
        GlobalConfig.getInstance().initParams(wVAppParams);
        String stringConfig = ConfigUtils.readStringConfig("apollo_cdn_url", "");
        GlobalSettings.set(SettingKeys.SdkUseUCPlayer, true);
        UCSoSettings.getInstance().setUCPlayerUrl(stringConfig);
        WVCommonConfig.commonConfig.useUCPlayer = true;
        TBConfigManager.getInstance().initEarly(AppInfo.getAppContext());
        ConfigStorage.initDirs();
        WVCommonConfig.getInstance().init();
        WVURLConfig.getInstance().init();
        WVDomainConfig.getInstance().init();
        WVCookieConfig.getInstance().init();
        WVUCCoreConfig.getInstance().init();
        WVConfigManager.getInstance().registerConfigImpl("windvane_common", WVCommonConfig.getInstance());
        WVConfigManager.getInstance().registerConfigImpl("windvane_domain", WVDomainConfig.getInstance());
        WVConfigManager.getInstance().registerConfigImpl("WindVane_URL_config", WVURLConfig.getInstance());
        WVConfigManager.getInstance().registerConfigImpl("cookie_black_list", WVCookieConfig.getInstance());
        WVConfigManager.getInstance().registerConfigImpl("windvane_uc_core", WVUCCoreConfig.getInstance());
        TBConfigManager.getInstance().initConfig();
        WVCamera.registerUploadService(TBUploadService.class);
        MtopWVPluginRegister.register();
        WVAPI.setup();
        WVMonitor.init();
        WVCoreSettings.getInstance().setCoreEventCallback(new CoreEventCallback() { // from class: com.tmall.campus.webview.WebContainer.initWindVane.1
            @Override // android.taobao.windvane.webview.CoreEventCallback
            public void onUCCorePrepared() {
                super.onUCCorePrepared();
                WebContainer.INSTANCE.prepareWPKSDK();
            }
        });
        WVBridgeMonitor.INSTANCE.registerCallbackMonitor(new HybridMonitor());
        WebPFixUtils.INSTANCE.preloadConfig();
        GlobalConfig.context = appInfo.getApplication();
        GlobalConfig.zType = "3";
        if (appInfo.getEnv() == 0) {
            ZCache.setEnv(Environment.Release);
        } else {
            ZCache.setEnv(Environment.Debug);
        }
        ZCache.setup(AppInfo.getAppContext(), appInfo.getAppKey(), appInfo.getAppVersionName());
        urlLoadInterceptor = urlLoadInterceptor2;
        WVEventService.getInstance().addEventListener(StandardEventDispatcher.INSTANCE);
        PrestartUpProxy.startupAsync(AppInfo.getAppContext());
        WVUCWebView.staticInitializeOnce();
        isInited = true;
        afterInitTask.invoke();
        Logger.d$default(Logger.INSTANCE, "WebContainer", "initWindVane finished", null, 4, null);
    }

    public final void prepareWPKSDK() {
        Logger.d$default(Logger.INSTANCE, "WebContainer", "prepareWPKSDK", null, 4, null);
        HashMap map = new HashMap();
        AppInfo appInfo = AppInfo.INSTANCE;
        map.put("bver", appInfo.getVersionName());
        map.put("bsver", appInfo.isDebug() ? "debug" : "release");
        map.put("bserial", appInfo.getMTLBuildId());
        IUserCenter iUserCenter = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
        String uIDSync = iUserCenter != null ? iUserCenter.getUIDSync() : null;
        if (uIDSync != null && !StringsKt__StringsJVMKt.isBlank(uIDSync)) {
            map.put("uid", uIDSync);
        }
        map.put("utdid", appInfo.getUtdid());
        WpkUtils.setWpkCommonCustomFields(map);
    }
}
