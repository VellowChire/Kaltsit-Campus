package com.taobao.phenix.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.taobao.phenix.cache.disk.ThreadPoolExecutorFactory;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.tcommon.core.RuntimeUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class CacheManager {
    public static volatile CacheManager sCacheManager = null;
    public static volatile boolean sInited = false;
    public File file;
    public RandomAccessFile randomAccessFile;
    public ConcurrentSkipListMap<String, Bitmap> hashMap = new ConcurrentSkipListMap<>();
    public ConcurrentSkipListMap<String, BitmapInfo> bitmapInfoHashMap = new ConcurrentSkipListMap<>();
    public AtomicInteger currentOtherBizCount = new AtomicInteger(0);
    public AtomicInteger readOtherBizCount = new AtomicInteger(0);
    public AtomicBoolean saveBitmapSuccess = new AtomicBoolean(false);
    public AtomicBoolean clearBitmapSuccess = new AtomicBoolean(false);

    public static CacheManager getInstance() {
        if (sCacheManager == null) {
            synchronized (CacheManager.class) {
                try {
                    if (sCacheManager == null) {
                        sCacheManager = new CacheManager();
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

    public final void updateFileHeaderWithBitmapInfo(ConcurrentSkipListMap<String, BitmapInfo> concurrentSkipListMap, RandomAccessFile randomAccessFile) throws IOException {
        if (concurrentSkipListMap == null || concurrentSkipListMap.size() == 0 || randomAccessFile == null) {
            return;
        }
        initializeFileHeader(randomAccessFile);
        for (Map.Entry<String, BitmapInfo> entry : concurrentSkipListMap.entrySet()) {
            appendBitmapToFile(entry.getKey(), entry.getValue(), randomAccessFile);
        }
    }

    public final void initializeFileHeader(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.seek(0L);
        randomAccessFile.writeInt(0);
    }

    public final void createCacheFile(Context context) throws FileNotFoundException {
        this.file = new File(context.getFilesDir(), "phenix_home_cache");
        this.randomAccessFile = new RandomAccessFile(this.file, "rw");
    }

    public Bitmap getBitmapFromCache(String str, String str2) {
        if (sInited && this.hashMap.size() > 0) {
            if (this.readOtherBizCount.get() <= 120 && "homepage-ads".equals(str)) {
                return this.hashMap.remove(str2);
            }
            if (this.readOtherBizCount.get() <= 120) {
                this.readOtherBizCount.getAndAdd(1);
            }
            if (this.readOtherBizCount.get() >= 120 && this.hashMap.size() > 0 && this.clearBitmapSuccess.compareAndSet(false, true)) {
                this.hashMap.clear();
            }
        }
        return null;
    }

    public void saveBitmapToCache(String str, String str2, Bitmap bitmap) {
        if (bitmap == null || TextUtils.isEmpty(str2) || this.saveBitmapSuccess.get()) {
            return;
        }
        try {
            if (this.currentOtherBizCount.get() <= 120 && this.bitmapInfoHashMap.size() < 40 && "homepage-ads".equals(str)) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
                bitmap.copyPixelsToBuffer(byteBufferAllocate);
                this.bitmapInfoHashMap.put(str2, new BitmapInfo(bitmap.getWidth(), bitmap.getHeight(), bitmap.getByteCount(), bitmap.getConfig().toString(), byteBufferAllocate.array()));
            } else if (this.currentOtherBizCount.get() < 120) {
                this.currentOtherBizCount.getAndAdd(1);
            }
            if ((this.currentOtherBizCount.get() >= 120 || this.bitmapInfoHashMap.size() >= 40) && this.saveBitmapSuccess.compareAndSet(false, true)) {
                if (RuntimeUtil.isMainThread()) {
                    ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: com.taobao.phenix.manager.CacheManager.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CacheManager.this.saveBitmapToFile();
                        }
                    });
                } else {
                    saveBitmapToFile();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void saveBitmapToFile() {
        try {
            File file = this.file;
            if (file != null && file.exists()) {
                this.file.delete();
            }
            UnitedLog.m78573e("Phenix", "CacheManager saveBitmapToFile. path=phenix_home_cache, size =  " + this.bitmapInfoHashMap.size(), new Object[0]);
            createCacheFile(Phenix.instance().applicationContext());
            updateFileHeaderWithBitmapInfo(this.bitmapInfoHashMap, this.randomAccessFile);
            this.bitmapInfoHashMap.clear();
        } catch (Throwable unused) {
        }
    }

    public boolean inMemory(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : this.hashMap.keySet()) {
            if (!TextUtils.isEmpty(str2) && str2.contains(str)) {
                return true;
            }
        }
        return false;
    }
}
