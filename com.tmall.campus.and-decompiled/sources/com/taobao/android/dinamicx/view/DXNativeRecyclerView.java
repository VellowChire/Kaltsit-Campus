package com.taobao.android.dinamicx.view;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.expose.ExposeHelper;
import com.taobao.android.dinamicx.widget.recycler.expose.ExposeHelperBuilder;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeDistinctCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IRepeatExposeCallback;
import com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager.StackLayoutManager;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeRecyclerView extends RecyclerView {
    private CLipRadiusHandler cLipRadiusHandler;
    private int contentHorizontalLength;
    private int contentOffsetX;
    private int contentOffsetY;
    private int contentVerticalLength;
    private boolean enableSmoothScroll;
    private long exposeTime;
    private boolean isClick;
    private int lastX;
    private int lastY;
    private float mActionDownX;
    private float mActionDownY;
    private ExposeHelper mExposeHelper;
    private int mScrolledX;
    private int mScrolledY;
    private int needFixScrollConflict;
    private boolean needScrollAfterLayout;
    private OnTapListener onTapListener;
    private Parcelable saveInstanceState;
    private Parcelable state;
    private double velocitySpeed;

    public interface ExposeCallback {
        void onExpose(int i);

        void onRepeatExpose(int i);

        void onRepeatRemoved(int i);
    }

    public double getValidScrollAngle() {
        return 1.0471975511965976d;
    }

    public boolean isSlider() {
        return false;
    }

    public DXNativeRecyclerView(Context context) {
        super(context);
        this.exposeTime = 0L;
        this.needFixScrollConflict = 0;
        this.velocitySpeed = -1.0d;
        this.enableSmoothScroll = false;
        this.lastX = 0;
        this.lastY = 0;
    }

    public DXNativeRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.exposeTime = 0L;
        this.needFixScrollConflict = 0;
        this.velocitySpeed = -1.0d;
        this.enableSmoothScroll = false;
        this.lastX = 0;
        this.lastY = 0;
    }

    public DXNativeRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.exposeTime = 0L;
        this.needFixScrollConflict = 0;
        this.velocitySpeed = -1.0d;
        this.enableSmoothScroll = false;
        this.lastX = 0;
        this.lastY = 0;
    }

    public void initExposeHelper(JSONObject jSONObject, final ExposeCallback exposeCallback) {
        float fFloatValue = 0.5f;
        if (jSONObject != null) {
            iIntValue = jSONObject.getInteger(DXDataParserVideoControlConfig.PLAY_DELAY) != null ? jSONObject.getInteger(DXDataParserVideoControlConfig.PLAY_DELAY).intValue() : 300;
            if (jSONObject.getFloat(DXDataParserVideoControlConfig.VIEW_AREA_PERCENT) != null) {
                fFloatValue = jSONObject.getFloat(DXDataParserVideoControlConfig.VIEW_AREA_PERCENT).floatValue();
            }
        }
        ExposeHelper exposeHelper = this.mExposeHelper;
        if (exposeHelper != null) {
            exposeHelper.detach();
        }
        this.mExposeHelper = new ExposeHelperBuilder(this, new IExposeCallback() { // from class: com.taobao.android.dinamicx.view.DXNativeRecyclerView.3
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeCallback
            public void expose(int i) {
                ExposeCallback exposeCallback2 = exposeCallback;
                if (exposeCallback2 == null) {
                    return;
                }
                exposeCallback2.onExpose(i);
            }
        }).repeatExposeCallback(ExposeHelperBuilder.REPEAT_MODE.CELL_REPEAT, new IRepeatExposeCallback() { // from class: com.taobao.android.dinamicx.view.DXNativeRecyclerView.2
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IRepeatExposeCallback
            public void repeatExpose(int i) {
                ExposeCallback exposeCallback2 = exposeCallback;
                if (exposeCallback2 == null) {
                    return;
                }
                exposeCallback2.onRepeatExpose(i);
            }

            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IRepeatExposeCallback
            public void repeatRemoved(int i) {
                ExposeCallback exposeCallback2 = exposeCallback;
                if (exposeCallback2 == null) {
                    return;
                }
                exposeCallback2.onRepeatRemoved(i);
            }
        }).distinct(new IExposeDistinctCallback() { // from class: com.taobao.android.dinamicx.view.DXNativeRecyclerView.1
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeDistinctCallback
            public String distinct(int i) {
                return i + "";
            }
        }).spaceFactor(fFloatValue).timeFactor(iIntValue).build();
    }

    public void clearExposeCache() {
        ExposeHelper exposeHelper = this.mExposeHelper;
        if (exposeHelper != null) {
            exposeHelper.refreshCache();
        }
    }

    public void triggerExpose() {
        ExposeHelper exposeHelper = this.mExposeHelper;
        if (exposeHelper != null) {
            exposeHelper.exposeCache();
        }
    }

    public void setClipRadiusHandler(CLipRadiusHandler cLipRadiusHandler) {
        this.cLipRadiusHandler = cLipRadiusHandler;
    }

    public CLipRadiusHandler getCLipRadiusHandler() {
        return this.cLipRadiusHandler;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            this.state = onSaveInstanceState();
            ExposeHelper exposeHelper = this.mExposeHelper;
            if (exposeHelper != null) {
                exposeHelper.attach();
            }
        } catch (Throwable th) {
            DXError dXError = new DXError("DinamicX");
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo("native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_ERROR_CODE_RECYCLER_VIEW_ERROR_200007);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            if (dXError.dxErrorInfoList == null) {
                dXError.dxErrorInfoList = new ArrayList();
            }
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(this);
            if (nodeFromTagWidgetNodeOnView != null && nodeFromTagWidgetNodeOnView.getDXRuntimeContext() != null) {
                dXError.dxTemplateItem = nodeFromTagWidgetNodeOnView.getDXRuntimeContext().getDxTemplateItem();
            }
            DXAppMonitor.trackerError(dXError);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
            Parcelable parcelable = this.state;
            if (parcelable != null) {
                onRestoreInstanceState(parcelable);
            }
            ExposeHelper exposeHelper = this.mExposeHelper;
            if (exposeHelper != null) {
                exposeHelper.detach();
            }
        } catch (Throwable th) {
            DXError dXError = new DXError("DinamicX");
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo("native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_ERROR_CODE_RECYCLER_VIEW_ERROR_200008);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            if (dXError.dxErrorInfoList == null) {
                dXError.dxErrorInfoList = new ArrayList();
            }
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(this);
            if (nodeFromTagWidgetNodeOnView != null && nodeFromTagWidgetNodeOnView.getDXRuntimeContext() != null) {
                dXError.dxTemplateItem = nodeFromTagWidgetNodeOnView.getDXRuntimeContext().getDxTemplateItem();
            }
            DXAppMonitor.trackerError(dXError);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        CLipRadiusHandler cLipRadiusHandler = this.cLipRadiusHandler;
        if (cLipRadiusHandler == null) {
            super.dispatchDraw(canvas);
        } else {
            if (cLipRadiusHandler.isUseClipOutLine()) {
                super.dispatchDraw(canvas);
                return;
            }
            this.cLipRadiusHandler.beforeDispatchDraw(this, canvas);
            super.dispatchDraw(canvas);
            this.cLipRadiusHandler.afterDispatchDraw(this, canvas);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            super.onLayout(z, i, i2, i3, i4);
            if (this.needScrollAfterLayout) {
                if (this.enableSmoothScroll) {
                    smoothScrollBy(this.contentOffsetX, this.contentOffsetY, new DecelerateInterpolator());
                } else {
                    scrollBy(this.contentOffsetX, this.contentOffsetY);
                }
                this.contentOffsetX = 0;
                this.contentOffsetY = 0;
                this.needScrollAfterLayout = false;
            }
            ExposeHelper exposeHelper = this.mExposeHelper;
            if (exposeHelper != null) {
                exposeHelper.exposeCache();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        super.onScrolled(i, i2);
        if (this.mExposeHelper != null) {
            if (System.currentTimeMillis() - this.exposeTime > 500) {
                this.mExposeHelper.exposeCache();
            }
            this.exposeTime = System.currentTimeMillis();
        }
        this.mScrolledX += i;
        this.mScrolledY += i2;
    }

    public int getScrolledX() {
        return this.mScrolledX;
    }

    public int getScrolledY() {
        return this.mScrolledY;
    }

    public void setScrolledX(int i) {
        this.mScrolledX = i;
    }

    public void setScrolledY(int i) {
        this.mScrolledY = i;
    }

    public Parcelable getSaveInstanceState() {
        return this.saveInstanceState;
    }

    public void setSaveInstanceState(Parcelable parcelable) {
        this.saveInstanceState = parcelable;
    }

    public boolean isNeedScrollAfterLayout() {
        return this.needScrollAfterLayout;
    }

    public void setEnableSmoothScroll(boolean z) {
        this.enableSmoothScroll = z;
    }

    public void needScrollAfterLayout(int i, int i2, int i3, int i4) {
        needScrollAfterLayout(i, i2, i3, i4, false);
    }

    public void needScrollAfterLayout(int i, int i2, int i3, int i4, boolean z) {
        this.needScrollAfterLayout = true;
        if (i3 < this.contentHorizontalLength) {
            this.contentOffsetX = i;
            this.mScrolledX = 0;
            if (z) {
                DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.view.DXNativeRecyclerView.4
                    @Override // java.lang.Runnable
                    public void run() {
                        DXNativeRecyclerView.this.scrollToPosition(0);
                    }
                });
            } else {
                scrollToPosition(0);
            }
        } else {
            this.contentOffsetX = i - this.mScrolledX;
        }
        if (i4 < this.contentVerticalLength) {
            this.contentOffsetY = i2;
            this.mScrolledY = 0;
            scrollToPosition(0);
        } else {
            this.contentOffsetY = i2 - this.mScrolledY;
        }
        this.contentHorizontalLength = i3;
        this.contentVerticalLength = i4;
    }

    public void setContentHorizontalLength(int i) {
        this.contentHorizontalLength = i;
    }

    public void setContentVerticalLength(int i) {
        this.contentVerticalLength = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.needFixScrollConflict != 0) {
            if (checkHandleScrollConflictWithAngle()) {
                handleScrollConflictWithAngle(motionEvent);
            } else {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int action = motionEvent.getAction();
                if (action == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else if (action == 2) {
                    int iAbs = Math.abs(rawX - this.lastX);
                    int iAbs2 = Math.abs(rawY - this.lastY);
                    if (this.needFixScrollConflict == 1) {
                        RecyclerView.LayoutManager layoutManager = getLayoutManager();
                        if (layoutManager instanceof StackLayoutManager) {
                            boolean z = ((StackLayoutManager) layoutManager).getFirstVisibleItemMovePercent() != 0.0f;
                            ViewParent parent = getParent();
                            if (iAbs < iAbs2 && !z) {
                                z = false;
                            }
                            parent.requestDisallowInterceptTouchEvent(z);
                        } else {
                            getParent().requestDisallowInterceptTouchEvent(iAbs >= iAbs2);
                        }
                    }
                    this.lastX = rawX;
                    this.lastY = rawY;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.onTapListener != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.isClick = true;
                return true;
            }
            if (action != 1) {
                if (action == 2 || action == 3) {
                    this.isClick = false;
                }
            } else if (this.isClick) {
                this.onTapListener.onTap();
                this.isClick = false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTapListener(OnTapListener onTapListener) {
        this.onTapListener = onTapListener;
    }

    public void setNeedFixScrollConflict(int i) {
        this.needFixScrollConflict = i;
    }

    public void setVelocitySpeed(double d) {
        this.velocitySpeed = d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i, int i2) {
        if (DXConfigCenter.isOptimizeScrollTouch() && this.needFixScrollConflict == 1 && (getLayoutManager() instanceof DXLinearLayoutManager) && ((DXLinearLayoutManager) getLayoutManager()).getOrientation() == 0) {
            if (i > 0 && !canScrollHorizontally(1)) {
                return false;
            }
            if (i < 0 && !canScrollHorizontally(-1)) {
                return false;
            }
        }
        double d = this.velocitySpeed;
        if (d > 0.0d) {
            return super.fling((int) (((double) i) * d), (int) (((double) i2) * d));
        }
        return super.fling(i, i2);
    }

    public void handleScrollConflictWithAngle(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.mActionDownX = motionEvent.getX();
            this.mActionDownY = motionEvent.getY();
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (motionEvent.getX() - this.mActionDownX == 0.0f) {
                    return;
                }
                boolean z2 = Math.atan((double) Math.abs((motionEvent.getY() - this.mActionDownY) / (motionEvent.getX() - this.mActionDownX))) < getValidScrollAngle();
                RecyclerView.LayoutManager layoutManager = getLayoutManager();
                if (layoutManager instanceof StackLayoutManager) {
                    boolean z3 = ((StackLayoutManager) layoutManager).getFirstVisibleItemMovePercent() != 0.0f;
                    ViewParent parent = getParent();
                    if (!z2 && !z3) {
                        z = false;
                    }
                    parent.requestDisallowInterceptTouchEvent(z);
                    return;
                }
                callParentDisallowInterceptTouchEvent(z2 & canScrollHorizontally((int) (this.mActionDownX - motionEvent.getX())), motionEvent.getX() - this.mActionDownX, motionEvent.getY() - this.mActionDownY);
                return;
            }
            if (action != 3) {
                return;
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
    }

    public void callParentDisallowInterceptTouchEvent(boolean z, float f, float f2) {
        getParent().requestDisallowInterceptTouchEvent(z);
    }

    private boolean checkHandleScrollConflictWithAngle() {
        DXRuntimeContext dXRuntimeContext;
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(this);
        if (!(nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) || (dXRuntimeContext = nodeFromTagWidgetNodeOnView.getDXRuntimeContext()) == null) {
            return false;
        }
        return dXRuntimeContext.getEngineContext().isFixScrollConflictWithAngle();
    }
}
