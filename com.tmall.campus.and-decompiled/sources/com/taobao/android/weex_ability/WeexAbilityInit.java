package com.taobao.android.weex_ability;

import android.app.Application;
import android.taobao.windvane.config.GlobalConfig;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.ali.alihadeviceevaluator.AliHAHardware;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex_ability.apm.WMAPMGeneratorAdapter;
import com.taobao.android.weex_ability.page.WXNavigationAdapter;
import com.taobao.android.weex_ability.page.WeexApplicationAdapter;
import com.taobao.android.weex_framework.adapter.IWeexConfigAdapter;
import com.taobao.android.weex_framework.pool.thread.MUSWorkManager;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexBinaryUtil;
import com.taobao.android.weex_framework.util.WeexTracing;
import com.taobao.orange.OrangeConfig;
import com.taobao.zcache.ZCache;
import com.taobao.zcache.ZCacheTBInitializer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexAbilityInit {
    private static boolean sAliHaClassFound = true;
    private static int sDeviceLevel = -2;
    private static volatile FutureTask<Void> sZCacheFuture;

    /* JADX INFO: Access modifiers changed from: private */
    public static void makeSureZCache(Application application) {
        try {
            ZCacheTBInitializer.setup();
        } catch (Throwable th) {
            MUSLog.m78524e(MUSLog.exceptionToMsg(th));
        }
        try {
            ZCache.registerAccept(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, WeexBinaryUtil.getZCacheVariantName(), WeexBinaryUtil.getHttpAcceptHeader());
        } catch (Throwable th2) {
            MUSLog.m78524e(MUSLog.exceptionToMsg(th2));
        }
    }

    public static void setupWeexFrameworkConfig(final Application application) {
        WeexTracing.sysTraceBegin("WeexAbilityInit.setupWeexFrameworkConfig");
        sZCacheFuture = new FutureTask<>(new Callable<Void>() { // from class: com.taobao.android.weex_ability.WeexAbilityInit.1
            @Override // java.util.concurrent.Callable
            public Void call() {
                WeexAbilityInit.makeSureZCache(application);
                return null;
            }
        });
        MUSWorkManager.getInstance().ensureThread(1).post(new RunnableEx() { // from class: com.taobao.android.weex_ability.WeexAbilityInit.2
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexAbilityInit.sZCacheFuture.run();
            }
        });
        WeexEngineConfig.apmAdapter = WMAPMGeneratorAdapter.class;
        WeexEngineConfig.wxNavigationAdapter = WXNavigationAdapter.class;
        WeexEngineConfig.applicationAdapter = WeexApplicationAdapter.class;
        WeexEngineConfig.exceptionAdapter = WMExceptionAdapter.class;
        WeexEngineConfig.deviceLevelGetter = new Future<Integer>() { // from class: com.taobao.android.weex_ability.WeexAbilityInit.3
            @Override // java.util.concurrent.Future
            public boolean cancel(boolean z) {
                return false;
            }

            @Override // java.util.concurrent.Future
            public boolean isCancelled() {
                return false;
            }

            @Override // java.util.concurrent.Future
            public boolean isDone() {
                return true;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Future
            public Integer get() throws ExecutionException, InterruptedException {
                return Integer.valueOf(WeexAbilityInit.getDeviceLevel());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Future
            public Integer get(long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
                return Integer.valueOf(WeexAbilityInit.getDeviceLevel());
            }
        };
        if (WeexEngineConfig.extendWXUserAgent == null || WeexEngineConfig.extendMUSUserAgent == null) {
            String appTag = GlobalConfig.getInstance().getAppTag();
            String appVersion = GlobalConfig.getInstance().getAppVersion();
            if (!TextUtils.isEmpty(appTag) && !TextUtils.isEmpty(appVersion)) {
                String str = " AliApp(" + appTag + "/" + appVersion + ")";
                if (WeexEngineConfig.extendWXUserAgent == null) {
                    WeexEngineConfig.extendWXUserAgent = str;
                }
                if (WeexEngineConfig.extendMUSUserAgent == null) {
                    WeexEngineConfig.extendMUSUserAgent = str;
                }
            }
        }
        WeexTracing.sysTraceEnd();
    }

    public static void setupUnicornConfig(Application application) {
        WeexTracing.sysTraceBegin("WeexAbilityInit.setupUnicornConfig");
        WeexTracing.sysTraceEnd();
    }

    public static void setupUIKitConfig(Application application) {
        WeexTracing.sysTraceBegin("WeexAbilityInit.setupUIKitConfig");
        WeexEngineConfig.musImageAdapter = PhenixImageAdapter.class;
        WeexEngineConfig.musFontAdapter = MUSFontAdapter.class;
        WeexTracing.sysTraceEnd();
    }

    public static void initWeexFramework(Application application) {
        WeexTracing.sysTraceBegin("WeexAbilityInit.initWeexFramework");
        AliMUSEngine.init();
        FutureTask<Void> futureTask = sZCacheFuture;
        if (futureTask != null) {
            try {
                futureTask.get(C3774b.f5560a, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
                MUSLog.m78524e("InitZCacheTimeout");
            }
        }
        WeexTracing.sysTraceEnd();
    }

    public static void initUnicorn(Application application) {
        WeexTracing.sysTraceBegin("WeexAbilityInit.initUnicorn");
        WeexTracing.sysTraceEnd();
    }

    public static void initUIKit(Application application) {
        WeexTracing.sysTraceBegin("WeexAbilityInit.initUIKit");
        WeexEngineConfig.sEnableRenderNode = !isRenderNodeDisabled(WeexAdapterFactory.getConfigAdapter());
        WeexTracing.sysTraceEnd();
    }

    public static int getDeviceLevel() {
        int i = sDeviceLevel;
        if (i > -2) {
            return i + 1;
        }
        if (sAliHaClassFound) {
            try {
                AliHAHardware.OutlineInfo outlineInfo = AliHAHardware.getInstance().getOutlineInfo();
                sDeviceLevel = outlineInfo == null ? -1 : outlineInfo.deviceLevel;
            } catch (Throwable unused) {
                sAliHaClassFound = false;
                sDeviceLevel = -1;
            }
        } else {
            sDeviceLevel = -1;
        }
        return sDeviceLevel + 1;
    }

    private static boolean isRenderNodeDisabled(IWeexConfigAdapter iWeexConfigAdapter) {
        String config;
        try {
            if (iWeexConfigAdapter == null) {
                config = OrangeConfig.getInstance().getConfig("alimuise", "renderNodeDisable", "");
            } else {
                config = iWeexConfigAdapter.getConfig("alimuise", "renderNodeDisable", "");
            }
            return TextUtils.equals(config, "true");
        } catch (Throwable unused) {
            return false;
        }
    }
}
