package com.taobao.monitor.impl.data.fps;

import android.app.Activity;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.application.common.IScrollListener;
import com.taobao.application.common.impl.ApmImpl;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackCollector;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollHitchRateV2Collector extends BaseFrameCollector implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnDrawListener, Choreographer.FrameCallback, WindowCallbackProxy.DispatchEventListener {
    public boolean isCurrFrameScrolled;
    public boolean isFirstFrameOfPage;
    public boolean isFirstFrameOfScroll;
    public boolean isStartFingerScroll;
    public final FrameMetricsApi24Impl mFrameMetricsApi24Impl;
    public double mHitchDuration;
    public long mLastFrameTimeNanos;
    public final int mScaledTouchSlop;
    public double mScrollDuration;
    public long mScrollStartTimeNanos;
    public int unscrolledFrameCount;

    public ScrollHitchRateV2Collector(@NonNull Activity activity, WindowCallbackCollector windowCallbackCollector, @Nullable FrameMetricsApi24Impl frameMetricsApi24Impl) {
        super(activity, windowCallbackCollector);
        this.isFirstFrameOfPage = true;
        this.isCurrFrameScrolled = false;
        this.isFirstFrameOfScroll = true;
        this.isStartFingerScroll = false;
        this.mLastFrameTimeNanos = -1L;
        this.mHitchDuration = 0.0d;
        this.mScrollDuration = 0.0d;
        this.mScrollStartTimeNanos = 0L;
        this.unscrolledFrameCount = 0;
        this.mScaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.mFrameMetricsApi24Impl = frameMetricsApi24Impl;
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector
    public void onStart() {
        super.onStart();
        BaseFrameCollector.addScrollChangedListener(this.mActivityWeakRef.get(), this);
        ViewTreeObserver viewTreeObserver = BaseFrameCollector.getViewTreeObserver(this.mActivityWeakRef.get());
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.addOnDrawListener(this);
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector
    public void onEnd() {
        super.onEnd();
        BaseFrameCollector.removeScrollChangedListener(this.mActivityWeakRef.get(), this);
        Choreographer.getInstance().removeFrameCallback(this);
        ViewTreeObserver viewTreeObserver = BaseFrameCollector.getViewTreeObserver(this.mActivityWeakRef.get());
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnDrawListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        this.isCurrFrameScrolled = true;
        if (this.isFirstFrameOfScroll) {
            long jNanoTime = System.nanoTime();
            this.mLastFrameTimeNanos = jNanoTime;
            this.mScrollStartTimeNanos = jNanoTime;
            this.isFirstFrameOfScroll = false;
            postNextFrame();
            ApmImpl.instance().getScrollListenerGroup().onScrollStart(this.mActivityWeakRef.get(), this.isStartFingerScroll ? 1 : 2);
            DataLoggerUtils.logEvent("ScrollHitchRateV2", "ScrollBegin");
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        if (this.isFirstFrameOfScroll && this.isStartFingerScroll) {
            this.isStartFingerScroll = false;
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (!this.isCurrFrameScrolled && this.unscrolledFrameCount >= 1) {
            notifyScrollEnd(recordHitchRateAndReset(this.mLastFrameTimeNanos));
            ApmImpl.instance().getScrollListenerGroup().onStopMonitorDoFrame();
            return;
        }
        postNextFrame();
        if (!this.isCurrFrameScrolled && j == this.mLastFrameTimeNanos) {
            j = System.nanoTime();
        }
        long j2 = this.mLastFrameTimeNanos;
        long j3 = j2 > 0 ? j - j2 : 0L;
        this.mLastFrameTimeNanos = j;
        if (!this.isCurrFrameScrolled) {
            this.unscrolledFrameCount++;
            recordValidFrame(j, j3);
            return;
        }
        this.isCurrFrameScrolled = false;
        if (this.isFirstFrameOfPage) {
            this.isFirstFrameOfPage = false;
            ApmImpl.instance().getScrollListenerGroup().onStopMonitorDoFrame();
        } else {
            this.unscrolledFrameCount = 0;
            recordValidFrame(j, j3);
        }
    }

    public final void recordValidFrame(long j, long j2) {
        ApmImpl.instance().getScrollListenerGroup().onDoFrame(j);
        this.mHitchDuration += (double) Math.max(j2 - (getFrameStandardCostMs() * 1000000.0f), 0.0f);
        this.mScrollDuration += Math.max(j2, 0L);
    }

    public final int recordHitchRateAndReset(long j) {
        int i = -1;
        if (this.isStartFingerScroll) {
            long j2 = this.mScrollStartTimeNanos;
            if (j2 > 0 && j - j2 > 100000000) {
                int i2 = (int) ((this.mHitchDuration * 1000.0d) / this.mScrollDuration);
                if (dispatchScrollHitchRateV2(i2, j2 / C11367C.MICROS_PER_SECOND)) {
                    i = i2;
                }
            }
        }
        this.isStartFingerScroll = false;
        this.isFirstFrameOfScroll = true;
        this.mHitchDuration = 0.0d;
        this.mScrollDuration = 0.0d;
        this.mScrollStartTimeNanos = 0L;
        this.mLastFrameTimeNanos = -1L;
        this.unscrolledFrameCount = 0;
        return i;
    }

    private void postNextFrame() {
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // com.taobao.monitor.impl.data.fps.BaseFrameCollector, com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.DispatchEventListener
    public void dispatchTouchEvent(int i, float f, float f2, long j) {
        super.dispatchTouchEvent(i, f, f2, j);
        if (2 == i) {
            float f3 = this.moveX;
            int i2 = this.mScaledTouchSlop;
            if ((f3 > i2 || this.moveY > i2) && this.downTime > 0) {
                this.isStartFingerScroll = true;
            }
        }
    }

    public final boolean dispatchScrollHitchRateV2(int i, long j) {
        boolean z = false;
        for (Map.Entry<Page, Long> entry : this.listenPages.entrySet()) {
            Long value = entry.getValue();
            if (value != null && j >= value.longValue()) {
                entry.getKey().getPageDataSetter().addStatisticListElement("scrollHitchRateV2", Integer.valueOf(i));
                z = true;
            }
        }
        return z;
    }

    public final void notifyScrollEnd(int i) {
        String string;
        if (this.mFrameMetricsApi24Impl != null) {
            StringBuilder sb = new StringBuilder();
            Queue<FrameMetrics> queueBlockSnapshot = this.mFrameMetricsApi24Impl.blockSnapshot();
            if (queueBlockSnapshot != null) {
                Iterator<FrameMetrics> it = queueBlockSnapshot.iterator();
                while (it.hasNext()) {
                    FrameMetricsApi24Impl.toFrameMetricsString(sb, it.next());
                    if (it.hasNext()) {
                        sb.append("~~~~\n");
                    } else {
                        sb.append("\n");
                    }
                }
            }
            string = sb.toString();
        } else {
            string = null;
        }
        IScrollListener scrollListenerGroup = ApmImpl.instance().getScrollListenerGroup();
        scrollListenerGroup.onScrollEnd(this.mActivityWeakRef.get(), string);
        scrollListenerGroup.onScrollEnd(this.mActivityWeakRef.get(), i, string);
    }
}
