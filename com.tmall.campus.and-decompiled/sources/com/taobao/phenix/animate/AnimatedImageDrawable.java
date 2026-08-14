package com.taobao.phenix.animate;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.phenix.cache.memory.PassableBitmapDrawable;
import com.taobao.phenix.chain.DefaultSchedulerSupplier;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.rxm.schedule.SchedulerSupplier;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class AnimatedImageDrawable extends PassableBitmapDrawable {
    public static SchedulerSupplier sOneSchedulerSupplier;
    public int[] mAccruedFrameDurations;
    public boolean mAllowPlaying;
    public AnimatedFramesBuffer mAnimatedFramesBuffer;
    public int mCurrAbsFrameNum;
    public int mCurrRelFrameNum;
    public final int mDurationMs;
    public final int mFrameCount;
    public int[] mFrameDurations;
    public final Handler mHandler;
    public final int mImageHeight;
    public final int mImageWidth;
    public final Runnable mInvalidateTask;
    public boolean mIsPaused;
    public int mLastFrameAbsNum;
    public int mLoopCountAtLastPause;
    public AnimatedLoopListener mLoopListener;
    public int mMaxLoopCount;
    public final Runnable mNextFrameTask;
    public long mNextFrameTaskMs;
    public boolean mOptAnimCacheNum;
    public Bitmap mRenderingBitmap;
    public int mStartFrameMustBeRendered;
    public final Runnable mStartTask;
    public long mStartTimeMs;
    public final Runnable mTimeout4DrawTask;
    public boolean mWaitingForUpdate;

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public static class WeakFrameTask implements Runnable {
        public WeakReference<AnimatedImageDrawable> drawableRef;
        public int type;

        public WeakFrameTask(AnimatedImageDrawable animatedImageDrawable, int i) {
            this.drawableRef = new WeakReference<>(animatedImageDrawable);
            this.type = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AnimatedImageDrawable animatedImageDrawable = this.drawableRef.get();
            if (animatedImageDrawable != null) {
                int i = this.type;
                if (i == 0) {
                    animatedImageDrawable.onStart();
                    return;
                }
                if (i == 1) {
                    animatedImageDrawable.onNextFrame();
                } else if (i == 2) {
                    animatedImageDrawable.doInvalidateSelf();
                } else {
                    if (i != 3) {
                        return;
                    }
                    animatedImageDrawable.onTimeout4Draw();
                }
            }
        }
    }

    public AnimatedImageDrawable(String str, String str2, int i, int i2, AnimatedImage animatedImage) {
        super(str, str2, i, i2);
        this.mStartTask = new WeakFrameTask(this, 0);
        this.mNextFrameTask = new WeakFrameTask(this, 1);
        this.mInvalidateTask = new WeakFrameTask(this, 2);
        this.mTimeout4DrawTask = new WeakFrameTask(this, 3);
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mImageWidth = animatedImage.getWidth();
        this.mImageHeight = animatedImage.getHeight();
        this.mFrameDurations = animatedImage.getFrameDurations();
        this.mMaxLoopCount = animatedImage.getLoopCount();
        this.mFrameCount = animatedImage.getFrameCount();
        this.mStartFrameMustBeRendered = 0;
        this.mLoopCountAtLastPause = 0;
        this.mNextFrameTaskMs = -1L;
        this.mWaitingForUpdate = true;
        this.mAllowPlaying = true;
        this.mDurationMs = accrueAndFixDurations();
        this.mOptAnimCacheNum = Phenix.instance().isOptAnimCacheNum();
        SchedulerSupplier schedulerSupplierUsedInProducer = Phenix.instance().getSchedulerSupplierUsedInProducer();
        if (schedulerSupplierUsedInProducer == null) {
            synchronized (AnimatedImageDrawable.class) {
                try {
                    if (sOneSchedulerSupplier == null) {
                        sOneSchedulerSupplier = new DefaultSchedulerSupplier(null, 0, 3, 8, 5, 1500, 3, 0, 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            schedulerSupplierUsedInProducer = sOneSchedulerSupplier;
        }
        this.mAnimatedFramesBuffer = new AnimatedFramesBuffer(animatedImage, schedulerSupplierUsedInProducer.forDecode(), toString(), this.mOptAnimCacheNum);
    }

    public final int accrueAndFixDurations() {
        this.mAccruedFrameDurations = new int[this.mFrameCount];
        int i = 0;
        for (int i2 = 0; i2 < this.mFrameCount; i2++) {
            int[] iArr = this.mFrameDurations;
            if (iArr[i2] < 11) {
                iArr[i2] = 100;
            }
            this.mAccruedFrameDurations[i2] = i;
            i += iArr[i2];
        }
        return i;
    }

    public final void doInvalidateSelf() {
        this.mWaitingForUpdate = true;
        this.mHandler.removeCallbacks(this.mTimeout4DrawTask);
        this.mHandler.postDelayed(this.mTimeout4DrawTask, 1000L);
        invalidateSelf();
    }

    public void onStart() {
        if (this.mAllowPlaying) {
            if (this.mIsPaused) {
                this.mStartFrameMustBeRendered = this.mCurrRelFrameNum;
            } else {
                this.mCurrRelFrameNum = 0;
                this.mCurrAbsFrameNum = 0;
                this.mStartFrameMustBeRendered = 0;
            }
            doInvalidateSelf();
        }
    }

    public void start() {
        if (this.mDurationMs == 0 || this.mFrameCount < 1) {
            return;
        }
        this.mAllowPlaying = true;
        scheduleSelf(this.mStartTask, SystemClock.uptimeMillis());
    }

    public void onNextFrame() {
        this.mNextFrameTaskMs = -1L;
        if (!this.mAllowPlaying || this.mDurationMs == 0 || this.mFrameCount <= 1) {
            return;
        }
        computeAndScheduleNextFrame(true, false);
    }

    public final int getFrameNumWithTimestamp(int i) {
        int iBinarySearch = Arrays.binarySearch(this.mAccruedFrameDurations, i);
        return iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
    }

    public final void computeAndScheduleNextFrame(boolean z, boolean z2) {
        if (this.mDurationMs == 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.mStartTimeMs;
        int i = this.mDurationMs;
        int i2 = (int) (j / ((long) i));
        int i3 = (int) (j % ((long) i));
        int frameNumWithTimestamp = getFrameNumWithTimestamp(i3);
        boolean z3 = this.mCurrRelFrameNum != frameNumWithTimestamp;
        this.mCurrRelFrameNum = frameNumWithTimestamp;
        int i4 = this.mFrameCount;
        this.mCurrAbsFrameNum = (i2 * i4) + frameNumWithTimestamp;
        if (z) {
            if (z3) {
                UnitedLog.m78568d("AnimatedImage", "%s schedule next frame changed to %d, drawing=%b, now=%d", this, Integer.valueOf(frameNumWithTimestamp), Boolean.valueOf(z2), Long.valueOf(jUptimeMillis));
                doInvalidateSelf();
                return;
            }
            int i5 = (this.mAccruedFrameDurations[frameNumWithTimestamp] + this.mFrameDurations[frameNumWithTimestamp]) - i3;
            int i6 = (frameNumWithTimestamp + 1) % i4;
            long j2 = ((long) i5) + jUptimeMillis + 10;
            long j3 = this.mNextFrameTaskMs;
            if (j3 == -1 || j3 > j2) {
                UnitedLog.m78568d("AnimatedImage", "%s schedule next frame=%d at %d[last:%d], drawing=%b, now=%d", this, Integer.valueOf(i6), Long.valueOf(j2), Long.valueOf(this.mNextFrameTaskMs), Boolean.valueOf(z2), Long.valueOf(jUptimeMillis));
                unscheduleSelf(this.mNextFrameTask);
                scheduleSelf(this.mNextFrameTask, j2);
                this.mNextFrameTaskMs = j2;
            }
        }
    }

    public void setMaxLoopCount(int i) {
        this.mMaxLoopCount = i;
    }

    public void setAnimatedLoopListener(AnimatedLoopListener animatedLoopListener) {
        this.mLoopListener = animatedLoopListener;
    }

    public final boolean updateRenderingBitmap(int i, int i2) {
        Bitmap cachedBitmapAt = this.mAnimatedFramesBuffer.getCachedBitmapAt(i);
        if (cachedBitmapAt == null) {
            return false;
        }
        Bitmap bitmap = this.mRenderingBitmap;
        if (bitmap != null) {
            this.mAnimatedFramesBuffer.freeBitmap(bitmap);
        }
        this.mRenderingBitmap = cachedBitmapAt;
        int i3 = this.mLastFrameAbsNum;
        if (i2 - i3 > 1) {
            UnitedLog.m78579w("AnimatedImage", "%s dropped %d frames", this, Integer.valueOf((i2 - i3) - 1));
        }
        this.mLastFrameAbsNum = i2;
        return true;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Runnable runnable;
        int i;
        AnimatedLoopListener animatedLoopListener;
        UnitedLog.m78568d("AnimatedImage", "%s start to draw, waiting=%b, playing=%b", this, Boolean.valueOf(this.mWaitingForUpdate), Boolean.valueOf(this.mAllowPlaying));
        this.mHandler.removeCallbacks(this.mTimeout4DrawTask);
        if (this.mWaitingForUpdate && (this.mAllowPlaying || this.mRenderingBitmap == null)) {
            int i2 = 0;
            this.mWaitingForUpdate = false;
            try {
                if (this.mStartFrameMustBeRendered >= 0) {
                    this.mStartTimeMs = SystemClock.uptimeMillis() - ((long) this.mAccruedFrameDurations[this.mStartFrameMustBeRendered]);
                }
                computeAndScheduleNextFrame(false, true);
                int i3 = this.mCurrRelFrameNum;
                int i4 = this.mCurrAbsFrameNum;
                int i5 = this.mLastFrameAbsNum;
                boolean zUpdateRenderingBitmap = updateRenderingBitmap(i3, i4);
                UnitedLog.m78568d("AnimatedImage", "%s drew frame=%d|%d, success=%B", this, Integer.valueOf(i3), Integer.valueOf(i4), Boolean.valueOf(zUpdateRenderingBitmap));
                if (zUpdateRenderingBitmap) {
                    boolean z = this.mStartFrameMustBeRendered == i3;
                    if (z) {
                        this.mStartFrameMustBeRendered = -1;
                    }
                    int i6 = this.mLoopCountAtLastPause;
                    int i7 = this.mFrameCount;
                    int i8 = ((i4 + 1) / i7) + i6;
                    boolean z2 = i8 != ((i5 + 1) / i7) + i6;
                    if ((((z && i6 == 0 && i4 == 0) || z2) && (animatedLoopListener = this.mLoopListener) != null && !animatedLoopListener.onLoopCompleted(i8, this.mMaxLoopCount)) || (z2 && (i = this.mMaxLoopCount) != 0 && i8 >= i)) {
                        this.mAllowPlaying = false;
                    } else {
                        computeAndScheduleNextFrame(true, true);
                    }
                    if (!this.mAllowPlaying) {
                        doEnd();
                    }
                }
                boolean z3 = this.mAllowPlaying;
                if (z3 || this.mRenderingBitmap == null) {
                    if (zUpdateRenderingBitmap) {
                        runnable = null;
                        i2 = 1;
                    } else {
                        runnable = this.mInvalidateTask;
                    }
                    if (z3) {
                        this.mAnimatedFramesBuffer.startCacheFrom((i3 + i2) % this.mFrameCount, runnable);
                    } else {
                        this.mAnimatedFramesBuffer.startCacheFrom((i3 + i2) % this.mFrameCount, 1, runnable);
                    }
                }
            } catch (Throwable th) {
                UnitedLog.m78573e("AnimatedImage", "%s frame render error=%s", this, th);
            }
        }
        Bitmap bitmap = this.mRenderingBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, getBounds(), (Paint) null);
        }
    }

    public void pause(boolean z) {
        this.mIsPaused = true;
        this.mAllowPlaying = false;
        if (z) {
            this.mAnimatedFramesBuffer.dropCaches();
        }
        this.mLoopCountAtLastPause += (this.mCurrAbsFrameNum + 1) / this.mFrameCount;
    }

    public void stop() {
        this.mIsPaused = false;
        this.mAllowPlaying = false;
        doEnd();
    }

    public final void doEnd() {
        this.mLoopCountAtLastPause = 0;
        this.mAnimatedFramesBuffer.dropCaches();
    }

    public void onTimeout4Draw() {
        unscheduleSelf(this.mNextFrameTask);
        this.mNextFrameTaskMs = -1L;
        this.mStartFrameMustBeRendered = 0;
        this.mLastFrameAbsNum = 0;
        this.mRenderingBitmap = null;
        doEnd();
        UnitedLog.m78568d("AnimatedImage", "%s timeout for draw, maybe terminate", this);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mImageWidth;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mImageHeight;
    }

    public int getFrameCount() {
        return this.mFrameCount;
    }

    public int getDurationMs() {
        return this.mDurationMs;
    }

    @Override // com.taobao.phenix.cache.memory.PassableBitmapDrawable
    public String toString() {
        return "AnimatedImageDrawable(" + Integer.toHexString(hashCode()) + ", key@" + getMemoryCacheKey() + ")";
    }
}
