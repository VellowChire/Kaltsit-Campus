package com.taobao.themis.kernel.p1475db;

import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.metaInfo.appinfo.storage.AppInfoDao;
import com.taobao.themis.kernel.metaInfo.manifest.storage.AppManifestDao;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface TMSDBAdapter extends TMSAdapter {
    boolean execSQL(String str);

    boolean insertAppManifest(AppManifestDao appManifestDao);

    boolean isReady();

    List<AppInfoDao> selectAppInfo(String str);

    List<AppManifestDao> selectAppManifest(String str);
}
