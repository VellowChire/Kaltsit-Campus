package com.kwad.sdk.api;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.core.KsAdSdkApi;
import com.kwad.sdk.api.loader.C14409aa;
import com.kwad.sdk.api.loader.C14412b;
import com.kwad.sdk.api.loader.C14415e;
import com.kwad.sdk.api.loader.C14428r;
import com.kwad.sdk.api.loader.InterfaceC14427q;
import com.kwad.sdk.api.loader.Loader;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.api.proxy.app.AdSdkFileProvider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkApi
@Keep
public class KsAdSDK {
    private static final int INIT_ERROR_IKSADSDK_NULL_CODE = -1;
    private static final String INIT_ERROR_IKSADSDK_NULL_MSG = "IKsAdSDK对象创建异常";
    private static Context mOriginalAppContext;
    private static String sAppTag;
    public static final AtomicBoolean sHasInit = new AtomicBoolean(false);
    private static final AtomicBoolean sHasRest = new AtomicBoolean(false);

    @Keep
    private static IKsAdSDK sSdk;

    @Keep
    @Retention(RetentionPolicy.SOURCE)
    public @interface KsThemeModeType {
        public static final int NIGHT = 1;
        public static final int NORMAL = 0;
    }

    @Keep
    @Retention(RetentionPolicy.SOURCE)
    public @interface SdkType {

        /* JADX INFO: renamed from: AD */
        public static final int f59568AD = 1;
        public static final int CAR = 5;

        /* JADX INFO: renamed from: CT */
        public static final int f59569CT = 2;
        public static final int CT_PURE = 4;

        /* JADX INFO: renamed from: EC */
        public static final int f59570EC = 3;
    }

    @KsAdSdkApi
    @Keep
    public static int getSDKType() {
        return 1;
    }

    public static void setThemeMode(int i) {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.setThemeMode(i);
        }
    }

    public static void setLoadingLottieAnimation(boolean z, @RawRes int i) {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.setLoadingLottieAnimation(z, i);
        }
    }

    public static void setLoadingLottieAnimationColor(boolean z, @ColorInt int i) {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.setLoadingLottieAnimationColor(z, i);
        }
    }

    @KsAdSdkApi
    @Keep
    public static synchronized boolean init(Context context, SdkConfig sdkConfig) {
        long jElapsedRealtime;
        Context contextM66459bm;
        Throwable th;
        try {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (context == null || sdkConfig == null) {
            throw new RuntimeException("init context or config is null");
        }
        mOriginalAppContext = context;
        try {
            contextM66459bm = C14415e.m66459bm(context);
            if (contextM66459bm == null) {
                throw new RuntimeException("init wrapperApp Exception");
            }
            try {
                InterfaceC14427q interfaceC14427qM66523HH = C14428r.m66523HH();
                if (interfaceC14427qM66523HH != null) {
                    interfaceC14427qM66523HH.holdSdkConfig(sdkConfig);
                }
                IKsAdSDK iKsAdSDKInit = Loader.get().init(contextM66459bm, KsAdSDK.class.getClassLoader());
                sSdk = iKsAdSDKInit;
                if (iKsAdSDKInit == null) {
                    notifyInitFail(sdkConfig, -1, INIT_ERROR_IKSADSDK_NULL_MSG);
                }
                sSdk.setApiVersion(BuildConfig.VERSION_NAME);
                sSdk.setApiVersionCode(BuildConfig.VERSION_CODE);
                sSdk.setLaunchTime(AdSdkFileProvider.sLaunchTime);
                Context contextWrapContextIfNeed = Wrapper.wrapContextIfNeed(contextM66459bm);
                if (contextWrapContextIfNeed == null) {
                    throw new RuntimeException("init wrapContextIfNeed Exception");
                }
                try {
                    sSdk.setInitStartTime(jElapsedRealtime);
                } catch (Throwable th3) {
                    C14399c.m66384t(th3);
                }
                sSdk.init(contextWrapContextIfNeed, sdkConfig);
                sSdk.setAppTag(sAppTag);
                C14409aa.m66437a(contextM66459bm, sSdk);
                C14412b.m66449c(contextM66459bm, sdkConfig);
                C14399c.m66383pg();
                sHasInit.set(sSdk != null);
                return sHasInit.get();
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            contextM66459bm = context;
            th = th5;
        }
        revertDynamic(th, contextM66459bm, sdkConfig);
        return false;
    }

    @KsAdSdkApi
    @Keep
    public static synchronized void start() {
        try {
            sSdk.start();
        } catch (Throwable th) {
            C14399c.m66384t(th);
        }
    }

    public static boolean haseInit() {
        return sHasInit.get();
    }

    private static void revertDynamic(Throwable th, Context context, SdkConfig sdkConfig) {
        AtomicBoolean atomicBoolean = sHasRest;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        C14409aa.m66438bv(context);
        Loader.get().rest();
        Log.d("KSAdSDK", "init appId after reset:" + sdkConfig.appId);
        init(context, sdkConfig);
        C14399c.m66384t(th);
    }

    @KsAdSdkApi
    @Keep
    public static boolean isDebugLogEnable() {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            return iKsAdSDK.isDebugLogEnable();
        }
        return false;
    }

    @KsAdSdkApi
    @Keep
    public static String getAppId() {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            return iKsAdSDK.getAppId();
        }
        return null;
    }

    @KsAdSdkApi
    @Keep
    public static String getAppName() {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            return iKsAdSDK.getAppName();
        }
        return null;
    }

    @Nullable
    @KsAdSdkApi
    @Keep
    public static Context getContext() {
        return mOriginalAppContext;
    }

    @KsAdSdkApi
    @Keep
    public static synchronized KsLoadManager getLoadManager() {
        if (sSdk != null && sHasInit.get()) {
            return sSdk.getAdManager();
        }
        Log.e("KsAdSDK", "please init sdk before getLoadManager");
        return new C14398b();
    }

    @KsAdSdkApi
    @Keep
    public static void unInit() {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.unInit();
        }
        sSdk = null;
    }

    @KsAdSdkApi
    @Keep
    public static String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @KsAdSdkApi
    @Keep
    public static String getSDKVersion(int i) {
        if (i == 1) {
            return BuildConfig.VERSION_NAME;
        }
        return "";
    }

    @KsAdSdkApi
    @Keep
    public static void deleteCache() {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.deleteCache();
        }
    }

    @KsAdSdkApi
    @Keep
    public static String getDid() {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            return iKsAdSDK.getDid();
        }
        return null;
    }

    @KsAdSdkApi
    @Keep
    public static void setAppTag(String str) {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.setAppTag(str);
        } else {
            sAppTag = str;
        }
    }

    @KsAdSdkApi
    @Keep
    public static void resumeCurrentPlayer() {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.resumeCurrentPlayer();
        }
    }

    @KsAdSdkApi
    @Keep
    public static void pauseCurrentPlayer() {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.pauseCurrentPlayer();
        }
    }

    @KsAdSdkApi
    @Keep
    public static void setPersonalRecommend(boolean z) {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.setPersonalRecommend(z);
        }
    }

    @KsAdSdkApi
    @Keep
    public static void setProgrammaticRecommend(boolean z) {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.setProgrammaticRecommend(z);
        }
    }

    @KsAdSdkApi
    @Keep
    public static void setAdxEnable(boolean z) {
        IKsAdSDK iKsAdSDK = sSdk;
        if (iKsAdSDK != null) {
            iKsAdSDK.setAdxEnable(z);
        }
    }

    private static void notifyInitFail(SdkConfig sdkConfig, int i, String str) {
        if (sdkConfig != null) {
            try {
                KsInitCallback ksInitCallback = sdkConfig.ksInitCallback;
                if (ksInitCallback != null) {
                    ksInitCallback.onFail(i, str);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
