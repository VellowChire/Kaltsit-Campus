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
public class TradeCacheManager {
    public static volatile boolean sInited = false;
    public static volatile TradeCacheManager sTradeCacheManager;
    public File file;
    public RandomAccessFile randomAccessFile;
    public ConcurrentHashMap<String, Bitmap> hashMap = new ConcurrentHashMap<>();
    public LimitedConcurrentHashMap<String, BitmapInfo> bitmapInfoHashMap = new LimitedConcurrentHashMap<>(5);

    public static TradeCacheManager getInstance() {
        if (sTradeCacheManager == null) {
            synchronized (TradeCacheManager.class) {
                try {
                    if (sTradeCacheManager == null) {
                        sTradeCacheManager = new TradeCacheManager();
                    }
                } finally {
                }
            }
        }
        return sTradeCacheManager;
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
        if (concurrentHashMap == null || concurrentHashMap.isEmpty() || randomAccessFile == null) {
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

    public final void createCacheFile(Context context) throws FileNotFoundException {
        this.file = new File(context.getFilesDir(), "phenix_trade_cache");
        this.randomAccessFile = new RandomAccessFile(this.file, "rw");
    }

    public Bitmap getBitmapFromCache(String str, String str2) {
        if (sInited && !this.hashMap.isEmpty() && "32001".equals(str)) {
            return this.hashMap.remove(str2);
        }
        return null;
    }

    public void saveBitmapToCache(String str, String str2, Bitmap bitmap) {
        if (bitmap == null || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            if ("32001".equals(str)) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
                bitmap.copyPixelsToBuffer(byteBufferAllocate);
                this.bitmapInfoHashMap.put(str2, new BitmapInfo(bitmap.getWidth(), bitmap.getHeight(), bitmap.getByteCount(), bitmap.getConfig().toString(), byteBufferAllocate.array()));
                UnitedLog.m78573e("Phenix", "TradeCacheManager saveBitmapToCache. bizId: " + str + " key: " + str2, new Object[0]);
                CacheThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: com.taobao.phenix.manager.TradeCacheManager.1
                    @Override // java.lang.Runnable
                    public void run() {
                        UnitedLog.m78573e("Phenix", "TradeCacheManager writeToFile. size:  " + TradeCacheManager.this.bitmapInfoHashMap.size(), new Object[0]);
                        TradeCacheManager.this.saveBitmapToFile();
                    }
                });
            }
        } catch (Throwable th) {
            UnitedLog.m78573e("Phenix", "TradeCacheManager saveBitmapToCache. save bitmap error" + th.getMessage(), new Object[0]);
        }
    }

    public final void saveBitmapToFile() {
        try {
            File file = this.file;
            if (file != null && file.exists()) {
                this.file.delete();
            }
            createCacheFile(Phenix.instance().applicationContext());
            updateFileHeaderWithBitmapInfo(this.bitmapInfoHashMap, this.randomAccessFile);
        } catch (Throwable th) {
            UnitedLog.m78573e("Phenix", "TradeCacheManager resultImage. saveBitmapToFile" + th.getMessage(), new Object[0]);
        }
    }
}
