package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: loaded from: classes6.dex */
public class PassableBitmapDrawable extends BitmapDrawable {
    public Rect mBitmapPadding;
    public int mDiskCacheCatalog;
    public String mDiskCacheKey;
    public int mDiskPriority;
    public boolean mFromDisk;
    public boolean mFromMemory;
    public boolean mFromSecondary;
    public boolean mIsNinePatch;
    public String mMemoryCacheKey;
    public boolean mNeedRefresh;

    public PassableBitmapDrawable(Resources resources, Bitmap bitmap, Rect rect, String str, String str2, int i, int i2) {
        super(resources, bitmap);
        this.mBitmapPadding = rect;
        this.mIsNinePatch = (bitmap == null || bitmap.getNinePatchChunk() == null || !NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk())) ? false : true;
        init(str, str2, i, i2);
    }

    public PassableBitmapDrawable(String str, String str2, int i, int i2) {
        init(str, str2, i, i2);
    }

    public final void init(String str, String str2, int i, int i2) {
        this.mMemoryCacheKey = str;
        this.mDiskCacheKey = str2;
        this.mDiskCacheCatalog = i;
        this.mDiskPriority = i2;
    }

    public NinePatchDrawable convert2NinePatchDrawable() {
        if (!this.mIsNinePatch) {
            return null;
        }
        Bitmap bitmap = getBitmap();
        byte[] ninePatchChunk = bitmap.getNinePatchChunk();
        Rect rect = this.mBitmapPadding;
        if (rect == null) {
            rect = new Rect();
        }
        return new NinePatchDrawable(bitmap, ninePatchChunk, rect, null);
    }

    public String getMemoryCacheKey() {
        return this.mMemoryCacheKey;
    }

    public boolean isFromMemory() {
        return this.mFromMemory;
    }

    public boolean isFromDisk() {
        return this.mFromDisk;
    }

    public boolean isFromSecondary() {
        return this.mFromSecondary;
    }

    public void fromSecondary(boolean z) {
        this.mFromSecondary = z;
    }

    public void fromMemory(boolean z) {
        this.mFromMemory = z;
    }

    public boolean isNeedRefresh() {
        return this.mNeedRefresh;
    }

    public void needRefresh(boolean z) {
        this.mNeedRefresh = z;
    }

    public void fromDisk(boolean z) {
        this.mFromDisk = z;
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ", key@" + this.mMemoryCacheKey + ")";
    }
}
