package com.taobao.android.dinamicx.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.MotionEvent;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.timer.DXTimerListener;
import com.taobao.android.dinamicx.widget.DXSliderLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeAutoLoopRecyclerView extends DXNativeRecyclerView {
    public static final int TYPE_NESTED_HORIZONTAL = 1;
    public static final int TYPE_NESTED_NONE = 0;
    public static final int TYPE_NESTED_VERTICAL = 2;
    private final int MIN_SCROLL_INSTANCE;
    private int actualCount;
    private boolean autoPlay;
    private boolean avoidFirstIncessantScroll;
    private boolean avoidIncessantScroll;
    private int currentIndex;
    private DinamicXEngine dinamicXEngine;
    private boolean enableInfinityEdgeCheck;
    private int interval;
    private boolean isAnimationPlay;
    private boolean isCanParentTouchWhenEdge_Android;
    private boolean isEnableDetachedStopTimer;
    private boolean isEnableHorizontalEdgeCheck;
    private boolean isInterceptMultipointLock;
    private boolean isInterceptMultipointTouch;
    private boolean isTouched;
    private float mCurrentX;
    private float mCurrentY;
    private DXNativeProgressIndicator mIndicator;
    private Boolean mIsHorizontalScroll;
    private int mNestedDirection;
    private OnAutoLoopTimerListener mOnAutoLoopTimerListener;
    private final BroadcastReceiver mReceiver;
    private boolean manualSwitchEnabled;
    private boolean needManualStop;
    private boolean needManualStopLoopOnMove;
    private boolean needProcessViewLifeCycle;
    private OnPageChangeListener onPageChangeListener;
    private boolean overrideCanScrollHorizontal;
    private LooperRunnable runnable;
    private boolean scrollAble;
    private boolean stopDispatchUp;

    /* JADX INFO: renamed from: x */
    private int f71234x;

    public interface OnAutoLoopTimerListener {
        void onStart(int i, DXNativeProgressIndicator dXNativeProgressIndicator);

        void onStop(int i, DXNativeProgressIndicator dXNativeProgressIndicator);
    }

    public interface OnPageChangeListener {
        void onPageSelected(int i);
    }

    @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView
    public boolean isSlider() {
        return true;
    }

    public OnAutoLoopTimerListener getOnAutoLoopTimerListener() {
        return this.mOnAutoLoopTimerListener;
    }

    public void setNeedManualStopLoopOnMove(boolean z) {
        this.needManualStopLoopOnMove = z;
    }

    public void setOnAutoLoopTimerListener(OnAutoLoopTimerListener onAutoLoopTimerListener) {
        this.mOnAutoLoopTimerListener = onAutoLoopTimerListener;
    }

    public void setEnableInfinityEdgeCheck(boolean z) {
        this.enableInfinityEdgeCheck = z;
    }

    public void setDinamicXEngine(DinamicXEngine dinamicXEngine) {
        this.dinamicXEngine = dinamicXEngine;
    }

    public void setIsCanParentTouchWhenEdge_Android(boolean z) {
        this.isCanParentTouchWhenEdge_Android = z;
    }

    public void setNeedManualStop(boolean z) {
        this.needManualStop = z;
    }

    public void setActualCount(int i) {
        this.actualCount = i;
    }

    public boolean isTouched() {
        return this.isTouched;
    }

    public void setTouched(boolean z) {
        this.isTouched = z;
    }

    private DinamicXEngine getDinamicXEngine() {
        return this.dinamicXEngine;
    }

    public void setIndicator(DXNativeProgressIndicator dXNativeProgressIndicator) {
        this.mIndicator = dXNativeProgressIndicator;
    }

    public DXNativeAutoLoopRecyclerView(@NonNull Context context) {
        super(context);
        this.MIN_SCROLL_INSTANCE = 10;
        this.manualSwitchEnabled = true;
        this.needProcessViewLifeCycle = true;
        this.enableInfinityEdgeCheck = false;
        this.mCurrentX = 0.0f;
        this.mCurrentY = 0.0f;
        this.mIsHorizontalScroll = null;
        this.mNestedDirection = 0;
        this.avoidIncessantScroll = false;
        this.avoidFirstIncessantScroll = false;
        this.needManualStop = false;
        this.isTouched = false;
        this.actualCount = 0;
        this.isInterceptMultipointTouch = true;
        this.isInterceptMultipointLock = false;
        this.scrollAble = true;
        this.needManualStopLoopOnMove = false;
        this.overrideCanScrollHorizontal = false;
        this.isEnableHorizontalEdgeCheck = false;
        this.isAnimationPlay = false;
        this.f71234x = 0;
        this.stopDispatchUp = false;
        this.mReceiver = new BroadcastReceiver() { // from class: com.taobao.android.dinamicx.view.DXNativeAutoLoopRecyclerView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    DXNativeAutoLoopRecyclerView.this.stopTimer();
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (DXNativeAutoLoopRecyclerView.this.isShown()) {
                        DXNativeAutoLoopRecyclerView.this.startTimer();
                    } else {
                        DXNativeAutoLoopRecyclerView.this.stopTimer();
                    }
                }
            }
        };
        new PagerSnapHelper().attachToRecyclerView(this);
        this.mNestedDirection = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        OnAutoLoopTimerListener onAutoLoopTimerListener;
        if (isInfiniteSlider() && this.enableInfinityEdgeCheck) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.stopDispatchUp = false;
                this.f71234x = (int) motionEvent.getX();
                handleScrollConflictWithAngle(motionEvent);
            } else if (action != 1) {
                if (action == 2 && this.isTouched && this.needManualStop) {
                    int x = (int) motionEvent.getX();
                    int i = this.f71234x;
                    if (i - x > 10) {
                        int i2 = this.currentIndex;
                        int i3 = this.actualCount;
                        if (i2 % i3 == i3 - 1) {
                            if (this.isCanParentTouchWhenEdge_Android) {
                                getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            this.stopDispatchUp = true;
                            return false;
                        }
                    }
                    if (x - i > 10 && this.currentIndex % this.actualCount == 0) {
                        this.stopDispatchUp = true;
                        handleScrollConflictWithAngle(motionEvent);
                        return false;
                    }
                }
            } else if (this.stopDispatchUp) {
                handleScrollConflictWithAngle(motionEvent);
                return false;
            }
        }
        if (!isEnabled()) {
            return false;
        }
        if (!this.scrollAble) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.isInterceptMultipointTouch) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1) {
                this.isInterceptMultipointLock = false;
            } else if (actionMasked == 5) {
                this.isInterceptMultipointLock = true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.autoPlay) {
            return super.dispatchTouchEvent(motionEvent);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.manualSwitchEnabled) {
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                this.mCurrentX = motionEvent.getX();
                this.mCurrentY = motionEvent.getY();
                this.mIsHorizontalScroll = null;
                if (!this.needManualStopLoopOnMove) {
                    stopTimer();
                    this.isTouched = true;
                    if (this.needManualStop) {
                        stopTimer();
                    }
                }
            } else if (action2 == 1) {
                this.mCurrentX = 0.0f;
                this.mCurrentY = 0.0f;
                this.mIsHorizontalScroll = null;
                if (!this.needManualStop) {
                    startTimer();
                } else if (this.isTouched && (onAutoLoopTimerListener = this.mOnAutoLoopTimerListener) != null) {
                    onAutoLoopTimerListener.onStop(getCurrentIndex(), this.mIndicator);
                }
            } else if (action2 != 2) {
                if (action2 == 3) {
                }
            } else if (this.mNestedDirection != 0) {
                Boolean bool = this.mIsHorizontalScroll;
                if ((bool != null && bool.booleanValue()) || (this.mIsHorizontalScroll == null && Math.abs(motionEvent.getX() - this.mCurrentX) > 10.0f)) {
                    this.mIsHorizontalScroll = Boolean.TRUE;
                    if (this.mNestedDirection == 1) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        zDispatchTouchEvent = true;
                    } else {
                        zDispatchTouchEvent = false;
                    }
                }
                Boolean bool2 = this.mIsHorizontalScroll;
                if ((bool2 != null && !bool2.booleanValue()) || (this.mIsHorizontalScroll == null && Math.abs(motionEvent.getY() - this.mCurrentY) > 10.0f)) {
                    this.mIsHorizontalScroll = Boolean.FALSE;
                    if (this.mNestedDirection != 2) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
        }
        return zDispatchTouchEvent;
    }

    public void setNestedType(@IntRange(from = 0, m29to = 2) int i) {
        this.mNestedDirection = i;
    }

    @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.scrollAble || !this.manualSwitchEnabled) {
            return true;
        }
        if (this.needManualStopLoopOnMove && motionEvent.getAction() != 0) {
            this.isTouched = true;
            stopTimer();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.scrollAble) {
            return false;
        }
        if (this.isInterceptMultipointTouch) {
            return this.manualSwitchEnabled && super.onInterceptTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            this.isInterceptMultipointLock = false;
        } else if (actionMasked == 5) {
            this.isInterceptMultipointLock = true;
        }
        if (this.isInterceptMultipointLock) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void stopTimer() {
        if (this.autoPlay) {
            if (this.dinamicXEngine != null) {
                DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView stopTimer" + getCurrentIndex());
                this.dinamicXEngine.unregisterTimerListener(this.runnable);
                this.runnable = null;
            }
            try {
                DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView stopTimer   scrollToPosition(getCurrentIndex())" + getCurrentIndex());
                if (this.isAnimationPlay) {
                    scrollToPosition(getCurrentIndex());
                }
                OnAutoLoopTimerListener onAutoLoopTimerListener = this.mOnAutoLoopTimerListener;
                if (onAutoLoopTimerListener != null) {
                    onAutoLoopTimerListener.onStop(getCurrentIndex(), this.mIndicator);
                }
                this.isAnimationPlay = false;
            } catch (Throwable unused) {
                DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView exception method=stopTimer,action=scrollToPosition,position=" + getCurrentIndex());
            }
        }
    }

    public void startTimer() {
        if (this.autoPlay) {
            if (this.runnable == null) {
                this.runnable = new LooperRunnable(this);
                DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(this);
                if ((nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) && nodeFromTagWidgetNodeOnView.getDXRuntimeContext() != null) {
                    this.runnable.setTempleteId(nodeFromTagWidgetNodeOnView.getDXRuntimeContext().getTemplateId());
                }
            }
            if (this.dinamicXEngine != null) {
                DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView startTimer");
                this.dinamicXEngine.registerTimerListener(this.runnable, this.interval);
                OnAutoLoopTimerListener onAutoLoopTimerListener = this.mOnAutoLoopTimerListener;
                if (onAutoLoopTimerListener != null) {
                    onAutoLoopTimerListener.onStart(getCurrentIndex(), this.mIndicator);
                }
                this.isAnimationPlay = true;
            }
        }
    }

    public void setAvoidIncessantScroll(boolean z) {
        this.avoidIncessantScroll = z;
    }

    public boolean getAvoidIncessantScroll() {
        return this.avoidIncessantScroll;
    }

    public boolean getAvoidFirstIncessantScroll() {
        return this.avoidFirstIncessantScroll;
    }

    public void setAvoidFirstIncessantScroll(boolean z) {
        this.avoidFirstIncessantScroll = z;
    }

    @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView onAttachedToWindow" + getCurrentIndex());
            if ((this.needProcessViewLifeCycle || this.isEnableDetachedStopTimer) && this.autoPlay) {
                if (canStartPlay()) {
                    startTimer();
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                getContext().registerReceiver(this.mReceiver, intentFilter);
                DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView registerReceiver mReceiver" + this.mReceiver);
            }
        } catch (Throwable unused) {
        }
    }

    public boolean canStartPlay() {
        return (this.needManualStop && this.isTouched) ? false : true;
    }

    @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
            DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView onDetachedFromWindow" + getCurrentIndex());
            if ((this.needProcessViewLifeCycle || this.isEnableDetachedStopTimer) && this.autoPlay) {
                stopTimer();
                getContext().unregisterReceiver(this.mReceiver);
                DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView unregisterReceiver mReceiver" + this.mReceiver);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView onWindowVisibilityChanged visibility" + i);
        if ((this.needProcessViewLifeCycle || this.isEnableDetachedStopTimer) && this.autoPlay) {
            if (i == 0) {
                OnAutoLoopTimerListener onAutoLoopTimerListener = this.mOnAutoLoopTimerListener;
                if (onAutoLoopTimerListener != null) {
                    onAutoLoopTimerListener.onStart(this.currentIndex, this.mIndicator);
                }
                startTimer();
                return;
            }
            OnAutoLoopTimerListener onAutoLoopTimerListener2 = this.mOnAutoLoopTimerListener;
            if (onAutoLoopTimerListener2 != null) {
                onAutoLoopTimerListener2.onStop(this.currentIndex, this.mIndicator);
            }
            stopTimer();
        }
    }

    public int getInterval() {
        return this.interval;
    }

    public void setInterval(int i) {
        this.interval = i;
    }

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public void setCurrentIndex(int i) {
        this.currentIndex = i;
    }

    public boolean isAutoPlay() {
        return this.autoPlay;
    }

    public void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public void setManualSwitchEnabled(boolean z) {
        this.manualSwitchEnabled = z;
    }

    public int increaseCurrentIndex() {
        int i = this.currentIndex + 1;
        this.currentIndex = i;
        return i;
    }

    public OnPageChangeListener getOnPageChangeListener() {
        return this.onPageChangeListener;
    }

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.onPageChangeListener = onPageChangeListener;
    }

    public void setNeedProcessViewLifeCycle(boolean z) {
        this.needProcessViewLifeCycle = z;
    }

    public void setInterceptMultipointTouch(boolean z) {
        this.isInterceptMultipointTouch = z;
    }

    public boolean isInterceptMultipointTouch() {
        return this.isInterceptMultipointTouch;
    }

    public void setScrollAble(boolean z) {
        this.scrollAble = z;
    }

    public void setOverrideCanScrollHorizontal(boolean z) {
        this.overrideCanScrollHorizontal = z;
    }

    public void setEnableHorizontalEdgeCheck(boolean z) {
        this.isEnableHorizontalEdgeCheck = z;
    }

    public void setEnableDetachedStopTimer(boolean z) {
        this.isEnableDetachedStopTimer = z;
    }

    public static class LooperRunnable implements DXTimerListener {
        private WeakReference<DXNativeAutoLoopRecyclerView> recyclerViewWeakReference;
        private long startTime = System.currentTimeMillis();
        private String templeteId = "";

        public void setTempleteId(String str) {
            this.templeteId = str;
        }

        public LooperRunnable(DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView) {
            this.recyclerViewWeakReference = new WeakReference<>(dXNativeAutoLoopRecyclerView);
        }

        @Override // com.taobao.android.dinamicx.timer.DXTimerListener
        public void onTimerCallback() {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
            if (jCurrentTimeMillis > 10800000 && DXConfigCenter.isDinamicAutoLoopLongTime()) {
                DXError dXError = new DXError("dinamicx");
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_WRANING, 200006);
                dXErrorInfo.reason = "duration " + jCurrentTimeMillis + " tpl " + this.templeteId;
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
                return;
            }
            DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView = this.recyclerViewWeakReference.get();
            if (dXNativeAutoLoopRecyclerView == null) {
                return;
            }
            if (dXNativeAutoLoopRecyclerView.getAvoidIncessantScroll()) {
                try {
                    int iIncreaseCurrentIndex = dXNativeAutoLoopRecyclerView.increaseCurrentIndex();
                    int positionByLayoutManager = getPositionByLayoutManager(dXNativeAutoLoopRecyclerView);
                    int i = iIncreaseCurrentIndex - positionByLayoutManager;
                    if (Math.abs(i) > 10) {
                        if (positionByLayoutManager == 0 && dXNativeAutoLoopRecyclerView.actualCount > 0 && dXNativeAutoLoopRecyclerView.getAvoidFirstIncessantScroll()) {
                            dXNativeAutoLoopRecyclerView.smoothScrollToPosition(iIncreaseCurrentIndex % dXNativeAutoLoopRecyclerView.actualCount);
                        } else {
                            dXNativeAutoLoopRecyclerView.scrollToPosition(iIncreaseCurrentIndex);
                        }
                        DXError dXError2 = new DXError("dinamicx");
                        DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_ERROR, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_ERROR);
                        dXErrorInfo2.reason = "nextPosition = " + iIncreaseCurrentIndex + ";nowPosition = " + positionByLayoutManager + ";Math.abs(nextPosition - nowPosition) > ： " + i + ";interval = " + dXNativeAutoLoopRecyclerView.interval + ";needProcessViewLifeCycle = " + dXNativeAutoLoopRecyclerView.needProcessViewLifeCycle;
                        dXError2.dxErrorInfoList.add(dXErrorInfo2);
                    } else {
                        dXNativeAutoLoopRecyclerView.smoothScrollToPosition(iIncreaseCurrentIndex);
                    }
                } catch (Throwable th) {
                    DXRemoteLog.remoteLoge("DXNativeAutoLoopRecyclerView", "DXNativeAutoLoopRecyclerView", "unexpected exception." + th.getMessage());
                }
            } else {
                dXNativeAutoLoopRecyclerView.smoothScrollToPosition(dXNativeAutoLoopRecyclerView.increaseCurrentIndex());
            }
            OnPageChangeListener onPageChangeListener = dXNativeAutoLoopRecyclerView.getOnPageChangeListener();
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(dXNativeAutoLoopRecyclerView.getCurrentIndex());
            }
        }

        private int getPositionByLayoutManager(@NonNull RecyclerView recyclerView) {
            return ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        boolean zCanScrollHorizontally = super.canScrollHorizontally(i);
        if (!this.overrideCanScrollHorizontal) {
            return zCanScrollHorizontally;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (isInfiniteSlider() && layoutManager != null) {
            zCanScrollHorizontally = (this.enableInfinityEdgeCheck && this.stopDispatchUp) ? false : layoutManager.canScrollHorizontally();
        }
        return zCanScrollHorizontally & this.manualSwitchEnabled;
    }

    private boolean isInfiniteSlider() {
        return getAdapter() instanceof DXSliderLayout.AutoLoopScrollerAdapter;
    }

    @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView
    public void callParentDisallowInterceptTouchEvent(boolean z, float f, float f2) {
        if (z && this.isEnableHorizontalEdgeCheck && f > 0.0f) {
            if (isInfiniteSlider()) {
                if (this.isEnableHorizontalEdgeCheck && this.stopDispatchUp) {
                    z = false;
                }
            } else {
                z &= canScrollHorizontally((int) (-f));
            }
        }
        super.callParentDisallowInterceptTouchEvent(z, f, f2);
    }
}
