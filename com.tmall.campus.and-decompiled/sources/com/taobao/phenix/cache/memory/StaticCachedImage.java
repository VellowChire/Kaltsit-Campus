package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.taobao.phenix.common.SizeUtil;
import com.taobao.phenix.common.UnitedLog;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class StaticCachedImage extends CachedRootImage {
    public static final Map<Bitmap, Map<StaticCachedImage, Boolean>> bitmapGlobalMaps = new WeakHashMap(300);
    public final Bitmap bitmap;
    public final Rect bitmapPadding;
    public StaticImageRecycleListener mRecycleListener;

    public interface StaticImageRecycleListener {
        void recycle(StaticCachedImage staticCachedImage);
    }

    public StaticCachedImage(Bitmap bitmap, Rect rect, String str, String str2, int i, int i2) {
        super(str, str2, i, i2);
        this.bitmap = bitmap;
        this.bitmapPadding = rect;
        addBitmapGlobalReference();
        UnitedLog.m78568d("ImageRecycle", "new image=%s", this);
    }

    public final void addBitmapGlobalReference() {
        Map<Bitmap, Map<StaticCachedImage, Boolean>> map = bitmapGlobalMaps;
        synchronized (map) {
            try {
                Map<StaticCachedImage, Boolean> weakHashMap = map.get(this.bitmap);
                if (weakHashMap == null) {
                    weakHashMap = new WeakHashMap<>(1);
                    map.put(this.bitmap, weakHashMap);
                }
                weakHashMap.put(this, Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public PassableBitmapDrawable newBitmapDrawable(String str, String str2, int i, int i2, boolean z, Resources resources) {
        if (z) {
            return new ReleasableBitmapDrawable(resources, this.bitmap, this.bitmapPadding, str, str2, i, i2);
        }
        return new PassableBitmapDrawable(resources, this.bitmap, this.bitmapPadding, str, str2, i, i2);
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public int getSize() {
        return SizeUtil.getBitmapSize(this.bitmap);
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public void onChange2NotRecycled() {
        UnitedLog.m78568d("ImageRecycle", "image change to not recycled, image=%s", this);
        addBitmapGlobalReference();
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public void onCanBeRecycled() {
        boolean z;
        StaticImageRecycleListener staticImageRecycleListener;
        Map<Bitmap, Map<StaticCachedImage, Boolean>> map = bitmapGlobalMaps;
        synchronized (map) {
            try {
                Map<StaticCachedImage, Boolean> map2 = map.get(this.bitmap);
                z = false;
                if (map2 != null) {
                    map2.remove(this);
                    int size = map2.size();
                    if (size == 0) {
                        map.remove(this.bitmap);
                        UnitedLog.m78568d("ImageRecycle", "bitmap in the image can be recycled now, image=%s", this);
                        z = true;
                    } else {
                        UnitedLog.m78579w("ImageRecycle", "cannot recycled the image(bitmap referenced by %d image still), image=%s", Integer.valueOf(size), this);
                    }
                } else {
                    UnitedLog.m78579w("ImageRecycle", "cannot recycled the image(bitmap has been recycled ever), image=%s", this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (staticImageRecycleListener = this.mRecycleListener) == null) {
            return;
        }
        staticImageRecycleListener.recycle(this);
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public String toString() {
        return "StaticCachedImage(" + Integer.toHexString(hashCode()) + ", bmp@" + this.bitmap + ", key@" + getMemoryCacheKey() + ")";
    }

    public StaticCachedImage setStaticImageRecycleListener(StaticImageRecycleListener staticImageRecycleListener) {
        this.mRecycleListener = staticImageRecycleListener;
        return this;
    }
}
