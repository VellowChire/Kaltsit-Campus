package com.taobao.themis.kernel.metaInfo.manifest.storage;

import android.util.LruCache;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.p1475db.TMSDBAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManifestStorage.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class ManifestStorage {

    @NotNull
    public static final ManifestStorage INSTANCE = new ManifestStorage();

    @NotNull
    public static final LruCache<String, AppManifestDao> sRAMCache = new LruCache<>(10);

    @Nullable
    public final AppManifestDao selectManifestById(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LruCache<String, AppManifestDao> lruCache = sRAMCache;
        AppManifestDao appManifestDao = lruCache.get(id);
        if (appManifestDao != null) {
            return (AppManifestDao) JSON.parseObject(JSON.toJSONString(appManifestDao), AppManifestDao.class);
        }
        TMSDBAdapter tMSDBAdapter = (TMSDBAdapter) TMSAdapterManager.get(TMSDBAdapter.class);
        if (tMSDBAdapter == null) {
            return null;
        }
        if (!tMSDBAdapter.isReady()) {
            TMSLogger.m78603e("ManifestStorage", "dbAdapter has not Ready");
            return null;
        }
        List<AppManifestDao> listSelectAppManifest = tMSDBAdapter.selectAppManifest(Intrinsics.stringPlus("SELECT * FROM cached_app_manifest2 WHERE appId=", id));
        AppManifestDao appManifestDao2 = listSelectAppManifest != null ? (AppManifestDao) CollectionsKt___CollectionsKt.getOrNull(listSelectAppManifest, 0) : null;
        if (appManifestDao2 != null) {
            lruCache.put(id, appManifestDao2);
        }
        return appManifestDao2;
    }

    public final void saveManifest(@NotNull AppManifestDao manifestDao) {
        Intrinsics.checkNotNullParameter(manifestDao, "manifestDao");
        TMSDBAdapter tMSDBAdapter = (TMSDBAdapter) TMSAdapterManager.get(TMSDBAdapter.class);
        if (Intrinsics.areEqual(tMSDBAdapter == null ? null : Boolean.valueOf(tMSDBAdapter.insertAppManifest(manifestDao)), Boolean.TRUE)) {
            sRAMCache.put(manifestDao.getAppId(), manifestDao);
        } else {
            TMSLogger.m78603e("ManifestStorage", "saveManifest failed");
        }
    }

    public final void removeManifestById(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        sRAMCache.remove(id);
        String str = "DELETE FROM cached_app_manifest2 WHERE appId='" + id + DinamicTokenizer.TokenSQ;
        TMSDBAdapter tMSDBAdapter = (TMSDBAdapter) TMSAdapterManager.get(TMSDBAdapter.class);
        if (tMSDBAdapter == null) {
            return;
        }
        tMSDBAdapter.execSQL(str);
    }
}
