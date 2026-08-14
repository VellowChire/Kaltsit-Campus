package com.taobao.monitor.impl.data.fps;

import android.app.Activity;
import android.view.Choreographer;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackCollector;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FPSDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.procedure.IPage;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollFrameCollector extends BaseFrameCollector implements ViewTreeObserver.OnScrollChangedListener, Choreographer.FrameCallback, WindowCallbackProxy.DispatchEventListener {
    public static final String SCROLL_TYPE_FINGER = "fingerScroll";
    public static final String SCROLL_TYPE_VIEW = "viewScroll";
    public boolean isBlockFpsRecordStart;
    public boolean isCurrFrameScrolled;
    public boolean isCurrSecondRecord;
    public boolean isFingerScrollStart;
    public boolean isFirstFrame;
    public boolean isFirstFrameOfScrollPerSec;
    public boolean isStartFingerScroll;
    public boolean isStopped;
    public final WeakReference<Activity> mActivityWeakRef;
    public long mAllBlockFrameCost;
    public int mBlockFrameCount;
    public int mFps;
    public final FPSDispatcher mFpsDispatcher;
    public final FrameMetricsApi24Impl mFrameMetricsApi24Impl;
    public float mFrameStandardCost;
    public int mFrozenFrameCount;
    public long mHitchDuration;
    public int mJankCount;
    public long mLastFrameTime;
    public int mMovieBigJankCount;
    public int mMovieJankCount;
    public int mScaledTouchSlop;
    public long mScrollStartTimeMs;
    public int mSlowFrameCount;
    public final int mTapTimeout;
    public long mTotalTime;
    public long totalScrollTime;

    public ScrollFrameCollector(@NonNull Activity activity, WindowCallbackCollector windowCallbackCollector, @Nullable FrameMetricsApi24Impl frameMetricsApi24Impl) {
        super(activity, windowCallbackCollector);
        this.isStopped = false;
        this.isFirstFrame = true;
        this.mTotalTime = 0L;
        this.mSlowFrameCount = 0;
        this.mJankCount = 0;
        this.mMovieJankCount = 0;
        this.mMovieBigJankCount = 0;
        this.mFrozenFrameCount = 0;
        this.mFps = 0;
        this.mLastFrameTime = -1L;
        this.isCurrSecondRecord = false;
        this.isCurrFrameScrolled = false;
        this.isBlockFpsRecordStart = false;
        this.mAllBlockFrameCost = 0L;
        this.mBlockFrameCount = 0;
        this.mTapTimeout = ViewConfiguration.getTapTimeout();
        this.mHitchDuration = 0L;
        this.mScrollStartTimeMs = 0L;
        this.isStartFingerScroll = false;
        this.isFirstFrameOfScrollPerSec = true;
        this.isFingerScrollStart = false;
        this.mActivityWeakRef = new WeakReference<>(activity);
        this.mFpsDispatcher = getFpsDispatcher();
        this.mFrameMetricsApi24Impl = frameMetricsApi24Impl;
        this.mScaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.mFrameStandardCost = 16.666666f;
    }

    public final FPSDispatcher getFpsDispatcher() {
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("ACTIVITY_FPS_DISPATCHER");
        if (dispatcher instanceof FPSDispatcher) {
            return (FPSDispatcher) dispatcher;
        }
        return null;
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector
    public void onStart() {
        super.onStart();
        Activity activity = this.mActivityWeakRef.get();
        if (activity == null) {
            return;
        }
        BaseFrameCollector.addScrollChangedListener(activity, this);
        BaseFrameCollector.addFrameMetricsAvailableListener(activity, this.mFrameMetricsApi24Impl);
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector
    public void addListenPage(IPage iPage) {
        super.addListenPage(iPage);
        FrameMetricsApi24Impl frameMetricsApi24Impl = this.mFrameMetricsApi24Impl;
        if (frameMetricsApi24Impl == null || !(iPage instanceof Page)) {
            return;
        }
        frameMetricsApi24Impl.listenSubPage((Page) iPage);
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector
    public void removeListenPage(IPage iPage) {
        super.removeListenPage(iPage);
        if (iPage instanceof Page) {
            Page page = (Page) iPage;
            page.increaseScrollDuration(this.totalScrollTime);
            FrameMetricsApi24Impl frameMetricsApi24Impl = this.mFrameMetricsApi24Impl;
            if (frameMetricsApi24Impl != null) {
                frameMetricsApi24Impl.unlistenSubPage(page);
            }
        }
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector
    public void onEnd() {
        super.onEnd();
        this.isStopped = true;
        Activity activity = this.mActivityWeakRef.get();
        if (activity == null) {
            return;
        }
        BaseFrameCollector.removeScrollChangedListener(activity, this);
        BaseFrameCollector.removeFrameMetricsListener(activity, this.mFrameMetricsApi24Impl);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    @RequiresApi(16)
    public void onScrollChanged() {
        this.isCurrSecondRecord = true;
        this.isCurrFrameScrolled = true;
        if (this.isFirstFrameOfScrollPerSec) {
            long jNanoTime = System.nanoTime() / C11367C.MICROS_PER_SECOND;
            this.mLastFrameTime = jNanoTime;
            this.mScrollStartTimeMs = jNanoTime;
            postNextFrame();
            this.isFirstFrameOfScrollPerSec = false;
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        long j2 = j / C11367C.MICROS_PER_SECOND;
        if (this.isCurrSecondRecord) {
            postNextFrame();
        } else {
            this.isFirstFrameOfScrollPerSec = true;
            this.isFingerScrollStart = false;
            notifyScrollEnd();
            recordHitchRateAndReset(this.mLastFrameTime);
        }
        if (this.isFirstFrame) {
            this.mLastFrameTime = j2;
            this.isFirstFrame = false;
            this.isCurrFrameScrolled = false;
            this.isFingerScrollStart = false;
            return;
        }
        if (!this.isCurrSecondRecord) {
            this.mLastFrameTime = j2;
            this.isCurrFrameScrolled = false;
            if (this.isBlockFpsRecordStart) {
                int i = (int) (((((double) this.mBlockFrameCount) * 1.0d) / this.mAllBlockFrameCost) * 1000.0d);
                if (i < 30) {
                    this.mFpsDispatcher.blockFps(i);
                }
                this.isBlockFpsRecordStart = false;
            }
            this.isFingerScrollStart = false;
            return;
        }
        if (this.isStartFingerScroll && !this.isFingerScrollStart) {
            notifyScrollStart();
            this.isFingerScrollStart = true;
        }
        recordValidFrame(j2);
    }

    public final void recordValidFrame(long j) {
        long j2 = j - this.mLastFrameTime;
        this.mLastFrameTime = j;
        if (this.isCurrFrameScrolled) {
            this.totalScrollTime += j2;
        }
        if (this.mTotalTime + j2 > 1000) {
            if (!DispatcherManager.isEmpty(this.mFpsDispatcher)) {
                this.mFpsDispatcher.frameDataPerSecond(this.isStartFingerScroll ? SCROLL_TYPE_FINGER : SCROLL_TYPE_VIEW, this.mFps, this.mJankCount, this.mMovieJankCount, this.mMovieBigJankCount, this.mFrozenFrameCount, this.mSlowFrameCount);
            }
            this.mTotalTime = 0L;
            this.mFps = 0;
            this.mJankCount = 0;
            this.mMovieJankCount = 0;
            this.mMovieBigJankCount = 0;
            this.mFrozenFrameCount = 0;
            this.mSlowFrameCount = 0;
            this.isCurrSecondRecord = false;
            if (!this.isCurrFrameScrolled) {
                return;
            }
        }
        this.isCurrFrameScrolled = false;
        if (j2 > 17) {
            this.mSlowFrameCount++;
            if (j2 > 32) {
                this.mJankCount++;
            }
            if (j2 > 83) {
                this.mMovieJankCount++;
                if (j2 > 125) {
                    this.mMovieBigJankCount++;
                }
            }
            if (j2 > 700) {
                this.mFrozenFrameCount++;
            }
        }
        if (this.isBlockFpsRecordStart) {
            long j3 = this.mAllBlockFrameCost;
            if (j3 > 99.6d && j2 < 17) {
                int i = (int) (((((double) this.mBlockFrameCount) * 1.0d) / j3) * 1000.0d);
                if (i < 30) {
                    this.mFpsDispatcher.blockFps(i);
                }
                this.isBlockFpsRecordStart = false;
            } else {
                this.mAllBlockFrameCost = j3 + j2;
                this.mBlockFrameCount++;
            }
        } else if (j2 > 33.3d && this.isStartFingerScroll) {
            this.isBlockFpsRecordStart = true;
            this.mAllBlockFrameCost = j2;
            this.mBlockFrameCount = 1;
        }
        this.mTotalTime += j2;
        this.mHitchDuration = (long) (this.mHitchDuration + Math.max(j2 - this.mFrameStandardCost, 0.0f));
        this.mFps++;
    }

    public final void recordHitchRateAndReset(long j) {
        if (this.isStartFingerScroll && !DispatcherManager.isEmpty(this.mFpsDispatcher)) {
            if (j - this.mScrollStartTimeMs > 0) {
                this.mFpsDispatcher.scrollHitchRate((int) ((1000.0d / (j - r3)) * this.mHitchDuration));
            }
        }
        this.isStartFingerScroll = false;
        this.mHitchDuration = 0L;
        this.mScrollStartTimeMs = 0L;
    }

    public final void postNextFrame() {
        if (this.isStopped) {
            return;
        }
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector, com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.DispatchEventListener
    public void dispatchTouchEvent(int i, float f, float f2, long j) {
        super.dispatchTouchEvent(i, f, f2, j);
        if (i == 2) {
            float f3 = this.moveX;
            int i2 = this.mScaledTouchSlop;
            if (f3 > i2 || this.moveY > i2) {
                long j2 = this.downTime;
                if (j2 <= 0 || j - j2 <= this.mTapTimeout) {
                    return;
                }
                this.isStartFingerScroll = true;
            }
        }
    }

    public final void notifyScrollStart() {
        FrameMetricsApi24Impl frameMetricsApi24Impl = this.mFrameMetricsApi24Impl;
        if (frameMetricsApi24Impl != null) {
            frameMetricsApi24Impl.onScrollStart(this.isStartFingerScroll ? SCROLL_TYPE_FINGER : SCROLL_TYPE_VIEW);
        }
    }

    public final void notifyScrollEnd() {
        FrameMetricsApi24Impl frameMetricsApi24Impl = this.mFrameMetricsApi24Impl;
        if (frameMetricsApi24Impl != null) {
            frameMetricsApi24Impl.onScrollEnd();
        }
    }
}
