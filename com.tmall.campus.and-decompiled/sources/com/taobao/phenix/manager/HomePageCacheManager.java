package com.taobao.phenix.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.taobao.phenix.cache.CacheThreadPoolExecutorFactory;
import com.taobao.phenix.cache.memory.LimitedConcurrentHashMap;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class HomePageCacheManager {
    public static volatile HomePageCacheManager sCacheManager = null;
    public static volatile boolean sInited = false;
    public File mHomeAdsFile;
    public File mHomeIconsFile;
    public RandomAccessFile mRandomAdsFile;
    public RandomAccessFile mRandomIconsFile;
    public ConcurrentHashMap<String, Bitmap> mHomeAdsHashMap = new ConcurrentHashMap<>();
    public LimitedConcurrentHashMap<String, BitmapInfo> mHomeAdsInfoHashMap = new LimitedConcurrentHashMap<>(25);
    public ConcurrentHashMap<String, Bitmap> mHomeIconsHashMap = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, BitmapInfo> mHomeIconsInfoHashMap = new ConcurrentHashMap<>();

    public static HomePageCacheManager getInstance() {
        if (sCacheManager == null) {
            synchronized (HomePageCacheManager.class) {
                try {
                    if (sCacheManager == null) {
                        sCacheManager = new HomePageCacheManager();
                    }
                } finally {
                }
            }
        }
        return sCacheManager;
    }

    public final void appendBitmapToFile(String str, BitmapInfo bitmapInfo, RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.seek(0L);
        int i = randomAccessFile.readInt();
        randomAccessFile.seek(0L);
        randomAccessFile.writeInt(i + 1);
        randomAccessFile.seek(randomAccessFile.length());
        randomAccessFile.writeUTF(str);
        randomAccessFile.writeInt(bitmapInfo.width);
        randomAccessFile.writeInt(bitmapInfo.height);
        randomAccessFile.writeUTF(bitmapInfo.config);
        randomAccessFile.writeInt(bitmapInfo.bytes);
        randomAccessFile.write(bitmapInfo.array);
    }

    public final void updateFileHeaderWithBitmapInfo(ConcurrentHashMap<String, BitmapInfo> concurrentHashMap, RandomAccessFile randomAccessFile) throws IOException {
        if (concurrentHashMap == null || concurrentHashMap.size() == 0 || randomAccessFile == null) {
            return;
        }
        initializeFileHeader(randomAccessFile);
        for (Map.Entry<String, BitmapInfo> entry : concurrentHashMap.entrySet()) {
            appendBitmapToFile(entry.getKey(), entry.getValue(), randomAccessFile);
        }
    }

    public final void initializeFileHeader(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.seek(0L);
        randomAccessFile.writeInt(0);
    }

    public final void createAdsCacheFile(Context context, String str) throws FileNotFoundException {
        this.mHomeAdsFile = new File(context.getFilesDir(), str);
        this.mRandomAdsFile = new RandomAccessFile(this.mHomeAdsFile, "rw");
    }

    public final void createIconsCacheFile(Context context, String str) throws FileNotFoundException {
        this.mHomeIconsFile = new File(context.getFilesDir(), str);
        this.mRandomIconsFile = new RandomAccessFile(this.mHomeIconsFile, "rw");
    }

    public Bitmap getBitmapFromCache(String str, String str2) {
        if (!sInited) {
            return null;
        }
        if (TextUtils.equals("home-page-ads", str)) {
            if (this.mHomeAdsHashMap.size() <= 0) {
                return null;
            }
            return this.mHomeAdsHashMap.get(str2);
        }
        if (!TextUtils.equals("home-page-icon", str) || this.mHomeIconsHashMap.size() <= 0) {
            return null;
        }
        return this.mHomeIconsHashMap.get(str2);
    }

    public void saveBitmapToCache(String str, String str2, Bitmap bitmap) {
        if (bitmap == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        boolean zEquals = "home-page-ads".equals(str);
        boolean zEquals2 = "home-page-icon".equals(str);
        if (zEquals || zEquals2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            BitmapInfo bitmapInfo = new BitmapInfo(bitmap.getWidth(), bitmap.getHeight(), bitmap.getByteCount(), bitmap.getConfig().toString(), byteBufferAllocate.array());
            try {
                if (zEquals) {
                    this.mHomeAdsInfoHashMap.put(str2, bitmapInfo);
                    CacheThreadPoolExecutorFactory.submitDelayedTask(new Runnable() { // from class: com.taobao.phenix.manager.HomePageCacheManager.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HomePageCacheManager.this.saveBitmapToFile("phenix_home_cache", true);
                            if (HomePageCacheManager.this.mHomeAdsHashMap.isEmpty()) {
                                return;
                            }
                            HomePageCacheManager.this.mHomeAdsHashMap.clear();
                        }
                    }, 3L);
                } else {
                    this.mHomeIconsInfoHashMap.put(str2, bitmapInfo);
                    CacheThreadPoolExecutorFactory.submitDelayedTask(new Runnable() { // from class: com.taobao.phenix.manager.HomePageCacheManager.2
                        @Override // java.lang.Runnable
                        public void run() {
                            HomePageCacheManager.this.saveBitmapToFile("phenix_home_icon", false);
                            if (HomePageCacheManager.this.mHomeIconsHashMap.isEmpty()) {
                                return;
                            }
                            HomePageCacheManager.this.mHomeIconsHashMap.clear();
                        }
                    }, 3L);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void saveBitmapToFile(String str, boolean z) {
        try {
            if (z) {
                File file = this.mHomeAdsFile;
                if (file != null && file.exists()) {
                    this.mHomeAdsFile.delete();
                }
                createAdsCacheFile(Phenix.instance().applicationContext(), str);
                UnitedLog.m78573e("Phenix", "HomePageCache saveBitmapToAdFile. path=" + str + ", size =  " + this.mHomeAdsInfoHashMap.size(), new Object[0]);
                updateFileHeaderWithBitmapInfo(this.mHomeAdsInfoHashMap, this.mRandomAdsFile);
                return;
            }
            File file2 = this.mHomeIconsFile;
            if (file2 != null && file2.exists()) {
                this.mHomeIconsFile.delete();
            }
            createIconsCacheFile(Phenix.instance().applicationContext(), str);
            UnitedLog.m78573e("Phenix", "HomePageCache saveBitmapToIconFile. path=" + str + ", size =  " + this.mHomeIconsInfoHashMap.size(), new Object[0]);
            updateFileHeaderWithBitmapInfo(this.mHomeIconsInfoHashMap, this.mRandomIconsFile);
        } catch (Throwable unused) {
        }
    }

    public boolean inMemory(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2) && (TextUtils.equals(str, "home-page-ads") || TextUtils.equals(str, "home-page-icon"))) {
                if (TextUtils.equals(str, "home-page-icon")) {
                    if (this.mHomeIconsHashMap.isEmpty()) {
                        return false;
                    }
                    for (String str3 : this.mHomeIconsHashMap.keySet()) {
                        if (!TextUtils.isEmpty(str3) && str3.contains(str2)) {
                            return true;
                        }
                    }
                } else {
                    if (this.mHomeAdsHashMap.isEmpty()) {
                        return false;
                    }
                    for (String str4 : this.mHomeAdsHashMap.keySet()) {
                        if (!TextUtils.isEmpty(str4) && str4.contains(str2)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
