package android.taobao.windvane.cache;

import android.net.Uri;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.DigestUtils;
import android.text.TextUtils;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class WVCacheManager {
    public static WVCacheManager cacheManager;
    public volatile WVFileCache fileCache;
    public volatile WVFileCache imagePool;

    public final WVFileCache getFileCache() {
        if (this.fileCache == null) {
            synchronized (this) {
                try {
                    if (this.fileCache == null) {
                        this.fileCache = WVFileCacheFactory.getInstance().createFileCache(null, "wvcache", 250, true);
                    }
                } finally {
                }
            }
        }
        return this.fileCache;
    }

    public final WVFileCache getImagePool() {
        if (this.imagePool == null) {
            synchronized (this) {
                try {
                    if (this.imagePool == null) {
                        this.imagePool = WVFileCacheFactory.getInstance().createFileCache(null, "wvimage", 300, true);
                    }
                } finally {
                }
            }
        }
        return this.imagePool;
    }

    public static synchronized WVCacheManager getInstance() {
        try {
            if (cacheManager == null) {
                cacheManager = new WVCacheManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return cacheManager;
    }

    public boolean isCacheEnabled(String str) {
        if (!str.contains("_wvcrc=")) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return (uri != null && uri.isHierarchical() && TextUtils.isEmpty(uri.getQueryParameter("_wvcrc=")) && "0".equals(uri.getQueryParameter("_wvcrc="))) ? false : true;
    }

    public boolean writeToFile(WVFileInfo wVFileInfo, byte[] bArr) {
        if (checkCacheDirIsNull()) {
            return false;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (CommonUtils.isImage(wVFileInfo.mimeType)) {
            return getImagePool().write(wVFileInfo, byteBufferWrap);
        }
        String strSha256ToHex = DigestUtils.sha256ToHex(bArr);
        if (strSha256ToHex == null) {
            return false;
        }
        wVFileInfo.sha256ToHex = strSha256ToHex;
        return getFileCache().write(wVFileInfo, byteBufferWrap);
    }

    public String getCacheDir(boolean z) {
        if (checkCacheDirIsNull()) {
            return null;
        }
        if (z) {
            return getImagePool().getDirPath();
        }
        return getFileCache().getDirPath();
    }

    public File getTempDir(boolean z) {
        String str;
        if (checkCacheDirIsNull()) {
            return null;
        }
        if (z) {
            str = getImagePool().getDirPath() + File.separator + "temp";
        } else {
            str = getFileCache().getDirPath() + File.separator + "temp";
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public final boolean checkCacheDirIsNull() {
        return getFileCache() == null || getImagePool() == null;
    }
}
