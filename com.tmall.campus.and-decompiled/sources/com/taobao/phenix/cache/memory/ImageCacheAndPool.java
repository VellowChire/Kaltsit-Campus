package com.taobao.phenix.cache.memory;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import com.taobao.phenix.bitmap.BitmapPool;
import com.taobao.phenix.cache.HotEndLruCache;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.tcommon.log.FLog;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(19)
public class ImageCacheAndPool extends HotEndLruCache<String, CachedRootImage> implements BitmapPool {
    public final Object POOL_LOCK;
    public int mAvailableSize;
    public int mCurrCount;
    public int mHitCount;
    public int mMissCount;
    public NavigableMap<Integer, List<String>> mSizeGroup;

    public ImageCacheAndPool(int i, float f) {
        super(i, f);
        this.POOL_LOCK = new Object();
        this.mSizeGroup = new TreeMap();
        UnitedLog.m78568d("ImageCachePool", "init with maxSize=%K, hotPercent=%.1f%%", Integer.valueOf(i), Float.valueOf(f * 100.0f));
    }

    @Override // com.taobao.phenix.cache.HotEndLruCache
    public int getSize(CachedRootImage cachedRootImage) {
        if (cachedRootImage == null) {
            return 0;
        }
        return cachedRootImage.getSize();
    }

    /* JADX INFO: renamed from: com.taobao.phenix.cache.memory.ImageCacheAndPool$1 */
    public static /* synthetic */ class C208311 {
        public static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$Config;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            $SwitchMap$android$graphics$Bitmap$Config = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_8888.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final int getByteCountFromConfig(Bitmap.Config config) {
        if (config == null) {
            return 0;
        }
        int i = C208311.$SwitchMap$android$graphics$Bitmap$Config[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                i2 = 4;
                if (i != 4) {
                    return 0;
                }
            }
        }
        return i2;
    }

    public final int getStaticImageSize4Pool(CachedRootImage cachedRootImage) {
        Bitmap bitmap;
        if (!(cachedRootImage instanceof StaticCachedImage) || (bitmap = ((StaticCachedImage) cachedRootImage).bitmap) == null || bitmap.isRecycled() || !bitmap.isMutable()) {
            return 0;
        }
        return cachedRootImage.getSize();
    }

    @Override // com.taobao.phenix.cache.HotEndLruCache
    public void onPreEvictedStateChange(boolean z, String str, CachedRootImage cachedRootImage, boolean z2) {
        List<String> list;
        if (z2) {
            cachedRootImage.removeFromCache();
        } else {
            cachedRootImage.releaseFromCache(z);
        }
        synchronized (this.POOL_LOCK) {
            if (!z) {
                try {
                    int staticImageSize4Pool = getStaticImageSize4Pool(cachedRootImage);
                    if (staticImageSize4Pool > 0 && (list = this.mSizeGroup.get(Integer.valueOf(staticImageSize4Pool))) != null) {
                        if (list.remove(str)) {
                            this.mAvailableSize -= staticImageSize4Pool;
                            this.mCurrCount--;
                            UnitedLog.m78568d("BitmapPool", "remove from bitmap pool when not pre-evicted(cache removed=%b), image=%s", Boolean.valueOf(z2), cachedRootImage);
                        }
                        if (list.isEmpty()) {
                            this.mSizeGroup.remove(Integer.valueOf(staticImageSize4Pool));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.taobao.phenix.bitmap.BitmapPool
    public void maxPoolSize(int i) {
        setPreEvictedMaxSize(i);
        UnitedLog.m78568d("BitmapPool", "set preEvictedMaxSize(maxPoolSize=%K) in ImageCacheAndPool", Integer.valueOf(i));
    }

    public void boardPool() {
        if (FLog.isLoggable(3)) {
            UnitedLog.m78568d("BitmapPool", "%K/%K, rate:%.1f%%, hits:%d, misses:%d, count:%d", Integer.valueOf(this.mAvailableSize), Integer.valueOf(maxPreEvictedSize()), Float.valueOf((this.mHitCount * 100.0f) / (r0 + this.mMissCount)), Integer.valueOf(this.mHitCount), Integer.valueOf(this.mMissCount), Integer.valueOf(this.mCurrCount));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    @Override // com.taobao.phenix.bitmap.BitmapPool
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap getFromPool(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap;
        int iIntValue;
        String strRemove;
        CachedRootImage cachedRootImageRemove;
        Bitmap bitmap2;
        int byteCountFromConfig = i * i2 * getByteCountFromConfig(config);
        synchronized (this.POOL_LOCK) {
            bitmap = null;
            if (byteCountFromConfig > 0) {
                try {
                    Map.Entry<Integer, List<String>> entryCeilingEntry = this.mSizeGroup.ceilingEntry(Integer.valueOf(byteCountFromConfig));
                    if (entryCeilingEntry != null) {
                        Integer key = entryCeilingEntry.getKey();
                        iIntValue = key.intValue();
                        if (iIntValue <= byteCountFromConfig * 6) {
                            List<String> value = entryCeilingEntry.getValue();
                            if (value.isEmpty()) {
                                strRemove = null;
                            } else {
                                strRemove = value.remove(0);
                                this.mAvailableSize -= iIntValue;
                                this.mCurrCount--;
                            }
                            if (value.isEmpty()) {
                                this.mSizeGroup.remove(key);
                            }
                        } else {
                            strRemove = null;
                        }
                    } else {
                        strRemove = null;
                        iIntValue = 0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (strRemove != null) {
            cachedRootImageRemove = remove(strRemove, false);
            if ((cachedRootImageRemove instanceof StaticCachedImage) && (bitmap2 = ((StaticCachedImage) cachedRootImageRemove).bitmap) != null && bitmap2.isMutable() && !bitmap2.isRecycled()) {
                try {
                    bitmap2.reconfigure(i, i2, config);
                    bitmap2.setHasAlpha(true);
                    bitmap2.eraseColor(0);
                    bitmap = bitmap2;
                } catch (Throwable th2) {
                    UnitedLog.m78573e("BitmapPool", "reconfigure error, bitmap=%s, throwable=%s", bitmap2, th2);
                }
            }
        } else {
            cachedRootImageRemove = null;
        }
        if (bitmap != null) {
            this.mHitCount++;
            UnitedLog.m78568d("BitmapPool", "get from bitmap pool, width=%d, height=%d, config=%s, redundant=%.1f, image=%s", Integer.valueOf(i), Integer.valueOf(i2), config, Float.valueOf(iIntValue / byteCountFromConfig), cachedRootImageRemove);
        } else {
            this.mMissCount++;
        }
        boardPool();
        return bitmap;
    }

    @Override // com.taobao.phenix.bitmap.BitmapPool
    public boolean putIntoPool(CachedRootImage cachedRootImage) {
        boolean zAdd;
        if (!contains(cachedRootImage.getMemoryCacheKey())) {
            UnitedLog.m78568d("BitmapPool", "cannot put into bitmap pool(cache removed), image=%s", cachedRootImage);
            return false;
        }
        int staticImageSize4Pool = getStaticImageSize4Pool(cachedRootImage);
        if (staticImageSize4Pool <= 0) {
            return false;
        }
        synchronized (this.POOL_LOCK) {
            try {
                List<String> linkedList = this.mSizeGroup.get(Integer.valueOf(staticImageSize4Pool));
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    this.mSizeGroup.put(Integer.valueOf(staticImageSize4Pool), linkedList);
                }
                this.mAvailableSize += staticImageSize4Pool;
                this.mCurrCount++;
                UnitedLog.m78568d("BitmapPool", "put into bitmap pool, size=%d, image=%s", Integer.valueOf(staticImageSize4Pool), cachedRootImage);
                zAdd = linkedList.add(cachedRootImage.getMemoryCacheKey());
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    @Override // com.taobao.phenix.cache.HotEndLruCache, com.taobao.phenix.cache.LruCache
    public final synchronized void clear() {
        super.clear();
        synchronized (this.POOL_LOCK) {
            this.mAvailableSize = 0;
            this.mCurrCount = 0;
            this.mSizeGroup.clear();
        }
    }

    @Override // com.taobao.phenix.cache.HotEndLruCache, com.taobao.phenix.cache.LruCache
    public final CachedRootImage get(String str) {
        CachedRootImage cachedRootImage = (CachedRootImage) super.get(str);
        board("ImageCachePool");
        return cachedRootImage;
    }
}
