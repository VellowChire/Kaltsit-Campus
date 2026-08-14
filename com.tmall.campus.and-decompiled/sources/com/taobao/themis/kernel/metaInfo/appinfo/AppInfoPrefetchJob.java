package com.taobao.themis.kernel.metaInfo.appinfo;

import android.util.Log;
import com.alibaba.ariver.resource.api.models.AppInfoScene;
import com.alibaba.ariver.resource.api.models.AppModel;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.metaInfo.appinfo.core.AppInfoStrategy;
import com.taobao.themis.kernel.metaInfo.appinfo.core.callback.AppInfoCallBack;
import com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig.AbsAppInfoRequestConfig;
import com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig.AppInfoRequestConfig;
import com.taobao.themis.kernel.metaInfo.appinfo.core.result.AppInfoResult;
import com.taobao.themis.utils.TMSUrlUtils;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppInfoPrefetchJob.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class AppInfoPrefetchJob implements Serializable {

    @NotNull
    private static final String TAG = "AppInfoPrefetchJob";

    @NotNull
    public static final AppInfoPrefetchJob INSTANCE = new AppInfoPrefetchJob();

    @NotNull
    private static final Map<String, AppInfoResult> sAppInfoMap = new ConcurrentHashMap(2);

    @NotNull
    private static final Map<String, CountDownLatch> sAppInfoSyncLockMap = new ConcurrentHashMap(2);

    private AppInfoPrefetchJob() {
    }

    public static /* synthetic */ void prefetchAppInfo$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        prefetchAppInfo(str, str2, z);
    }

    @JvmStatic
    public static final void prefetchAppInfo(@NotNull final String appId, @NotNull String url, boolean z) {
        AppInfoRequestConfig appInfoRequestConfigPrepareAppInfoRequestConfig;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(url, "url");
        Map<String, String> urlParams = TMSUrlUtils.getUrlParams(url);
        if (urlParams == null) {
            TMSLogger.m78603e(TAG, "url解析失败");
            return;
        }
        sAppInfoSyncLockMap.put(appId, new CountDownLatch(1));
        sAppInfoMap.remove(appId);
        if (z) {
            appInfoRequestConfigPrepareAppInfoRequestConfig = INSTANCE.prepareFrameworkRequestConfig(appId);
        } else {
            appInfoRequestConfigPrepareAppInfoRequestConfig = INSTANCE.prepareAppInfoRequestConfig(appId, url, urlParams);
        }
        AppInfoManager.getInstance().prepareAppInfoAsync(appInfoRequestConfigPrepareAppInfoRequestConfig, true, new AppInfoCallBack() { // from class: com.taobao.themis.kernel.metaInfo.appinfo.AppInfoPrefetchJob.prefetchAppInfo.1
            @Override // com.taobao.themis.kernel.metaInfo.appinfo.core.callback.AppInfoCallBack
            public void onSuccess(@Nullable AppModel appModel, @Nullable AppInfoStrategy appInfoStrategy) {
                TMSLogger.m78603e(AppInfoPrefetchJob.TAG, Intrinsics.stringPlus("appInfo load success, strategy: ", appInfoStrategy == null ? null : appInfoStrategy.name()));
                Map map = AppInfoPrefetchJob.sAppInfoMap;
                String str = appId;
                AppInfoResult appInfoResult = new AppInfoResult(true);
                appInfoResult.setData(appModel);
                appInfoResult.setStrategy(appInfoStrategy);
                Unit unit = Unit.INSTANCE;
                map.put(str, appInfoResult);
                CountDownLatch countDownLatch = (CountDownLatch) AppInfoPrefetchJob.sAppInfoSyncLockMap.get(appId);
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                AppInfoPrefetchJob.sAppInfoSyncLockMap.remove(appId);
            }

            @Override // com.taobao.themis.kernel.metaInfo.appinfo.core.callback.AppInfoCallBack
            public void onError(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject) {
                Map map = AppInfoPrefetchJob.sAppInfoMap;
                String str3 = appId;
                AppInfoResult appInfoResult = new AppInfoResult(false);
                appInfoResult.setErrorCode(str);
                appInfoResult.setErrorMsg(str2);
                appInfoResult.setErrorInfo(jSONObject);
                Unit unit = Unit.INSTANCE;
                map.put(str3, appInfoResult);
                TMSLogger.m78603e(AppInfoPrefetchJob.TAG, "appInfo on Error, timestamp: " + System.currentTimeMillis() + " \n errorCode: " + ((Object) str) + ", errorMsg: " + ((Object) str2) + ", extInfo: " + jSONObject);
                CountDownLatch countDownLatch = (CountDownLatch) AppInfoPrefetchJob.sAppInfoSyncLockMap.get(appId);
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                AppInfoPrefetchJob.sAppInfoSyncLockMap.remove(appId);
            }
        });
    }

    @JvmStatic
    @Nullable
    public static final AppInfoResult getAppInfoSync(@NotNull String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        TMSLogger.m78606i(TAG, "getAppInfoSync " + appId + " start");
        Log.i(TAG, "getAppInfoSync " + appId + " start");
        Map<String, AppInfoResult> map = sAppInfoMap;
        if (map.get(appId) != null) {
            TMSLogger.m78606i(TAG, "getAppInfoSync " + appId + " finish");
            Log.i(TAG, "getAppInfoSync " + appId + " finish");
            return map.get(appId);
        }
        try {
            CountDownLatch countDownLatch = sAppInfoSyncLockMap.get(appId);
            if (countDownLatch != null) {
                countDownLatch.await();
            }
        } catch (Throwable th) {
            TMSLogger.m78604e(TAG, Intrinsics.stringPlus("getAppInfoSync error: ", th.getMessage()), th);
        }
        TMSLogger.m78606i(TAG, "getAppInfoSync finish");
        Log.i(TAG, "getAppInfoSync finish");
        return sAppInfoMap.get(appId);
    }

    @JvmStatic
    public static final boolean isNeedPrefetch(@NotNull String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return sAppInfoSyncLockMap.containsKey(appId);
    }

    @JvmStatic
    public static final boolean hasPrefetchAppInfo(@NotNull String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return sAppInfoMap.get(appId) != null;
    }

    private final AppInfoRequestConfig prepareAppInfoRequestConfig(String str, String str2, Map<String, String> map) {
        AbsAppInfoRequestConfig.BasicRequestParam basicRequestParam = new AbsAppInfoRequestConfig.BasicRequestParam();
        basicRequestParam.appId = str;
        AppInfoPrefetchJob appInfoPrefetchJob = INSTANCE;
        String nBSVersion = appInfoPrefetchJob.getNBSVersion(map);
        if (nBSVersion == null) {
            nBSVersion = AtomString.ATOM__star_;
        }
        basicRequestParam.version = nBSVersion;
        basicRequestParam.url = str2;
        AppInfoRequestConfig appInfoRequestConfig = new AppInfoRequestConfig(basicRequestParam);
        appInfoRequestConfig.requestScene = AbsAppInfoRequestConfig.AppInfoRequestScene.SYNCLOAD;
        AppInfoScene nBScene = appInfoPrefetchJob.getNBScene(map);
        appInfoRequestConfig.scene = nBScene;
        appInfoRequestConfig.allowCache = (nBScene == AppInfoScene.DEBUG || nBScene == AppInfoScene.TRIAL) ? false : true;
        return appInfoRequestConfig;
    }

    private final AppInfoRequestConfig prepareFrameworkRequestConfig(String str) {
        AbsAppInfoRequestConfig.BasicRequestParam basicRequestParam = new AbsAppInfoRequestConfig.BasicRequestParam();
        basicRequestParam.appId = str;
        AppInfoRequestConfig appInfoRequestConfig = new AppInfoRequestConfig(basicRequestParam);
        appInfoRequestConfig.allowCache = true;
        appInfoRequestConfig.requestScene = AbsAppInfoRequestConfig.AppInfoRequestScene.SYNCLOAD;
        appInfoRequestConfig.scene = AppInfoScene.ONLINE;
        return appInfoRequestConfig;
    }

    private final AppInfoScene getNBScene(Map<String, String> map) {
        String str = map.get("nbsn");
        if (str == null || str.length() == 0) {
            return AppInfoScene.ONLINE;
        }
        AppInfoScene[] appInfoSceneArrValues = AppInfoScene.values();
        int length = appInfoSceneArrValues.length;
        int i = 0;
        while (i < length) {
            AppInfoScene appInfoScene = appInfoSceneArrValues[i];
            i++;
            if (StringsKt__StringsJVMKt.equals(appInfoScene.name(), str, true)) {
                return appInfoScene;
            }
        }
        return AppInfoScene.DEBUG;
    }

    private final String getNBSVersion(Map<String, String> map) {
        return map.get("nbsv");
    }
}
