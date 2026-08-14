package android.taobao.windvane.cache;

import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.file.FileManager;
import android.taobao.windvane.util.StorageMgr;
import android.taobao.windvane.util.TaoLog;

/* JADX INFO: loaded from: classes.dex */
public class WVFileCacheFactory {
    public static WVFileCacheFactory cacheFactory;

    public static synchronized WVFileCacheFactory getInstance() {
        try {
            if (cacheFactory == null) {
                cacheFactory = new WVFileCacheFactory();
            }
        } catch (Throwable th) {
            throw th;
        }
        return cacheFactory;
    }

    public WVFileCache createFileCache(String str, String str2, int i, boolean z) {
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("FileCacheFactory", "createFileCache: " + str + "/" + str2 + " capacity: " + i + " sdcard: " + z);
        }
        if (str2 == null || i < 10) {
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("FileCacheFactory", "createFileCache: url is null, or capacity is too small");
            }
            return null;
        }
        boolean z2 = z && StorageMgr.checkSDCard();
        String strCreateBaseDir = FileManager.createBaseDir(GlobalConfig.context, str, str2, z2);
        String strCreateInnerfileStorage = FileManager.createInnerfileStorage(GlobalConfig.context, str, str2);
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("FileCacheFactory", "base dir: " + strCreateBaseDir);
        }
        WVFileCache wVFileCache = new WVFileCache(strCreateBaseDir, strCreateInnerfileStorage, i, z2);
        if (wVFileCache.init()) {
            return wVFileCache;
        }
        TaoLog.m25w("FileCacheFactory", "init FileCache failed");
        return null;
    }
}
