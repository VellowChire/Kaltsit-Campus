package com.taobao.themis.kernel.metaInfo.appinfo;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ariver.resource.api.models.AppModel;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.executor.ExecutorType;
import com.taobao.themis.kernel.executor.IExecutorService;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.appinfo.cacheConfig.AppInfoCacheConfig$CacheTime;
import com.taobao.themis.kernel.metaInfo.appinfo.cacheConfig.AppInfoCacheConfig$ExpireConfig;
import com.taobao.themis.kernel.metaInfo.appinfo.cacheConfig.AppInfoCacheConfigManager;
import com.taobao.themis.kernel.metaInfo.appinfo.core.AppInfoStrategy;
import com.taobao.themis.kernel.metaInfo.appinfo.core.callback.AppInfoCallBack;
import com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig.AbsAppInfoRequestConfig;
import com.taobao.themis.kernel.metaInfo.appinfo.core.requestConfig.AppInfoRequestConfig;
import com.taobao.themis.kernel.metaInfo.appinfo.core.result.AppInfoResult;
import com.taobao.themis.kernel.metaInfo.appinfo.force_update.AppInfoForceUpdateManager;
import com.taobao.themis.kernel.metaInfo.appinfo.request.IAppInfoRequestClient;
import com.taobao.themis.kernel.metaInfo.appinfo.storage.AppInfoDao;
import com.taobao.themis.kernel.metaInfo.appinfo.storage.AppInfoStorage;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class AppInfoManager {
    public static volatile AppInfoManager mInstance;
    public List<Object> mUpdateListeners = new CopyOnWriteArrayList();

    public static synchronized AppInfoManager getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new AppInfoManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    /* JADX INFO: renamed from: com.taobao.themis.kernel.metaInfo.appinfo.AppInfoManager$4 */
    public static /* synthetic */ class C209554 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$themis$kernel$metaInfo$appinfo$core$AppInfoStrategy */
        public static final /* synthetic */ int[] f71326x6da555a7;

        static {
            int[] iArr = new int[AppInfoStrategy.values().length];
            f71326x6da555a7 = iArr;
            try {
                iArr[AppInfoStrategy.LOCAL_LOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71326x6da555a7[AppInfoStrategy.ASYNC_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71326x6da555a7[AppInfoStrategy.SYNC_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71326x6da555a7[AppInfoStrategy.FORCE_SYNC_LOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public AppInfoStrategy checkAppInfo(AppInfoDao appInfoDao) {
        if (appInfoDao == null) {
            return AppInfoStrategy.SYNC_LOAD;
        }
        if (AppInfoForceUpdateManager.needForceUpdateAppInfo(appInfoDao)) {
            return AppInfoStrategy.FORCE_SYNC_LOAD;
        }
        String str = appInfoDao.appId;
        AppInfoCacheConfig$CacheTime cacheTime = AppInfoCacheConfigManager.getInstance().getCacheTime(str, AppInfoUtils.getBizTypeKey(appInfoDao.appInfo), AppInfoUtils.getEngineType(appInfoDao.appInfo));
        AppInfoCacheConfig$ExpireConfig expireConfig = AppInfoCacheConfigManager.getInstance().getExpireConfig(str);
        if (expireConfig != null && expireConfig.expired) {
            String str2 = expireConfig.strategy;
            AppInfoStrategy appInfoStrategy = AppInfoStrategy.SYNC_LOAD;
            if (TextUtils.equals(str2, appInfoStrategy.getName())) {
                TMSLogger.m78602d("AppInfoManager", str + " important app local cache expired, strategy syncLoad!");
                return appInfoStrategy;
            }
            TMSLogger.m78602d("AppInfoManager", str + " important app local cache expired, strategy asyncLoad.");
            return AppInfoStrategy.ASYNC_LOAD;
        }
        if (appInfoDao.lastRequestTimeStamp <= System.currentTimeMillis() - (cacheTime.maxSyncTime * 1000)) {
            TMSLogger.m78602d("AppInfoManager", str + " local cache over maxSyncTime, syncLoad strategy.");
            return AppInfoStrategy.SYNC_LOAD;
        }
        if (appInfoDao.lastRequestTimeStamp > System.currentTimeMillis() - (cacheTime.maxAsyncTime * 1000)) {
            TMSLogger.m78602d("AppInfoManager", str + " local cache can be used.");
            return AppInfoStrategy.LOCAL_LOAD;
        }
        TMSLogger.m78602d("AppInfoManager", str + " local cache over maxASyncTime, asyncLoad strategy!");
        return AppInfoStrategy.ASYNC_LOAD;
    }

    public void prepareAppInfoAsync(@NonNull final AppInfoRequestConfig appInfoRequestConfig, final boolean z, @NonNull final AppInfoCallBack appInfoCallBack) {
        TMSLogger.m78602d("AppInfoManager", "enter prepareAppInfoAsync id[" + appInfoRequestConfig.getAppId() + "]");
        ((IExecutorService) TMSAdapterManager.getNotNull(IExecutorService.class)).getExecutor(ExecutorType.URGENT).execute(new Runnable() { // from class: com.taobao.themis.kernel.metaInfo.appinfo.AppInfoManager.1
            @Override // java.lang.Runnable
            public void run() {
                AppModel appModel;
                TMSLogger.m78602d("AppInfoManager", "execute prepareAppInfoAsync id[" + appInfoRequestConfig.getAppId() + "]");
                AppInfoStrategy appInfoStrategyCheckAppInfo = AppInfoStrategy.SYNC_LOAD;
                AppModel appModel2 = null;
                if (z) {
                    AppInfoDao appInfoDaoSelectInfo = AppInfoStorage.getInstance().selectInfo(appInfoRequestConfig.getAppId(), appInfoRequestConfig.getVersion(), appInfoRequestConfig.getTemplateId());
                    if (appInfoDaoSelectInfo == null || !(TextUtils.isEmpty(appInfoDaoSelectInfo.type) || TextUtils.equals(appInfoDaoSelectInfo.type, appInfoRequestConfig.scene.name()))) {
                        appModel = null;
                    } else {
                        appModel = appInfoDaoSelectInfo.appInfo;
                        TMSLogger.m78602d("AppInfoManager", "get local cache id[" + appInfoRequestConfig.getAppId() + "]");
                    }
                    appInfoStrategyCheckAppInfo = AppInfoManager.this.checkAppInfo(appInfoDaoSelectInfo);
                    int i = C209554.f71326x6da555a7[appInfoStrategyCheckAppInfo.ordinal()];
                    if (i == 2) {
                        AppInfoRequestConfig appInfoRequestConfig2 = appInfoRequestConfig;
                        appInfoRequestConfig2.requestScene = AbsAppInfoRequestConfig.AppInfoRequestScene.ASYNCLOAD;
                        AppInfoManager.this.updateAppInfoAsync(appInfoRequestConfig2, null);
                    } else if (i != 3 && i != 4) {
                    }
                    appModel2 = appModel;
                }
                TMSLogger.m78606i("AppInfoManager", "prepareAppInfoAsync id[" + appInfoRequestConfig.getAppId() + "], strategy [" + appInfoStrategyCheckAppInfo + "]");
                if (appModel2 != null) {
                    TMSLogger.m78602d("AppInfoManager", "return local cache id[" + appInfoRequestConfig.getAppId() + "], strategy [" + appInfoStrategyCheckAppInfo + "]");
                    appInfoCallBack.onSuccess(appModel2, appInfoStrategyCheckAppInfo);
                    return;
                }
                AppInfoRequestConfig appInfoRequestConfig3 = appInfoRequestConfig;
                appInfoRequestConfig3.requestScene = AbsAppInfoRequestConfig.AppInfoRequestScene.SYNCLOAD;
                AppInfoResult appInfoResultUpdateAppInfoSync = AppInfoManager.this.updateAppInfoSync(appInfoRequestConfig3);
                if (!appInfoResultUpdateAppInfoSync.isSuccess()) {
                    TMSLogger.m78602d("AppInfoManager", "return sync request appInfo id[" + appInfoRequestConfig.getAppId() + "]");
                    appInfoCallBack.onError(appInfoResultUpdateAppInfoSync.getErrorCode(), appInfoResultUpdateAppInfoSync.getErrorMsg(), appInfoResultUpdateAppInfoSync.getErrorInfo());
                    return;
                }
                if (appInfoStrategyCheckAppInfo != AppInfoStrategy.LOCAL_LOAD && appInfoResultUpdateAppInfoSync.getData() != null) {
                    AppInfoForceUpdateManager.updateLocalForceUpdateConfig(appInfoResultUpdateAppInfoSync.getData());
                }
                appInfoCallBack.onSuccess(appInfoResultUpdateAppInfoSync.getData(), appInfoStrategyCheckAppInfo);
            }
        });
    }

    public void updateAppInfoAsync(final AppInfoRequestConfig appInfoRequestConfig, @Nullable final AppInfoCallBack appInfoCallBack) {
        ((IExecutorService) TMSAdapterManager.getNotNull(IExecutorService.class)).getExecutor(ExecutorType.NETWORK).execute(new Runnable() { // from class: com.taobao.themis.kernel.metaInfo.appinfo.AppInfoManager.2
            @Override // java.lang.Runnable
            public void run() {
                AppInfoResult appInfoResultUpdateAppInfoSync = AppInfoManager.this.updateAppInfoSync(appInfoRequestConfig);
                if (appInfoCallBack == null) {
                    return;
                }
                if (appInfoResultUpdateAppInfoSync.isSuccess() && appInfoResultUpdateAppInfoSync.getData() != null) {
                    appInfoCallBack.onSuccess(appInfoResultUpdateAppInfoSync.getData(), AppInfoStrategy.ASYNC_LOAD);
                } else {
                    appInfoCallBack.onError(appInfoResultUpdateAppInfoSync.getErrorCode(), appInfoResultUpdateAppInfoSync.getErrorMsg(), appInfoResultUpdateAppInfoSync.getErrorInfo());
                }
            }
        });
    }

    public AppInfoResult updateAppInfoSync(AppInfoRequestConfig appInfoRequestConfig) {
        IAppInfoRequestClient iAppInfoRequestClient = (IAppInfoRequestClient) TMSAdapterManager.get(IAppInfoRequestClient.class);
        if (iAppInfoRequestClient == null) {
            return new AppInfoResult(false).setErrorCode("APPINFO_EMPTY_CLIENT").setErrorMsg("empty IAppInfoRequestClient");
        }
        iAppInfoRequestClient.requestAppInfo(appInfoRequestConfig);
        throw null;
    }
}
