package com.taobao.phenix.animate;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.pexode.common.AshmemBitmapFactory;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.schedule.ScheduleResultWrapper;
import com.taobao.rxm.schedule.ScheduledAction;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.tcommon.core.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AnimatedFramesBuffer {
    public final SparseArray<CachedEntity> mCachedEntities;
    public SparseArray<Runnable> mDecodeFlights;
    public boolean mDecodeRunning;
    public final Scheduler mDecodeScheduler;
    public String mDrawableId;
    public AnimatedFrameCompositor mFrameCompositor;
    public final int mFrameCount;
    public List<Bitmap> mFreeBitmaps;
    public final int mImageHeight;
    public final int mImageWidth;
    public final int mMaxCacheCount;
    public final int mMaxFreeCount;
    public final ScheduledAction mWeakDecodeAction = new WeakDecodeAction(this);
    public final Handler mHandler = new Handler(Looper.getMainLooper());

    public static class CachedEntity {
        public Bitmap bitmap;
        public int references = 0;

        public static /* synthetic */ int access$008(CachedEntity cachedEntity) {
            int i = cachedEntity.references;
            cachedEntity.references = i + 1;
            return i;
        }

        public static /* synthetic */ int access$010(CachedEntity cachedEntity) {
            int i = cachedEntity.references;
            cachedEntity.references = i - 1;
            return i;
        }

        public CachedEntity(Bitmap bitmap) {
            this.bitmap = bitmap;
        }
    }

    public AnimatedFramesBuffer(AnimatedImage animatedImage, Scheduler scheduler, String str, boolean z) {
        this.mDrawableId = str;
        int width = animatedImage.getWidth();
        this.mImageWidth = width;
        int height = animatedImage.getHeight();
        this.mImageHeight = height;
        int frameCount = animatedImage.getFrameCount();
        this.mFrameCount = frameCount;
        int i = 4;
        int iMax = Math.max(1, 5242880 / ((width * height) * 4));
        int iMax2 = Math.max(1, 2097152 / ((width * height) * 4));
        int iMin = Math.min(Math.max(1, frameCount), iMax);
        if (z && !Phenix.instance().lowDeviceLevel()) {
            if (frameCount != 0 && ((double) iMax) / ((double) frameCount) >= 0.4d) {
                i = frameCount;
            } else if (iMax <= 4) {
                i = iMax < 2 ? 2 : iMin;
            }
            this.mMaxCacheCount = i > frameCount ? frameCount : i;
        } else {
            this.mMaxCacheCount = iMin;
        }
        int iMin2 = Math.min(Math.max(1, frameCount / 2), iMax2);
        this.mMaxFreeCount = iMin2;
        this.mDecodeScheduler = scheduler;
        this.mCachedEntities = new SparseArray<>(this.mMaxCacheCount);
        this.mFreeBitmaps = new ArrayList(iMin2);
        this.mDecodeFlights = new SparseArray<>(this.mMaxCacheCount);
        this.mFrameCompositor = new AnimatedFrameCompositor(animatedImage, this, str);
    }

    public synchronized Bitmap getCachedBitmapAt(int i) {
        CachedEntity cachedEntity = this.mCachedEntities.get(i);
        if (cachedEntity == null) {
            return null;
        }
        CachedEntity.access$008(cachedEntity);
        return cachedEntity.bitmap;
    }

    public final CachedEntity newCachedEntityAt(int i) {
        Bitmap bitmapRemove;
        synchronized (this) {
            try {
                bitmapRemove = this.mFreeBitmaps.size() > 0 ? this.mFreeBitmaps.remove(0) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bitmapRemove == null && Pexode.isAshmemSupported()) {
            bitmapRemove = AshmemBitmapFactory.instance().newBitmapWithPin(this.mImageWidth, this.mImageHeight, Bitmap.Config.ARGB_8888);
        }
        if (bitmapRemove == null) {
            bitmapRemove = Bitmap.createBitmap(this.mImageWidth, this.mImageHeight, Bitmap.Config.ARGB_8888);
        }
        this.mFrameCompositor.renderFrame(i, bitmapRemove);
        return new CachedEntity(bitmapRemove);
    }

    public synchronized void startCacheFrom(int i, int i2, Runnable runnable) {
        Preconditions.checkArgument(i >= 0);
        Preconditions.checkArgument(i2 > 0);
        this.mFrameCompositor.getFrameInfoAt(i);
        throw null;
    }

    public void startCacheFrom(int i, Runnable runnable) {
        startCacheFrom(i, this.mMaxCacheCount, runnable);
    }

    public final void onDecodeActionRun() {
        int iKeyAt;
        Runnable runnableValueAt;
        boolean z;
        while (true) {
            synchronized (this) {
                try {
                    if (this.mDecodeFlights.size() <= 0) {
                        this.mDecodeRunning = false;
                        return;
                    } else {
                        iKeyAt = this.mDecodeFlights.keyAt(0);
                        runnableValueAt = this.mDecodeFlights.valueAt(0);
                        this.mDecodeFlights.removeAt(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this) {
                z = this.mCachedEntities.get(iKeyAt) == null;
            }
            if (z) {
                CachedEntity cachedEntityNewCachedEntityAt = newCachedEntityAt(iKeyAt);
                synchronized (this) {
                    this.mCachedEntities.put(iKeyAt, cachedEntityNewCachedEntityAt);
                }
            }
            if (runnableValueAt != null) {
                this.mHandler.post(runnableValueAt);
            }
        }
    }

    public synchronized void freeBitmap(Bitmap bitmap) {
        try {
            int size = this.mCachedEntities.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    CachedEntity cachedEntityValueAt = this.mCachedEntities.valueAt(i);
                    if (cachedEntityValueAt != null && cachedEntityValueAt.bitmap == bitmap) {
                        CachedEntity.access$010(cachedEntityValueAt);
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            if (i == size) {
                recycleAsFreeBitmap(bitmap);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void dropCaches() {
        this.mFrameCompositor.dropCaches();
        this.mDecodeFlights.clear();
        this.mCachedEntities.clear();
        this.mFreeBitmaps.clear();
        UnitedLog.m78568d("AnimatedImage", "%s dropped frame caches", this.mDrawableId);
    }

    public final void recycleAsFreeBitmap(Bitmap bitmap) {
        if (this.mFreeBitmaps.size() >= this.mMaxFreeCount || bitmap == null || !bitmap.isMutable() || bitmap.getWidth() != this.mImageWidth || bitmap.getHeight() != this.mImageHeight || this.mFreeBitmaps.contains(bitmap)) {
            return;
        }
        this.mFreeBitmaps.add(bitmap);
    }

    public static class WeakDecodeAction extends ScheduledAction {
        public WeakReference<AnimatedFramesBuffer> frameBufferRef;

        public WeakDecodeAction(AnimatedFramesBuffer animatedFramesBuffer) {
            super(1, null, null, false);
            this.frameBufferRef = new WeakReference<>(animatedFramesBuffer);
        }

        @Override // com.taobao.rxm.schedule.ScheduledAction
        public void run(Consumer consumer, ScheduleResultWrapper scheduleResultWrapper) {
            AnimatedFramesBuffer animatedFramesBuffer = this.frameBufferRef.get();
            if (animatedFramesBuffer != null) {
                animatedFramesBuffer.onDecodeActionRun();
            }
        }
    }
}
