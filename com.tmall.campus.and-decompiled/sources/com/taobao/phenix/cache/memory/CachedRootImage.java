package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import com.taobao.phenix.common.UnitedLog;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CachedRootImage implements ReleasableReferenceListener {
    public final int mDiskCacheCatalog;
    public final String mDiskCacheKey;
    public final int mDiskPriority;
    public boolean mIsReferenceDirty;
    public final String mMemoryCacheKey;
    public boolean mRecycled;
    public final Set<Integer> mReleasableReferenceSet = new HashSet(2);
    public boolean mReleasedFromCache;

    public abstract int getSize();

    public abstract PassableBitmapDrawable newBitmapDrawable(String str, String str2, int i, int i2, boolean z, Resources resources);

    public void onCanBeRecycled() {
    }

    public void onChange2NotRecycled() {
    }

    public CachedRootImage(String str, String str2, int i, int i2) {
        this.mMemoryCacheKey = str;
        this.mDiskCacheKey = str2;
        this.mDiskCacheCatalog = i;
        this.mDiskPriority = i2;
    }

    public final synchronized void addReference(PassableBitmapDrawable passableBitmapDrawable) {
        if (passableBitmapDrawable == null) {
            return;
        }
        try {
            if (this.mRecycled) {
                this.mRecycled = false;
                onChange2NotRecycled();
            }
            if (this.mIsReferenceDirty) {
                return;
            }
            if (passableBitmapDrawable instanceof ReleasableBitmapDrawable) {
                Set<Integer> set = this.mReleasableReferenceSet;
                Integer numValueOf = Integer.valueOf(passableBitmapDrawable.hashCode());
                if (set.contains(numValueOf)) {
                    this.mIsReferenceDirty = true;
                    UnitedLog.m78579w("ImageRecycle", "references dirty now(last releasable drawable same with the hash is lost), refer=%d, image=%s, drawable=%s", Integer.valueOf(this.mReleasableReferenceSet.size()), this, passableBitmapDrawable);
                } else {
                    this.mReleasableReferenceSet.add(numValueOf);
                    ((ReleasableBitmapDrawable) passableBitmapDrawable).setReleasableReferenceListener(this);
                }
            } else {
                this.mIsReferenceDirty = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void removeFromCache() {
        this.mIsReferenceDirty = true;
    }

    public synchronized void releaseFromCache(boolean z) {
        try {
            if (this.mRecycled && !z) {
                this.mRecycled = false;
                onChange2NotRecycled();
            }
            this.mReleasedFromCache = z;
            UnitedLog.m78568d("ImageRecycle", "release from cache, result=%b, isDirty=%b, refer=%d, image=%s", Boolean.valueOf(z), Boolean.valueOf(this.mIsReferenceDirty), Integer.valueOf(this.mReleasableReferenceSet.size()), this);
            recycleIfPossible();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.taobao.phenix.cache.memory.ReleasableReferenceListener
    public synchronized void onReferenceReleased(ReleasableBitmapDrawable releasableBitmapDrawable) {
        if (releasableBitmapDrawable == null) {
            return;
        }
        this.mReleasableReferenceSet.remove(Integer.valueOf(releasableBitmapDrawable.hashCode()));
        UnitedLog.m78568d("ImageRecycle", "image reference released, isDirty=%b, refer=%d, image=%s, drawable=%s", Boolean.valueOf(this.mIsReferenceDirty), Integer.valueOf(this.mReleasableReferenceSet.size()), this, releasableBitmapDrawable);
        recycleIfPossible();
    }

    @Override // com.taobao.phenix.cache.memory.ReleasableReferenceListener
    public synchronized void onReferenceDowngrade2Passable(ReleasableBitmapDrawable releasableBitmapDrawable) {
        if (releasableBitmapDrawable == null) {
            return;
        }
        this.mIsReferenceDirty = true;
        releasableBitmapDrawable.setReleasableReferenceListener(null);
        this.mReleasableReferenceSet.remove(Integer.valueOf(releasableBitmapDrawable.hashCode()));
        UnitedLog.m78568d("ImageRecycle", "image reference downgraded to passable, isDirty=%b, refer=%d, image=%s, drawable=%s", Boolean.valueOf(this.mIsReferenceDirty), Integer.valueOf(this.mReleasableReferenceSet.size()), this, releasableBitmapDrawable);
    }

    public final void recycleIfPossible() {
        if (this.mRecycled || this.mIsReferenceDirty || !this.mReleasedFromCache || this.mReleasableReferenceSet.size() != 0) {
            return;
        }
        onCanBeRecycled();
        this.mRecycled = true;
    }

    public String getMemoryCacheKey() {
        return this.mMemoryCacheKey;
    }

    public PassableBitmapDrawable newImageDrawableWith(boolean z, Resources resources) {
        PassableBitmapDrawable passableBitmapDrawableNewBitmapDrawable = newBitmapDrawable(this.mMemoryCacheKey, this.mDiskCacheKey, this.mDiskCacheCatalog, this.mDiskPriority, z, resources);
        addReference(passableBitmapDrawableNewBitmapDrawable);
        return passableBitmapDrawableNewBitmapDrawable;
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ", key@" + this.mMemoryCacheKey + ")";
    }
}
