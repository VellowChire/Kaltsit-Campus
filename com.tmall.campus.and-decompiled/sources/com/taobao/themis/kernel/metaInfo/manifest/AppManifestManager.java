package com.taobao.themis.kernel.metaInfo.manifest;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.executor.ExecutorType;
import com.taobao.themis.kernel.executor.IExecutorService;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.metaInfo.manifest.preset.ManifestPresetManager;
import com.taobao.themis.kernel.metaInfo.manifest.preset.PresetBaseInfo;
import com.taobao.themis.kernel.metaInfo.manifest.request.ManifestRequestClient;
import com.taobao.themis.kernel.metaInfo.manifest.storage.AppManifestDao;
import com.taobao.themis.kernel.metaInfo.manifest.storage.ManifestStorage;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppManifestManager.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class AppManifestManager {

    @NotNull
    public static final AppManifestManager INSTANCE = new AppManifestManager();

    /* JADX INFO: compiled from: AppManifestManager.kt */
    public interface RequestCallback {
        void onCallback(@NotNull ManifestRequestClient.Result result);
    }

    /* JADX INFO: compiled from: AppManifestManager.kt */
    public enum RequestMode {
        LAUNCH,
        UPDATE,
        NOCACHE
    }

    @Nullable
    public final AppManifestDao loadLocalManifest(@Nullable TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo) {
        String originUrl;
        if (uniAppBaseInfo == null || uniAppBaseInfo.getIsMockManifest() || !TMSUniAppUtils.INSTANCE.canSaveManifest(uniAppBaseInfo)) {
            return null;
        }
        if (TMSConfigUtils.enableManifestPreset() && (originUrl = uniAppBaseInfo.getOriginUrl()) != null && StringsKt__StringsKt.contains$default((CharSequence) originUrl, (CharSequence) "manifest_preset", false, 2, (Object) null)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                String queryParameter = Uri.parse(originUrl).getQueryParameter("manifest_preset");
                if (queryParameter != null) {
                    ManifestPresetManager manifestPresetManager = ManifestPresetManager.INSTANCE;
                    String uniAppId = uniAppBaseInfo.getUniAppId();
                    Intrinsics.checkNotNull(uniAppId);
                    String originUrl2 = uniAppBaseInfo.getOriginUrl();
                    Intrinsics.checkNotNull(originUrl2);
                    AppManifest manifestPreset = manifestPresetManager.getManifestPreset(new PresetBaseInfo(queryParameter, uniAppId, originUrl2));
                    if (manifestPreset == null) {
                        Result.m87511constructorimpl(Unit.INSTANCE);
                    } else {
                        TMSMetaInfoWrapper tMSMetaInfoWrapper = new TMSMetaInfoWrapper(manifestPreset, uniAppBaseInfo);
                        AppManifestDao appManifestDao = new AppManifestDao();
                        appManifestDao.setAppId(tMSMetaInfoWrapper.getAppId());
                        appManifestDao.setVersion(tMSMetaInfoWrapper.getAppVersion());
                        appManifestDao.setAppManifest(manifestPreset);
                        appManifestDao.setLastRequestTimeStamp(System.currentTimeMillis());
                        appManifestDao.setLastUsedTimeStamp(System.currentTimeMillis());
                        TMSLogger.m78606i("AppManifestManager", Intrinsics.stringPlus("loadLocalManifest success, preset: ", queryParameter));
                        return appManifestDao;
                    }
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m87511constructorimpl(ResultKt.createFailure(th));
            }
        }
        String uniAppId2 = uniAppBaseInfo.getUniAppId();
        if (uniAppId2 == null) {
            return null;
        }
        return INSTANCE.findLocalManifest(uniAppId2, RequestMode.LAUNCH);
    }

    @Nullable
    public final AppManifestDao findLocalManifest(@NotNull String id, @NotNull RequestMode requestMode) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requestMode, "requestMode");
        AppManifestDao appManifestDaoSelectManifestById = ManifestStorage.INSTANCE.selectManifestById(id);
        if (appManifestDaoSelectManifestById == null || !INSTANCE.checkManifestCacheValid(appManifestDaoSelectManifestById)) {
            appManifestDaoSelectManifestById = null;
        }
        if (appManifestDaoSelectManifestById != null && requestMode == RequestMode.LAUNCH) {
            appManifestDaoSelectManifestById.setLastUsedTimeStamp(System.currentTimeMillis());
            INSTANCE.saveManifest(appManifestDaoSelectManifestById);
        }
        return appManifestDaoSelectManifestById;
    }

    public final boolean checkManifestCacheValid(AppManifestDao appManifestDao) {
        Date data;
        if ((appManifestDao == null ? null : appManifestDao.getAppManifest()) == null) {
            return false;
        }
        AppManifest appManifest = appManifestDao.getAppManifest();
        Intrinsics.checkNotNull(appManifest);
        Cache cache = appManifest.getCache();
        if (cache == null) {
            return true;
        }
        String expires = cache.getExpires();
        return (expires == null || (data = INSTANCE.parseData(expires)) == null || !new Date().after(data)) && System.currentTimeMillis() - appManifestDao.getLastRequestTimeStamp() < cache.getMaxAge() * ((long) 1000);
    }

    public final Date parseData(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            Result.Companion companion = Result.INSTANCE;
            return simpleDateFormat.parse(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM87514exceptionOrNullimpl = Result.m87514exceptionOrNullimpl(Result.m87511constructorimpl(ResultKt.createFailure(th)));
            if (thM87514exceptionOrNullimpl == null) {
                return null;
            }
            TMSLogger.m78605e("AppManifestManager", thM87514exceptionOrNullimpl);
            return null;
        }
    }

    @NotNull
    public final ManifestRequestClient.Result requestManifestSync(@NotNull String url, @Nullable JSONObject jSONObject, @NotNull RequestMode requestMode) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestMode, "requestMode");
        TMSLogger.m78602d("AppManifestManager", Intrinsics.stringPlus("request manifest with url: ", url));
        ManifestRequestClient.Result resultSyncRequestWithUrl = new ManifestRequestClient().syncRequestWithUrl(url, jSONObject);
        if (resultSyncRequestWithUrl.getSuccess() && resultSyncRequestWithUrl.getSuccessData() != null && requestMode != RequestMode.NOCACHE) {
            AppManifest successData = resultSyncRequestWithUrl.getSuccessData();
            AppManifestDao appManifestDao = new AppManifestDao();
            Intrinsics.checkNotNull(successData);
            AppManifest.AppInfo appInfo = successData.getAppInfo();
            Intrinsics.checkNotNull(appInfo);
            appManifestDao.setAppId(appInfo.getAppId());
            AppManifest.AppInfo appInfo2 = successData.getAppInfo();
            Intrinsics.checkNotNull(appInfo2);
            appManifestDao.setVersion(appInfo2.getVersion());
            appManifestDao.setAppManifest(successData);
            appManifestDao.setLastRequestTimeStamp(System.currentTimeMillis());
            if (requestMode == RequestMode.LAUNCH) {
                appManifestDao.setLastUsedTimeStamp(System.currentTimeMillis());
            }
            saveManifest(appManifestDao);
        }
        return resultSyncRequestWithUrl;
    }

    public final void requestManifestASync(@NotNull final String url, @Nullable final JSONObject jSONObject, @NotNull final RequestMode requestMode, @NotNull final RequestCallback callback) {
        Executor executor;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestMode, "requestMode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IExecutorService iExecutorService = (IExecutorService) TMSAdapterManager.get(IExecutorService.class);
        if (iExecutorService == null || (executor = iExecutorService.getExecutor(ExecutorType.NETWORK)) == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: com.taobao.themis.kernel.metaInfo.manifest.AppManifestManager.requestManifestASync.1
            @Override // java.lang.Runnable
            public final void run() {
                callback.onCallback(AppManifestManager.INSTANCE.requestManifestSync(url, jSONObject, requestMode));
            }
        });
    }

    public final void saveManifest(@NotNull AppManifestDao manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        ManifestStorage.INSTANCE.saveManifest(manifest);
    }

    public final void removeManifest(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ManifestStorage.INSTANCE.removeManifestById(id);
    }

    public final boolean checkManifestValid(@NotNull AppManifest manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        AppManifest.AppInfo appInfo = manifest.getAppInfo();
        String appId = appInfo == null ? null : appInfo.getAppId();
        if (appId != null && !StringsKt__StringsJVMKt.isBlank(appId)) {
            AppManifest.AppInfo appInfo2 = manifest.getAppInfo();
            String version = appInfo2 == null ? null : appInfo2.getVersion();
            if (version != null && !StringsKt__StringsJVMKt.isBlank(version)) {
                AppManifest.AppInfo appInfo3 = manifest.getAppInfo();
                String name = appInfo3 != null ? appInfo3.getName() : null;
                return (name == null || StringsKt__StringsJVMKt.isBlank(name) || manifest.getContainer() == null) ? false : true;
            }
        }
        return false;
    }
}
