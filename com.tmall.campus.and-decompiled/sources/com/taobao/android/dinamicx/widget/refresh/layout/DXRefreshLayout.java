package com.taobao.android.dinamicx.widget.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent;
import com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshContent;
import com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshHeader;
import com.taobao.android.dinamicx.widget.refresh.layout.constant.DXDimensionStatus;
import com.taobao.android.dinamicx.widget.refresh.layout.constant.DXRefreshState;
import com.taobao.android.dinamicx.widget.refresh.layout.constant.DXSpinnerStyle;
import com.taobao.android.dinamicx.widget.refresh.layout.listener.DXScrollBoundaryDecider;
import com.taobao.android.dinamicx.widget.refresh.layout.listener.OnLoadMoreListener;
import com.taobao.android.dinamicx.widget.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.dinamicx.widget.refresh.layout.util.DXRefreshLayoutUtil;
import com.taobao.android.dinamicx.widget.refresh.layout.wrapper.DXRefreshContentWrapper;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
public class DXRefreshLayout extends ViewGroup {
    protected static ViewGroup.MarginLayoutParams sDefaultMarginLP = new ViewGroup.MarginLayoutParams(-1, -1);
    protected Runnable animationRunnable;
    protected boolean mAttachedToWindow;
    protected int mCurrentVelocity;
    protected boolean mDisableContentWhenLoading;
    protected boolean mDisableContentWhenRefresh;
    protected char mDragDirection;
    protected float mDragRate;
    protected boolean mEnableAutoLoadMore;
    protected boolean mEnableAutoPullLoadMore;
    protected boolean mEnableClipFooterWhenFixedBehind;
    protected boolean mEnableClipHeaderWhenFixedBehind;
    protected boolean mEnableDisallowIntercept;
    protected boolean mEnableFooterFollowWhenNoMoreData;
    protected boolean mEnableFooterTranslationContent;
    protected boolean mEnableHeaderTranslationContent;
    protected boolean mEnableLoadMore;
    protected boolean mEnableLoadMoreWhenContentNotFull;
    protected boolean mEnableNestedScrolling;
    protected boolean mEnableOverScrollBounce;
    protected boolean mEnableOverScrollDrag;
    protected boolean mEnablePreviewInEditMode;
    protected boolean mEnablePullLoadMore;
    protected boolean mEnablePureScrollMode;
    protected boolean mEnableRefresh;
    protected boolean mEnableScrollContentWhenLoaded;
    protected boolean mEnableScrollContentWhenRefreshed;
    protected MotionEvent mFalsifyEvent;
    protected int mFloorDuration;
    protected int mFooterBackgroundColor;
    protected int mFooterHeight;
    protected DXDimensionStatus mFooterHeightStatus;
    protected int mFooterInsetStart;
    protected boolean mFooterLocked;
    protected float mFooterMaxDragRate;
    protected boolean mFooterNeedTouchEventWhenLoading;
    protected boolean mFooterNoMoreData;
    protected boolean mFooterNoMoreDataEffective;
    protected float mFooterTriggerRate;
    protected Handler mHandler;
    protected int mHeaderBackgroundColor;
    protected int mHeaderHeight;
    protected DXDimensionStatus mHeaderHeightStatus;
    protected int mHeaderInsetStart;
    protected float mHeaderMaxDragRate;
    protected boolean mHeaderNeedTouchEventWhenRefreshing;
    protected float mHeaderTriggerRate;
    protected boolean mIsBeingDragged;
    protected RefreshKernel mKernel;
    protected long mLastOpenTime;
    protected int mLastSpinner;
    protected float mLastTouchX;
    protected float mLastTouchY;
    protected OnLoadMoreListener mLoadMoreListener;
    protected boolean mManualFooterTranslationContent;
    protected boolean mManualHeaderTranslationContent;
    protected boolean mManualLoadMore;
    protected int mMaximumVelocity;
    protected int mMinimumVelocity;
    protected NestedScrollingChildHelper mNestedChild;
    protected boolean mNestedInProgress;
    protected NestedScrollingParentHelper mNestedParent;
    protected Paint mPaint;
    protected int[] mParentOffsetInWindow;
    protected int[] mPrimaryColors;
    protected int mReboundDuration;
    protected Interpolator mReboundInterpolator;
    protected DXRefreshContent mRefreshContent;
    protected DXRefreshComponent mRefreshHeader;
    protected OnRefreshListener mRefreshListener;
    protected int mScreenHeightPixels;
    protected DXScrollBoundaryDecider mScrollBoundaryDecider;
    protected Scroller mScroller;
    protected int mSpinner;
    protected DXRefreshState mState;
    protected boolean mSuperDispatchTouchEvent;
    protected int mTotalUnconsumed;
    protected int mTouchSlop;
    protected int mTouchSpinner;
    protected float mTouchX;
    protected float mTouchY;
    protected float mTwoLevelBottomPullUpToCloseRate;
    protected VelocityTracker mVelocityTracker;
    protected boolean mVerticalPermit;
    protected DXRefreshState mViceState;
    protected ValueAnimator reboundAnimator;

    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    public DXRefreshLayout(Context context) {
        this(context, null);
    }

    public DXRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFloorDuration = 300;
        this.mReboundDuration = 300;
        this.mDragRate = 0.5f;
        this.mDragDirection = 'n';
        this.mEnableRefresh = true;
        this.mEnableLoadMore = false;
        this.mEnableClipHeaderWhenFixedBehind = true;
        this.mEnableClipFooterWhenFixedBehind = true;
        this.mEnableHeaderTranslationContent = true;
        this.mEnableFooterTranslationContent = true;
        this.mEnableFooterFollowWhenNoMoreData = false;
        this.mEnablePreviewInEditMode = true;
        this.mEnableOverScrollBounce = true;
        this.mEnableOverScrollDrag = false;
        this.mEnableAutoLoadMore = true;
        this.mEnablePureScrollMode = false;
        this.mEnableScrollContentWhenLoaded = true;
        this.mEnableScrollContentWhenRefreshed = true;
        this.mEnableLoadMoreWhenContentNotFull = true;
        this.mEnableNestedScrolling = false;
        this.mDisableContentWhenRefresh = false;
        this.mDisableContentWhenLoading = false;
        this.mFooterNoMoreData = false;
        this.mFooterNoMoreDataEffective = false;
        this.mManualLoadMore = false;
        this.mManualHeaderTranslationContent = false;
        this.mManualFooterTranslationContent = false;
        this.mEnablePullLoadMore = false;
        this.mEnableAutoPullLoadMore = false;
        this.mParentOffsetInWindow = new int[2];
        this.mNestedChild = new NestedScrollingChildHelper(this);
        this.mNestedParent = new NestedScrollingParentHelper(this);
        DXDimensionStatus dXDimensionStatus = DXDimensionStatus.DefaultUnNotify;
        this.mHeaderHeightStatus = dXDimensionStatus;
        this.mFooterHeightStatus = dXDimensionStatus;
        this.mHeaderMaxDragRate = 2.5f;
        this.mFooterMaxDragRate = 2.5f;
        this.mHeaderTriggerRate = 1.0f;
        this.mFooterTriggerRate = 1.0f;
        this.mTwoLevelBottomPullUpToCloseRate = 0.16666667f;
        this.mKernel = new RefreshKernel();
        DXRefreshState dXRefreshState = DXRefreshState.None;
        this.mState = dXRefreshState;
        this.mViceState = dXRefreshState;
        this.mLastOpenTime = 0L;
        this.mHeaderBackgroundColor = 0;
        this.mFooterBackgroundColor = 0;
        this.mFooterLocked = false;
        this.mVerticalPermit = false;
        this.mFalsifyEvent = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mScroller = new Scroller(context);
        this.mVelocityTracker = VelocityTracker.obtain();
        this.mScreenHeightPixels = context.getResources().getDisplayMetrics().heightPixels;
        this.mReboundInterpolator = new DXRefreshLayoutUtil(DXRefreshLayoutUtil.INTERPOLATOR_VISCOUS_FLUID);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mFooterHeight = DXRefreshLayoutUtil.dp2px(60.0f);
        this.mHeaderHeight = DXRefreshLayoutUtil.dp2px(100.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        DXRefreshComponent dXRefreshComponent;
        super.onAttachedToWindow();
        this.mAttachedToWindow = true;
        if (!isInEditMode()) {
            if (this.mRefreshContent == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    DXRefreshComponent dXRefreshComponent2 = this.mRefreshHeader;
                    if (dXRefreshComponent2 == null || childAt != dXRefreshComponent2.getView()) {
                        this.mRefreshContent = new DXRefreshContentWrapper(childAt);
                    }
                }
            }
            if (this.mRefreshContent == null) {
                int iDp2px = DXRefreshLayoutUtil.dp2px(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C19660R.string.dx_refresh_layout_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                DXRefreshContentWrapper dXRefreshContentWrapper = new DXRefreshContentWrapper(textView);
                this.mRefreshContent = dXRefreshContentWrapper;
                dXRefreshContentWrapper.getView().setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
            }
            this.mRefreshContent.setScrollBoundaryDecider(this.mScrollBoundaryDecider);
            this.mRefreshContent.setEnableLoadMoreWhenContentNotFull(this.mEnableLoadMoreWhenContentNotFull);
            this.mRefreshContent.setUpComponent(this.mKernel, null, null);
            if (this.mSpinner != 0) {
                notifyStateChanged(DXRefreshState.None);
                DXRefreshContent dXRefreshContent = this.mRefreshContent;
                this.mSpinner = 0;
                dXRefreshContent.moveSpinner(0, -1, -1);
            }
        }
        int[] iArr = this.mPrimaryColors;
        if (iArr != null && (dXRefreshComponent = this.mRefreshHeader) != null) {
            dXRefreshComponent.setPrimaryColors(iArr);
        }
        DXRefreshContent dXRefreshContent2 = this.mRefreshContent;
        if (dXRefreshContent2 != null) {
            super.bringChildToFront(dXRefreshContent2.getView());
        }
        DXRefreshComponent dXRefreshComponent3 = this.mRefreshHeader;
        if (dXRefreshComponent3 == null || !dXRefreshComponent3.getSpinnerStyle().front) {
            return;
        }
        super.bringChildToFront(this.mRefreshHeader.getView());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z = isInEditMode() && this.mEnablePreviewInEditMode;
        int childCount = super.getChildCount();
        int measuredWidth = 0;
        int measuredHeight = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = super.getChildAt(i5);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(C19660R.id.dx_refresh_layout_tag))) {
                DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
                if (dXRefreshComponent == null || dXRefreshComponent.getView() != childAt) {
                    i3 = 0;
                } else {
                    View view = this.mRefreshHeader.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : sDefaultMarginLP;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int iMax = this.mHeaderHeight;
                    int i6 = layoutParams.height;
                    if (i6 > 0) {
                        iMax = marginLayoutParams.topMargin + i6 + marginLayoutParams.bottomMargin;
                        DXDimensionStatus dXDimensionStatus = this.mHeaderHeightStatus;
                        DXDimensionStatus dXDimensionStatus2 = DXDimensionStatus.XmlExactUnNotify;
                        if (dXDimensionStatus.canReplaceWith(dXDimensionStatus2)) {
                            this.mHeaderHeight = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            this.mHeaderHeightStatus = dXDimensionStatus2;
                        }
                    } else if (i6 == -2 && (this.mRefreshHeader.getSpinnerStyle() != DXSpinnerStyle.MatchLayout || !this.mHeaderHeightStatus.notified)) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), Integer.MIN_VALUE));
                        int measuredHeight2 = view.getMeasuredHeight();
                        if (measuredHeight2 > 0) {
                            DXDimensionStatus dXDimensionStatus3 = this.mHeaderHeightStatus;
                            DXDimensionStatus dXDimensionStatus4 = DXDimensionStatus.XmlWrapUnNotify;
                            if (dXDimensionStatus3.canReplaceWith(dXDimensionStatus4)) {
                                this.mHeaderHeight = measuredHeight2 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.mHeaderHeightStatus = dXDimensionStatus4;
                            }
                            iMax = -1;
                        }
                    }
                    if (this.mRefreshHeader.getSpinnerStyle() == DXSpinnerStyle.MatchLayout) {
                        iMax = View.MeasureSpec.getSize(i2);
                        i4 = -1;
                        i3 = 0;
                    } else {
                        if (!this.mRefreshHeader.getSpinnerStyle().scale || z) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            iMax = Math.max(0, (isEnableRefreshOrLoadMore(this.mEnableRefresh) || isEnablePullLoadMore()) ? this.mSpinner : 0);
                        }
                        i4 = -1;
                    }
                    if (iMax != i4) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i3), 1073741824));
                    }
                    DXDimensionStatus dXDimensionStatus5 = this.mHeaderHeightStatus;
                    if (!dXDimensionStatus5.notified) {
                        float f = this.mHeaderMaxDragRate;
                        if (f < 10.0f) {
                            f *= this.mHeaderHeight;
                        }
                        this.mHeaderHeightStatus = dXDimensionStatus5.notified();
                        this.mRefreshHeader.onInitialized(this.mKernel, this.mHeaderHeight, (int) f);
                    }
                    if (z && isEnableRefreshOrLoadMore(this.mEnableRefresh) && isEnablePullLoadMore()) {
                        measuredWidth += view.getMeasuredWidth();
                        measuredHeight += view.getMeasuredHeight();
                    }
                }
                DXRefreshContent dXRefreshContent = this.mRefreshContent;
                if (dXRefreshContent != null && dXRefreshContent.getView() == childAt) {
                    View view2 = this.mRefreshContent.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : sDefaultMarginLP;
                    view2.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin + ((!z || ((this.mRefreshHeader == null || ((!isEnableRefreshOrLoadMore(this.mEnableRefresh) && !isEnablePullLoadMore()) || !isEnableTranslationContent(this.mEnableHeaderTranslationContent, this.mRefreshHeader))) ? i3 : 1) == 0) ? i3 : this.mHeaderHeight), layoutParams2.height));
                    measuredWidth += view2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                    measuredHeight += view2.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                }
            }
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(measuredWidth + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(measuredHeight + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i2));
        this.mLastTouchX = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = super.getChildAt(i5);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(C19660R.id.dx_refresh_layout_tag))) {
                DXRefreshContent dXRefreshContent = this.mRefreshContent;
                boolean z2 = true;
                if (dXRefreshContent != null && dXRefreshContent.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.mEnablePreviewInEditMode && (isEnableRefreshOrLoadMore(this.mEnableRefresh) || isEnablePullLoadMore()) && this.mRefreshHeader != null;
                    View view = this.mRefreshContent.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : sDefaultMarginLP;
                    int i6 = marginLayoutParams.leftMargin + paddingLeft;
                    int i7 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i6;
                    int measuredHeight = view.getMeasuredHeight() + i7;
                    if (z3 && isEnableTranslationContent(this.mEnableHeaderTranslationContent, this.mRefreshHeader)) {
                        int i8 = this.mHeaderHeight;
                        i7 += i8;
                        measuredHeight += i8;
                    }
                    view.layout(i6, i7, measuredWidth, measuredHeight);
                }
                DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
                if (dXRefreshComponent != null && dXRefreshComponent.getView() == childAt) {
                    if (!isInEditMode() || !this.mEnablePreviewInEditMode || (!isEnableRefreshOrLoadMore(this.mEnableRefresh) && !isEnablePullLoadMore())) {
                        z2 = false;
                    }
                    View view2 = this.mRefreshHeader.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : sDefaultMarginLP;
                    int i9 = marginLayoutParams2.leftMargin;
                    int measuredHeight2 = marginLayoutParams2.topMargin + this.mHeaderInsetStart;
                    int measuredWidth2 = view2.getMeasuredWidth() + i9;
                    int measuredHeight3 = view2.getMeasuredHeight() + measuredHeight2;
                    if (!z2 && this.mRefreshHeader.getSpinnerStyle() == DXSpinnerStyle.Translate) {
                        measuredHeight2 -= view2.getMeasuredHeight();
                        measuredHeight3 = 0;
                    }
                    view2.layout(i9, measuredHeight2, measuredWidth2, measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mAttachedToWindow = false;
        this.mManualLoadMore = true;
        this.animationRunnable = null;
        ValueAnimator valueAnimator = this.reboundAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.reboundAnimator.removeAllUpdateListeners();
            this.reboundAnimator.setDuration(0L);
            this.reboundAnimator.cancel();
            this.reboundAnimator = null;
        }
        DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
        if (dXRefreshComponent != null && this.mState == DXRefreshState.Refreshing) {
            dXRefreshComponent.onFinish(this, false);
        }
        if (this.mSpinner != 0) {
            this.mKernel.moveSpinner(0, true);
        }
        DXRefreshState dXRefreshState = this.mState;
        DXRefreshState dXRefreshState2 = DXRefreshState.None;
        if (dXRefreshState != dXRefreshState2) {
            notifyStateChanged(dXRefreshState2);
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mFooterLocked = false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        DXRefreshContent dXRefreshContent = this.mRefreshContent;
        View view2 = dXRefreshContent != null ? dXRefreshContent.getView() : null;
        DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
        if (dXRefreshComponent != null && dXRefreshComponent.getView() == view) {
            if (!isEnableRefreshOrLoadMore(this.mEnableRefresh) && !isEnablePullLoadMore()) {
                return true;
            }
            if (!this.mEnablePreviewInEditMode && isInEditMode()) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.mSpinner, view.getTop());
                int i = this.mHeaderBackgroundColor;
                if (i != 0 && (paint = this.mPaint) != null) {
                    paint.setColor(i);
                    if (this.mRefreshHeader.getSpinnerStyle().scale) {
                        iMax = view.getBottom();
                    } else if (this.mRefreshHeader.getSpinnerStyle() == DXSpinnerStyle.Translate) {
                        iMax = view.getBottom() + this.mSpinner;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), iMax, this.mPaint);
                }
                if ((this.mEnableClipHeaderWhenFixedBehind && this.mRefreshHeader.getSpinnerStyle() == DXSpinnerStyle.FixedBehind) || this.mRefreshHeader.getSpinnerStyle().scale) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mScroller.getCurrY();
        if (this.mScroller.computeScrollOffset()) {
            int finalY = this.mScroller.getFinalY();
            if ((finalY < 0 && ((this.mEnableRefresh || this.mEnableOverScrollDrag) && this.mRefreshContent.canRefresh())) || (finalY > 0 && this.mEnableOverScrollDrag && this.mRefreshContent.canLoadMore())) {
                if (this.mVerticalPermit) {
                    animSpinnerBounce(finalY > 0 ? -this.mScroller.getCurrVelocity() : this.mScroller.getCurrVelocity());
                }
                this.mScroller.forceFinished(true);
            } else {
                this.mVerticalPermit = true;
                invalidate();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c0, code lost:
    
        if (r2.isFooter == false) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DXRefreshState dXRefreshState;
        char c;
        DXRefreshComponent dXRefreshComponent;
        int actionMasked = motionEvent.getActionMasked();
        int i = 0;
        boolean z = actionMasked == 6;
        int actionIndex = z ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i2 = 0; i2 < pointerCount; i2++) {
            if (actionIndex != i2) {
                x += motionEvent.getX(i2);
                y += motionEvent.getY(i2);
            }
        }
        if (z) {
            pointerCount--;
        }
        float f = pointerCount;
        float f2 = x / f;
        float f3 = y / f;
        if ((actionMasked == 6 || actionMasked == 5) && this.mIsBeingDragged) {
            this.mTouchY += f3 - this.mLastTouchY;
        }
        this.mLastTouchX = f2;
        this.mLastTouchY = f3;
        if (this.mNestedInProgress) {
            int i3 = this.mTotalUnconsumed;
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i3 == this.mTotalUnconsumed) {
                int i4 = (int) this.mLastTouchX;
                int width = getWidth();
                float f4 = this.mLastTouchX / (width != 0 ? width : 1);
                if ((isEnableRefreshOrLoadMore(this.mEnableRefresh) || isEnablePullLoadMore()) && this.mSpinner > 0 && (dXRefreshComponent = this.mRefreshHeader) != null && dXRefreshComponent.isSupportHorizontalDrag()) {
                    this.mRefreshHeader.onHorizontalDrag(f4, i4, width);
                }
            }
            return zDispatchTouchEvent;
        }
        if (isEnabled() && canPullDown()) {
            if (this.mHeaderNeedTouchEventWhenRefreshing) {
                DXRefreshState dXRefreshState2 = this.mState;
                if ((!dXRefreshState2.isOpening && !dXRefreshState2.isFinishing) || !dXRefreshState2.isHeader) {
                    if (this.mFooterNeedTouchEventWhenLoading) {
                        DXRefreshState dXRefreshState3 = this.mState;
                        if (!dXRefreshState3.isOpening) {
                            if (dXRefreshState3.isFinishing) {
                            }
                        }
                    }
                    if (!interceptAnimatorByAction(actionMasked)) {
                        DXRefreshState dXRefreshState4 = this.mState;
                        if (!dXRefreshState4.isFinishing && ((dXRefreshState4 != (dXRefreshState = DXRefreshState.Loading) || !this.mDisableContentWhenLoading) && (dXRefreshState4 != DXRefreshState.Refreshing || !this.mDisableContentWhenRefresh))) {
                            if (actionMasked == 0) {
                                this.mCurrentVelocity = 0;
                                this.mVelocityTracker.addMovement(motionEvent);
                                this.mScroller.forceFinished(true);
                                this.mTouchX = f2;
                                this.mTouchY = f3;
                                this.mLastSpinner = 0;
                                this.mTouchSpinner = this.mSpinner;
                                this.mIsBeingDragged = false;
                                this.mEnableDisallowIntercept = false;
                                Runnable runnable = this.animationRunnable;
                                if (runnable instanceof SmoothFlingRunnable) {
                                    ((SmoothFlingRunnable) runnable).forceFinished();
                                }
                                this.mSuperDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                                if (this.mState == DXRefreshState.TwoLevel && this.mTouchY < getMeasuredHeight() * (1.0f - this.mTwoLevelBottomPullUpToCloseRate)) {
                                    this.mDragDirection = 'h';
                                    return this.mSuperDispatchTouchEvent;
                                }
                                DXRefreshContent dXRefreshContent = this.mRefreshContent;
                                if (dXRefreshContent != null) {
                                    dXRefreshContent.onActionDown(motionEvent);
                                }
                                return true;
                            }
                            if (actionMasked == 1) {
                                this.mVelocityTracker.addMovement(motionEvent);
                                this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                                this.mCurrentVelocity = (int) this.mVelocityTracker.getYVelocity();
                                startFlingIfNeed(0.0f);
                            } else {
                                if (actionMasked == 2) {
                                    float f5 = f2 - this.mTouchX;
                                    float f6 = f3 - this.mTouchY;
                                    this.mVelocityTracker.addMovement(motionEvent);
                                    if (!this.mIsBeingDragged && ((!this.mEnableDisallowIntercept || !this.mEnableNestedScrolling) && (c = this.mDragDirection) != 'h' && this.mRefreshContent != null)) {
                                        if (c == 'v' || (Math.abs(f6) >= this.mTouchSlop && Math.abs(f5) < Math.abs(f6))) {
                                            this.mDragDirection = 'v';
                                            if (f6 > 0.0f && (this.mSpinner < 0 || (canPullDown() && this.mRefreshContent.canRefresh()))) {
                                                this.mIsBeingDragged = true;
                                                this.mTouchY = f3 - this.mTouchSlop;
                                            } else if (f6 < 0.0f && (this.mSpinner > 0 || (this.mEnableLoadMore && ((this.mState == dXRefreshState && this.mFooterLocked) || this.mRefreshContent.canLoadMore())))) {
                                                this.mIsBeingDragged = true;
                                                this.mTouchY = this.mTouchSlop + f3;
                                            }
                                            if (this.mIsBeingDragged) {
                                                f6 = f3 - this.mTouchY;
                                                if (this.mSuperDispatchTouchEvent) {
                                                    motionEvent.setAction(3);
                                                    super.dispatchTouchEvent(motionEvent);
                                                }
                                                int i5 = this.mSpinner;
                                                if (i5 > 0 || (i5 == 0 && f6 > 0.0f)) {
                                                    if (!isEnablePullLoadMore()) {
                                                        this.mKernel.setState(DXRefreshState.PullDownToRefresh);
                                                    }
                                                } else {
                                                    this.mKernel.setState(DXRefreshState.PullUpToLoad);
                                                }
                                                ViewParent parent = getParent();
                                                if (parent instanceof ViewGroup) {
                                                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                                }
                                            }
                                        } else if (Math.abs(f5) >= this.mTouchSlop && Math.abs(f5) > Math.abs(f6) && this.mDragDirection != 'v') {
                                            this.mDragDirection = 'h';
                                        }
                                    }
                                    if (this.mIsBeingDragged) {
                                        int i6 = ((int) f6) + this.mTouchSpinner;
                                        DXRefreshState dXRefreshState5 = this.mViceState;
                                        if ((dXRefreshState5.isHeader && (i6 < 0 || this.mLastSpinner < 0)) || (dXRefreshState5.isFooter && (i6 > 0 || this.mLastSpinner > 0))) {
                                            this.mLastSpinner = i6;
                                            long eventTime = motionEvent.getEventTime();
                                            if (this.mFalsifyEvent == null) {
                                                MotionEvent motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 0, this.mTouchX + f5, this.mTouchY, 0);
                                                this.mFalsifyEvent = motionEventObtain;
                                                super.dispatchTouchEvent(motionEventObtain);
                                            }
                                            MotionEvent motionEventObtain2 = MotionEvent.obtain(eventTime, eventTime, 2, this.mTouchX + f5, this.mTouchY + i6, 0);
                                            super.dispatchTouchEvent(motionEventObtain2);
                                            if (this.mFooterLocked && f6 > this.mTouchSlop && this.mSpinner < 0) {
                                                this.mFooterLocked = false;
                                            }
                                            if (i6 > 0 && canPullDown() && this.mRefreshContent.canRefresh()) {
                                                this.mLastTouchY = f3;
                                                this.mTouchY = f3;
                                                this.mTouchSpinner = 0;
                                                if (this.mEnableRefresh) {
                                                    this.mKernel.setState(DXRefreshState.PullDownToRefresh);
                                                }
                                            } else {
                                                i = i6;
                                            }
                                            DXRefreshState dXRefreshState6 = this.mViceState;
                                            if ((dXRefreshState6.isHeader && i < 0) || (dXRefreshState6.isFooter && i > 0)) {
                                                if (this.mSpinner != 0) {
                                                    moveSpinnerInfinitely(0.0f);
                                                }
                                                return true;
                                            }
                                            if (this.mFalsifyEvent != null) {
                                                this.mFalsifyEvent = null;
                                                motionEventObtain2.setAction(3);
                                                super.dispatchTouchEvent(motionEventObtain2);
                                            }
                                            motionEventObtain2.recycle();
                                            i6 = i;
                                        }
                                        moveSpinnerInfinitely(i6);
                                        return true;
                                    }
                                    if (this.mFooterLocked && f6 > this.mTouchSlop && this.mSpinner < 0) {
                                        this.mFooterLocked = false;
                                    }
                                } else if (actionMasked == 3) {
                                }
                                if (this.mSpinner == 0) {
                                    return true;
                                }
                                return super.dispatchTouchEvent(motionEvent);
                            }
                            this.mVelocityTracker.clear();
                            this.mDragDirection = 'n';
                            MotionEvent motionEvent2 = this.mFalsifyEvent;
                            if (motionEvent2 != null) {
                                motionEvent2.recycle();
                                this.mFalsifyEvent = null;
                                long eventTime2 = motionEvent.getEventTime();
                                MotionEvent motionEventObtain3 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.mTouchX, f3, 0);
                                super.dispatchTouchEvent(motionEventObtain3);
                                motionEventObtain3.recycle();
                            }
                            overSpinner();
                            if (this.mIsBeingDragged) {
                                this.mIsBeingDragged = false;
                                return true;
                            }
                            if (this.mSpinner == 0) {
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (ViewCompat.isNestedScrollingEnabled(this.mRefreshContent.getScrollableView())) {
            this.mEnableDisallowIntercept = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public boolean startFlingIfNeed(float f) {
        if (f == 0.0f) {
            f = this.mCurrentVelocity;
        }
        if (Math.abs(f) > this.mMinimumVelocity) {
            int i = this.mSpinner;
            if (i * f < 0.0f) {
                DXRefreshState dXRefreshState = this.mState;
                if (dXRefreshState == DXRefreshState.Refreshing || dXRefreshState == DXRefreshState.Loading || (i < 0 && this.mFooterNoMoreData)) {
                    this.animationRunnable = new FlingRunnable(f).start();
                    return true;
                }
                if (dXRefreshState.isReleaseToOpening) {
                    return true;
                }
            }
            if (isEnablePullLoadMore() && (this.mViceState.isHeader || (this.mSpinner >= 0 && f > 0.0f))) {
                this.animationRunnable = new SmoothFlingRunnable(getContext(), (int) f);
                return true;
            }
            if (f > 0.0f && ((this.mEnableOverScrollBounce && this.mEnableRefresh) || this.mEnableOverScrollDrag || (this.mState == DXRefreshState.Refreshing && this.mSpinner <= 0))) {
                this.mVerticalPermit = false;
                this.mScroller.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.mScroller.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public boolean interceptAnimatorByAction(int i) {
        if (i == 0) {
            if (this.reboundAnimator != null) {
                DXRefreshState dXRefreshState = this.mState;
                if (dXRefreshState.isFinishing || dXRefreshState == DXRefreshState.TwoLevelReleased || dXRefreshState == DXRefreshState.RefreshReleased || dXRefreshState == DXRefreshState.LoadReleased) {
                    return true;
                }
                if (dXRefreshState == DXRefreshState.PullDownCanceled) {
                    this.mKernel.setState(DXRefreshState.PullDownToRefresh);
                } else if (dXRefreshState == DXRefreshState.PullUpCanceled) {
                    this.mKernel.setState(DXRefreshState.PullUpToLoad);
                }
                this.reboundAnimator.setDuration(0L);
                this.reboundAnimator.cancel();
                this.reboundAnimator = null;
            }
            this.animationRunnable = null;
        }
        return this.reboundAnimator != null;
    }

    public void notifyStateChanged(DXRefreshState dXRefreshState) {
        DXRefreshState dXRefreshState2 = this.mState;
        if (dXRefreshState2 != dXRefreshState) {
            this.mState = dXRefreshState;
            this.mViceState = dXRefreshState;
            DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
            if (dXRefreshComponent != null) {
                dXRefreshComponent.onStateChanged(this, dXRefreshState2, dXRefreshState);
            }
            if (dXRefreshState == DXRefreshState.LoadFinish) {
                this.mFooterLocked = false;
                return;
            }
            return;
        }
        if (this.mViceState != dXRefreshState2) {
            this.mViceState = dXRefreshState2;
        }
    }

    public void setStateDirectLoading(boolean z) {
        DXRefreshState dXRefreshState = this.mState;
        DXRefreshState dXRefreshState2 = DXRefreshState.Loading;
        if (dXRefreshState != dXRefreshState2) {
            this.mLastOpenTime = System.currentTimeMillis();
            this.mFooterLocked = true;
            notifyStateChanged(dXRefreshState2);
            OnLoadMoreListener onLoadMoreListener = this.mLoadMoreListener;
            if (onLoadMoreListener == null || !z) {
                return;
            }
            onLoadMoreListener.onLoadMore(this);
        }
    }

    public void setStateRefreshing(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    DXRefreshLayout.this.mLastOpenTime = System.currentTimeMillis();
                    DXRefreshLayout.this.notifyStateChanged(DXRefreshState.Refreshing);
                    DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
                    OnRefreshListener onRefreshListener = dXRefreshLayout.mRefreshListener;
                    if (onRefreshListener != null && z) {
                        onRefreshListener.onRefresh(dXRefreshLayout);
                    }
                    DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
                    DXRefreshComponent dXRefreshComponent = dXRefreshLayout2.mRefreshHeader;
                    if (dXRefreshComponent != null) {
                        float f = dXRefreshLayout2.mHeaderMaxDragRate;
                        if (f < 10.0f) {
                            f *= dXRefreshLayout2.mHeaderHeight;
                        }
                        dXRefreshComponent.onStartAnimator(dXRefreshLayout2, dXRefreshLayout2.mHeaderHeight, (int) f);
                    }
                }
            }
        };
        notifyStateChanged(DXRefreshState.RefreshReleased);
        ValueAnimator valueAnimatorAnimSpinner = this.mKernel.animSpinner(this.mHeaderHeight);
        if (valueAnimatorAnimSpinner != null) {
            valueAnimatorAnimSpinner.addListener(animatorListenerAdapter);
        }
        DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
        if (dXRefreshComponent != null) {
            float f = this.mHeaderMaxDragRate;
            if (f < 10.0f) {
                f *= this.mHeaderHeight;
            }
            dXRefreshComponent.onReleased(this, this.mHeaderHeight, (int) f);
        }
        if (valueAnimatorAnimSpinner == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setViceState(DXRefreshState dXRefreshState) {
        DXRefreshState dXRefreshState2 = this.mState;
        if (dXRefreshState2.isDragging && dXRefreshState2.isHeader != dXRefreshState.isHeader) {
            notifyStateChanged(DXRefreshState.None);
        }
        if (this.mViceState != dXRefreshState) {
            this.mViceState = dXRefreshState;
        }
    }

    public boolean isEnableTranslationContent(boolean z, @Nullable DXRefreshComponent dXRefreshComponent) {
        return z || this.mEnablePureScrollMode || dXRefreshComponent == null || dXRefreshComponent.getSpinnerStyle() == DXSpinnerStyle.FixedBehind;
    }

    public boolean isEnableRefreshOrLoadMore(boolean z) {
        return z && !this.mEnablePureScrollMode;
    }

    public class FlingRunnable implements Runnable {
        int mOffset;
        float mVelocity;
        int mFrame = 0;
        int mFrameDelay = 10;
        float mDamping = 0.98f;
        long mStartTime = 0;
        long mLastTime = AnimationUtils.currentAnimationTimeMillis();

        public FlingRunnable(float f) {
            this.mVelocity = f;
            this.mOffset = DXRefreshLayout.this.mSpinner;
        }

        public Runnable start() {
            DXRefreshState dXRefreshState;
            DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
            DXRefreshState dXRefreshState2 = dXRefreshLayout.mState;
            if (dXRefreshState2.isFinishing) {
                return null;
            }
            int i = dXRefreshLayout.mSpinner;
            if (i != 0 && (!dXRefreshState2.isOpening || (dXRefreshState2 == DXRefreshState.Refreshing && i > dXRefreshLayout.mHeaderHeight))) {
                float fPow = this.mVelocity;
                int i2 = 0;
                int i3 = i;
                while (true) {
                    if (i * i3 <= 0) {
                        break;
                    }
                    i2++;
                    fPow = (float) (((double) fPow) * Math.pow(this.mDamping, (this.mFrameDelay * i2) / 10.0f));
                    float f = ((this.mFrameDelay * 1.0f) / 1000.0f) * fPow;
                    if (Math.abs(f) < 1.0f) {
                        DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
                        DXRefreshState dXRefreshState3 = dXRefreshLayout2.mState;
                        if (!dXRefreshState3.isOpening || ((dXRefreshState3 == (dXRefreshState = DXRefreshState.Refreshing) && i3 > dXRefreshLayout2.mHeaderHeight) || (dXRefreshState3 != dXRefreshState && i3 < (-dXRefreshLayout2.mFooterHeight)))) {
                            return null;
                        }
                    } else {
                        i3 = (int) (i3 + f);
                    }
                }
            }
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            DXRefreshLayout.this.mHandler.postDelayed(this, this.mFrameDelay);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
            if (dXRefreshLayout.animationRunnable != this || dXRefreshLayout.mState.isFinishing) {
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = jCurrentAnimationTimeMillis - this.mLastTime;
            float fPow = (float) (((double) this.mVelocity) * Math.pow(this.mDamping, (jCurrentAnimationTimeMillis - this.mStartTime) / (1000.0f / this.mFrameDelay)));
            this.mVelocity = fPow;
            float f = fPow * ((j * 1.0f) / 1000.0f);
            if (Math.abs(f) > 1.0f) {
                this.mLastTime = jCurrentAnimationTimeMillis;
                int i = (int) (this.mOffset + f);
                this.mOffset = i;
                DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
                if (dXRefreshLayout2.mSpinner * i > 0) {
                    dXRefreshLayout2.mKernel.moveSpinner(i, true);
                    DXRefreshLayout.this.mHandler.postDelayed(this, this.mFrameDelay);
                    return;
                }
                dXRefreshLayout2.animationRunnable = null;
                dXRefreshLayout2.mKernel.moveSpinner(0, true);
                DXRefreshLayoutUtil.fling(DXRefreshLayout.this.mRefreshContent.getScrollableView(), (int) (-this.mVelocity));
                DXRefreshLayout dXRefreshLayout3 = DXRefreshLayout.this;
                if (!dXRefreshLayout3.mFooterLocked || f <= 0.0f) {
                    return;
                }
                dXRefreshLayout3.mFooterLocked = false;
                return;
            }
            DXRefreshLayout.this.animationRunnable = null;
        }
    }

    public class BounceRunnable implements Runnable {
        int mSmoothDistance;
        float mVelocity;
        int mFrame = 0;
        int mFrameDelay = 10;
        float mOffset = 0.0f;
        long mLastTime = AnimationUtils.currentAnimationTimeMillis();

        public BounceRunnable(float f, int i) {
            this.mVelocity = f;
            this.mSmoothDistance = i;
            DXRefreshLayout.this.mHandler.postDelayed(this, this.mFrameDelay);
            if (f > 0.0f) {
                DXRefreshLayout.this.mKernel.setState(DXRefreshState.PullDownToRefresh);
            } else {
                DXRefreshLayout.this.mKernel.setState(DXRefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
            if (dXRefreshLayout.animationRunnable != this || dXRefreshLayout.mState.isFinishing) {
                return;
            }
            if (Math.abs(dXRefreshLayout.mSpinner) >= Math.abs(this.mSmoothDistance)) {
                if (this.mSmoothDistance != 0) {
                    double d = this.mVelocity;
                    this.mFrame = this.mFrame + 1;
                    this.mVelocity = (float) (d * Math.pow(0.44999998807907104d, r2 * 2));
                } else {
                    double d2 = this.mVelocity;
                    this.mFrame = this.mFrame + 1;
                    this.mVelocity = (float) (d2 * Math.pow(0.8500000238418579d, r2 * 2));
                }
            } else {
                double d3 = this.mVelocity;
                this.mFrame = this.mFrame + 1;
                this.mVelocity = (float) (d3 * Math.pow(0.949999988079071d, r2 * 2));
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.mVelocity * (((jCurrentAnimationTimeMillis - this.mLastTime) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.mLastTime = jCurrentAnimationTimeMillis;
                float f2 = this.mOffset + f;
                this.mOffset = f2;
                DXRefreshLayout.this.moveSpinnerInfinitely(f2);
                DXRefreshLayout.this.mHandler.postDelayed(this, this.mFrameDelay);
                return;
            }
            DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
            DXRefreshState dXRefreshState = dXRefreshLayout2.mViceState;
            boolean z = dXRefreshState.isDragging;
            if (z && dXRefreshState.isHeader) {
                dXRefreshLayout2.mKernel.setState(DXRefreshState.PullDownCanceled);
            } else if (z && dXRefreshState.isFooter) {
                dXRefreshLayout2.mKernel.setState(DXRefreshState.PullUpCanceled);
            }
            DXRefreshLayout dXRefreshLayout3 = DXRefreshLayout.this;
            dXRefreshLayout3.animationRunnable = null;
            if (Math.abs(dXRefreshLayout3.mSpinner) >= Math.abs(this.mSmoothDistance)) {
                int iMin = Math.min(Math.max((int) DXRefreshLayoutUtil.px2dp(Math.abs(DXRefreshLayout.this.mSpinner - this.mSmoothDistance)), 30), 100) * 10;
                DXRefreshLayout dXRefreshLayout4 = DXRefreshLayout.this;
                dXRefreshLayout4.animSpinner(this.mSmoothDistance, 0, dXRefreshLayout4.mReboundInterpolator, iMin);
            }
        }
    }

    public class SmoothFlingRunnable implements Runnable {
        private int mFrameDelay = 10;
        private int mLastFlingX;
        private int mLastFlingY;
        private int mOffset;
        private final OverScroller mScroller;

        public SmoothFlingRunnable(Context context, int i) {
            OverScroller overScroller = new OverScroller(context, new Interpolator() { // from class: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout.SmoothFlingRunnable.1
                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                    float f2 = f - 1.0f;
                    return (f2 * f2 * f2 * f2 * f2) + 1.0f;
                }
            });
            this.mScroller = overScroller;
            this.mOffset = DXRefreshLayout.this.mSpinner;
            overScroller.fling(0, 0, 0, i, 0, 0, -2147483647, Integer.MAX_VALUE);
            overScroller.computeScrollOffset();
            DXRefreshLayout.this.mHandler.postDelayed(this, this.mFrameDelay);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            DXRefreshContent dXRefreshContent;
            if (DXRefreshLayout.this.animationRunnable != this) {
                return;
            }
            if (this.mScroller.computeScrollOffset()) {
                int currY = this.mScroller.getCurrY();
                int i = currY - this.mLastFlingY;
                this.mLastFlingY = currY;
                int iMin = this.mOffset + i;
                if (iMin > 0 && (dXRefreshContent = DXRefreshLayout.this.mRefreshContent) != null && dXRefreshContent.canRefresh()) {
                    if (DXRefreshLayout.this.isEnablePullLoadMore()) {
                        iMin = Math.min(iMin, DXRefreshLayout.this.mHeaderHeight);
                    }
                    if (this.mOffset == iMin) {
                        DXRefreshLayout.this.animationRunnable = null;
                        return;
                    }
                    this.mOffset = iMin;
                    if (DXRefreshLayout.this.isEnablePullLoadMore()) {
                        DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
                        if (dXRefreshLayout.mEnableAutoPullLoadMore || dXRefreshLayout.mState.isPullDownLoadState()) {
                            DXRefreshLayout.this.mKernel.moveSpinner(iMin, true);
                        }
                    }
                }
                int i2 = this.mOffset;
                if (i2 >= 0 && iMin <= 0 && i < 0) {
                    DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
                    dXRefreshLayout2.animationRunnable = null;
                    if (i2 > 0) {
                        dXRefreshLayout2.mKernel.moveSpinner(0, true);
                    }
                    DXRefreshContent dXRefreshContent2 = DXRefreshLayout.this.mRefreshContent;
                    if (dXRefreshContent2 != null) {
                        DXRefreshLayoutUtil.fling(dXRefreshContent2.getScrollableView(), (int) this.mScroller.getCurrVelocity());
                    }
                    this.mScroller.forceFinished(true);
                    return;
                }
                DXRefreshLayout.this.mHandler.postDelayed(this, this.mFrameDelay);
                return;
            }
            DXRefreshLayout.this.animationRunnable = null;
        }

        public void forceFinished() {
            this.mScroller.forceFinished(true);
            DXRefreshLayout.this.animationRunnable = null;
        }
    }

    public ValueAnimator animSpinner(int i, int i2, Interpolator interpolator, int i3) {
        if (this.mSpinner == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.reboundAnimator;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.reboundAnimator.cancel();
            this.reboundAnimator = null;
        }
        this.animationRunnable = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.mSpinner, i);
        this.reboundAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i3);
        this.reboundAnimator.setInterpolator(interpolator);
        this.reboundAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DXRefreshState dXRefreshState;
                DXRefreshState dXRefreshState2;
                if (animator == null || animator.getDuration() != 0) {
                    DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
                    dXRefreshLayout.reboundAnimator = null;
                    if (dXRefreshLayout.mSpinner == 0 && (dXRefreshState = dXRefreshLayout.mState) != (dXRefreshState2 = DXRefreshState.None) && !dXRefreshState.isOpening && !dXRefreshState.isDragging) {
                        dXRefreshLayout.notifyStateChanged(dXRefreshState2);
                        return;
                    }
                    DXRefreshState dXRefreshState3 = dXRefreshLayout.mState;
                    if (dXRefreshState3 != dXRefreshLayout.mViceState) {
                        dXRefreshLayout.setViceState(dXRefreshState3);
                    }
                }
            }
        });
        this.reboundAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DXRefreshLayout.this.mKernel.moveSpinner(((Integer) valueAnimator2.getAnimatedValue()).intValue(), false);
            }
        });
        this.reboundAnimator.setStartDelay(i2);
        this.reboundAnimator.start();
        return this.reboundAnimator;
    }

    public void animSpinnerBounce(float f) {
        DXRefreshState dXRefreshState;
        if (this.reboundAnimator == null) {
            if (f > 0.0f && ((dXRefreshState = this.mState) == DXRefreshState.Refreshing || dXRefreshState == DXRefreshState.TwoLevel)) {
                this.animationRunnable = new BounceRunnable(f, this.mHeaderHeight);
            } else if (this.mSpinner == 0 && this.mEnableOverScrollBounce) {
                this.animationRunnable = new BounceRunnable(f, 0);
            }
        }
    }

    public void overSpinner() {
        if (isEnablePullLoadMore()) {
            return;
        }
        DXRefreshState dXRefreshState = this.mState;
        if (dXRefreshState == DXRefreshState.TwoLevel) {
            if (this.mCurrentVelocity > -1000 && this.mSpinner > getHeight() / 2) {
                ValueAnimator valueAnimatorAnimSpinner = this.mKernel.animSpinner(getHeight());
                if (valueAnimatorAnimSpinner != null) {
                    valueAnimatorAnimSpinner.setDuration(this.mFloorDuration);
                    return;
                }
                return;
            }
            if (this.mIsBeingDragged) {
                this.mKernel.finishTwoLevel();
                return;
            }
            return;
        }
        DXRefreshState dXRefreshState2 = DXRefreshState.Refreshing;
        if (dXRefreshState == dXRefreshState2) {
            int i = this.mSpinner;
            int i2 = this.mHeaderHeight;
            if (i > i2) {
                this.mKernel.animSpinner(i2);
                return;
            } else {
                if (i < 0) {
                    this.mKernel.animSpinner(0);
                    return;
                }
                return;
            }
        }
        if (dXRefreshState == DXRefreshState.PullDownToRefresh) {
            this.mKernel.setState(DXRefreshState.PullDownCanceled);
            return;
        }
        if (dXRefreshState == DXRefreshState.PullUpToLoad) {
            this.mKernel.setState(DXRefreshState.PullUpCanceled);
            return;
        }
        if (dXRefreshState == DXRefreshState.ReleaseToRefresh) {
            this.mKernel.setState(dXRefreshState2);
            return;
        }
        if (dXRefreshState == DXRefreshState.ReleaseToLoad) {
            this.mKernel.setState(DXRefreshState.Loading);
            return;
        }
        if (dXRefreshState == DXRefreshState.ReleaseToTwoLevel) {
            this.mKernel.setState(DXRefreshState.TwoLevelReleased);
            return;
        }
        if (dXRefreshState == DXRefreshState.RefreshReleased) {
            if (this.reboundAnimator == null) {
                this.mKernel.animSpinner(this.mHeaderHeight);
            }
        } else if (dXRefreshState == DXRefreshState.LoadReleased) {
            if (this.reboundAnimator == null) {
                this.mKernel.animSpinner(-this.mFooterHeight);
            }
        } else {
            if (dXRefreshState == DXRefreshState.LoadFinish || this.mSpinner == 0) {
                return;
            }
            this.mKernel.animSpinner(0);
        }
    }

    public void moveSpinnerInfinitely(float f) {
        float f2 = (!this.mNestedInProgress || this.mEnableLoadMoreWhenContentNotFull || f >= 0.0f || this.mRefreshContent.canLoadMore()) ? f : 0.0f;
        DXRefreshState dXRefreshState = this.mState;
        if (dXRefreshState == DXRefreshState.TwoLevel && f2 > 0.0f) {
            this.mKernel.moveSpinner(Math.min((int) f2, getMeasuredHeight()), true);
            return;
        }
        if (dXRefreshState == DXRefreshState.Refreshing && f2 >= 0.0f) {
            int i = this.mHeaderHeight;
            if (f2 < i) {
                this.mKernel.moveSpinner((int) f2, true);
                return;
            }
            float f3 = this.mHeaderMaxDragRate;
            if (f3 < 10.0f) {
                f3 *= i;
            }
            double d = f3 - i;
            int iMax = Math.max((this.mScreenHeightPixels * 4) / 3, getHeight());
            int i2 = this.mHeaderHeight;
            double d2 = iMax - i2;
            double dMax = Math.max(0.0f, (f2 - i2) * this.mDragRate);
            double d3 = -dMax;
            if (d2 == 0.0d) {
                d2 = 1.0d;
            }
            this.mKernel.moveSpinner(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), dMax)) + this.mHeaderHeight, true);
            return;
        }
        if (f2 >= 0.0f) {
            if (isEnablePullLoadMore()) {
                if (this.mEnableAutoPullLoadMore || this.mState.isPullDownLoadState()) {
                    this.mKernel.moveSpinner(Math.min((int) f2, this.mHeaderHeight), true);
                    return;
                }
                return;
            }
            float f4 = this.mHeaderMaxDragRate;
            double d4 = f4 < 10.0f ? this.mHeaderHeight * f4 : f4;
            double dMax2 = Math.max(this.mScreenHeightPixels / 2, getHeight());
            double dMax3 = Math.max(0.0f, f2 * this.mDragRate);
            double d5 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.mKernel.moveSpinner((int) Math.min(d4 * (1.0d - Math.pow(100.0d, d5 / dMax2)), dMax3), true);
            return;
        }
        float f5 = this.mFooterMaxDragRate;
        double d6 = f5 < 10.0f ? this.mFooterHeight * f5 : f5;
        double dMax4 = Math.max(this.mScreenHeightPixels / 2, getHeight());
        double d7 = -Math.min(0.0f, f2 * this.mDragRate);
        double d8 = -d7;
        if (dMax4 == 0.0d) {
            dMax4 = 1.0d;
        }
        this.mKernel.moveSpinner((int) (-Math.min(d6 * (1.0d - Math.pow(100.0d, d8 / dMax4)), d7)), true);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int backgroundColor;
        public DXSpinnerStyle spinnerStyle;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.backgroundColor = 0;
            this.spinnerStyle = null;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.backgroundColor = 0;
            this.spinnerStyle = null;
        }
    }

    public DXRefreshLayout setHeaderHeight(float f) {
        return setHeaderHeightPx(DXRefreshLayoutUtil.dp2px(f));
    }

    public DXRefreshLayout setHeaderHeightPx(int i) {
        if (i == this.mHeaderHeight) {
            return this;
        }
        DXDimensionStatus dXDimensionStatus = this.mHeaderHeightStatus;
        DXDimensionStatus dXDimensionStatus2 = DXDimensionStatus.CodeExact;
        if (dXDimensionStatus.canReplaceWith(dXDimensionStatus2)) {
            this.mHeaderHeight = i;
            DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
            if (dXRefreshComponent != null && this.mAttachedToWindow && this.mHeaderHeightStatus.notified) {
                DXSpinnerStyle spinnerStyle = dXRefreshComponent.getSpinnerStyle();
                if (spinnerStyle != DXSpinnerStyle.MatchLayout && !spinnerStyle.scale) {
                    View view = this.mRefreshHeader.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : sDefaultMarginLP;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.mHeaderHeight - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i2 = marginLayoutParams.leftMargin;
                    int i3 = (marginLayoutParams.topMargin + this.mHeaderInsetStart) - (spinnerStyle == DXSpinnerStyle.Translate ? this.mHeaderHeight : 0);
                    view.layout(i2, i3, view.getMeasuredWidth() + i2, view.getMeasuredHeight() + i3);
                }
                float f = this.mHeaderMaxDragRate;
                if (f < 10.0f) {
                    f *= this.mHeaderHeight;
                }
                this.mHeaderHeightStatus = dXDimensionStatus2;
                this.mRefreshHeader.onInitialized(this.mKernel, this.mHeaderHeight, (int) f);
            } else {
                this.mHeaderHeightStatus = DXDimensionStatus.CodeExactUnNotify;
            }
        }
        return this;
    }

    public DXRefreshLayout setHeaderInsetStart(float f) {
        this.mHeaderInsetStart = DXRefreshLayoutUtil.dp2px(f);
        return this;
    }

    public DXRefreshLayout setHeaderInsetStartPx(int i) {
        this.mHeaderInsetStart = i;
        return this;
    }

    public DXRefreshLayout setDragRate(float f) {
        this.mDragRate = f;
        return this;
    }

    public DXRefreshLayout setHeaderMaxDragRate(float f) {
        this.mHeaderMaxDragRate = f;
        DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
        if (dXRefreshComponent != null && this.mAttachedToWindow) {
            if (f < 10.0f) {
                f *= this.mHeaderHeight;
            }
            dXRefreshComponent.onInitialized(this.mKernel, this.mHeaderHeight, (int) f);
        } else {
            this.mHeaderHeightStatus = this.mHeaderHeightStatus.unNotify();
        }
        return this;
    }

    public DXRefreshLayout setHeaderTriggerRate(float f) {
        this.mHeaderTriggerRate = f;
        return this;
    }

    public DXRefreshLayout setReboundInterpolator(@NonNull Interpolator interpolator) {
        this.mReboundInterpolator = interpolator;
        return this;
    }

    public DXRefreshLayout setReboundDuration(int i) {
        this.mReboundDuration = i;
        return this;
    }

    public DXRefreshLayout setEnableLoadMore(boolean z) {
        this.mManualLoadMore = true;
        this.mEnableLoadMore = z;
        return this;
    }

    public DXRefreshLayout setEnableRefresh(boolean z) {
        this.mEnableRefresh = z;
        if (z) {
            setEnablePullLoadMore(false);
        }
        return this;
    }

    public DXRefreshLayout setEnableHeaderTranslationContent(boolean z) {
        this.mEnableHeaderTranslationContent = z;
        this.mManualHeaderTranslationContent = true;
        return this;
    }

    public DXRefreshLayout setEnableFooterTranslationContent(boolean z) {
        this.mEnableFooterTranslationContent = z;
        this.mManualFooterTranslationContent = true;
        return this;
    }

    public DXRefreshLayout setEnableAutoLoadMore(boolean z) {
        this.mEnableAutoLoadMore = z;
        return this;
    }

    public DXRefreshLayout setEnableOverScrollBounce(boolean z) {
        this.mEnableOverScrollBounce = z;
        return this;
    }

    public DXRefreshLayout setEnablePureScrollMode(boolean z) {
        this.mEnablePureScrollMode = z;
        return this;
    }

    public DXRefreshLayout setEnableScrollContentWhenLoaded(boolean z) {
        this.mEnableScrollContentWhenLoaded = z;
        return this;
    }

    public DXRefreshLayout setEnableScrollContentWhenRefreshed(boolean z) {
        this.mEnableScrollContentWhenRefreshed = z;
        return this;
    }

    public DXRefreshLayout setEnableLoadMoreWhenContentNotFull(boolean z) {
        this.mEnableLoadMoreWhenContentNotFull = z;
        DXRefreshContent dXRefreshContent = this.mRefreshContent;
        if (dXRefreshContent != null) {
            dXRefreshContent.setEnableLoadMoreWhenContentNotFull(z);
        }
        return this;
    }

    public DXRefreshLayout setEnableOverScrollDrag(boolean z) {
        this.mEnableOverScrollDrag = z;
        return this;
    }

    public DXRefreshLayout setEnableFooterFollowWhenNoMoreData(boolean z) {
        this.mEnableFooterFollowWhenNoMoreData = z;
        return this;
    }

    public DXRefreshLayout setEnableClipHeaderWhenFixedBehind(boolean z) {
        this.mEnableClipHeaderWhenFixedBehind = z;
        return this;
    }

    public DXRefreshLayout setEnableClipFooterWhenFixedBehind(boolean z) {
        this.mEnableClipFooterWhenFixedBehind = z;
        return this;
    }

    public DXRefreshLayout setDisableContentWhenRefresh(boolean z) {
        this.mDisableContentWhenRefresh = z;
        return this;
    }

    public DXRefreshLayout setDisableContentWhenLoading(boolean z) {
        this.mDisableContentWhenLoading = z;
        return this;
    }

    public DXRefreshLayout setRefreshHeader(@NonNull DXRefreshHeader dXRefreshHeader) {
        return setRefreshHeader(dXRefreshHeader, 0, 0);
    }

    public DXRefreshLayout setRefreshHeader(@NonNull DXRefreshHeader dXRefreshHeader, int i, int i2) {
        DXRefreshComponent dXRefreshComponent;
        DXRefreshComponent dXRefreshComponent2 = this.mRefreshHeader;
        if (dXRefreshComponent2 != null) {
            super.removeView(dXRefreshComponent2.getView());
        }
        this.mRefreshHeader = dXRefreshHeader;
        this.mHeaderBackgroundColor = 0;
        this.mHeaderNeedTouchEventWhenRefreshing = false;
        this.mHeaderHeightStatus = DXDimensionStatus.DefaultUnNotify;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i, i2);
        ViewGroup.LayoutParams layoutParams2 = dXRefreshHeader.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.mRefreshHeader.getSpinnerStyle().front) {
            super.addView(this.mRefreshHeader.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.mRefreshHeader.getView(), 0, layoutParams);
        }
        int[] iArr = this.mPrimaryColors;
        if (iArr != null && (dXRefreshComponent = this.mRefreshHeader) != null) {
            dXRefreshComponent.setPrimaryColors(iArr);
        }
        return this;
    }

    public DXRefreshLayout setRefreshContent(@NonNull View view) {
        return setRefreshContent(view, 0, 0);
    }

    public DXRefreshLayout setRefreshContent(@NonNull View view, int i, int i2) {
        DXRefreshContent dXRefreshContent = this.mRefreshContent;
        if (dXRefreshContent != null) {
            super.removeView(dXRefreshContent.getView());
        }
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -1;
        }
        LayoutParams layoutParams = new LayoutParams(i, i2);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        super.addView(view, getChildCount(), layoutParams);
        DXRefreshContentWrapper dXRefreshContentWrapper = new DXRefreshContentWrapper(view);
        this.mRefreshContent = dXRefreshContentWrapper;
        if (this.mAttachedToWindow) {
            dXRefreshContentWrapper.setScrollBoundaryDecider(this.mScrollBoundaryDecider);
            this.mRefreshContent.setEnableLoadMoreWhenContentNotFull(this.mEnableLoadMoreWhenContentNotFull);
            this.mRefreshContent.setUpComponent(this.mKernel, null, null);
        }
        DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
        if (dXRefreshComponent != null && dXRefreshComponent.getSpinnerStyle().front) {
            super.bringChildToFront(this.mRefreshHeader.getView());
        }
        return this;
    }

    @Nullable
    public DXRefreshHeader getRefreshHeader() {
        DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
        if (dXRefreshComponent instanceof DXRefreshHeader) {
            return (DXRefreshHeader) dXRefreshComponent;
        }
        return null;
    }

    @NonNull
    public DXRefreshState getState() {
        return this.mState;
    }

    public DXRefreshLayout setOnRefreshListener(OnRefreshListener onRefreshListener) {
        this.mRefreshListener = onRefreshListener;
        return this;
    }

    public DXRefreshLayout setScrollBoundaryDecider(DXScrollBoundaryDecider dXScrollBoundaryDecider) {
        this.mScrollBoundaryDecider = dXScrollBoundaryDecider;
        DXRefreshContent dXRefreshContent = this.mRefreshContent;
        if (dXRefreshContent != null) {
            dXRefreshContent.setScrollBoundaryDecider(dXScrollBoundaryDecider);
        }
        return this;
    }

    public DXRefreshLayout setNoMoreData(boolean z) {
        if (this.mState == DXRefreshState.Refreshing && z) {
            finishRefreshWithNoMoreData();
        } else if (this.mFooterNoMoreData != z) {
            this.mFooterNoMoreData = z;
        }
        return this;
    }

    public boolean isEnablePullLoadMore() {
        return this.mEnablePullLoadMore;
    }

    public DXRefreshLayout setEnablePullLoadMore(boolean z) {
        this.mEnablePullLoadMore = z;
        if (z) {
            setEnableRefresh(false);
        }
        return this;
    }

    public DXRefreshLayout setEnableAutoPullLoadMore(boolean z) {
        this.mEnableAutoPullLoadMore = z;
        return this;
    }

    public DXRefreshLayout resetNoMoreData() {
        return setNoMoreData(false);
    }

    public DXRefreshLayout finishRefresh() {
        return finishRefresh(true);
    }

    public DXRefreshLayout finishPullDownLoadMore() {
        DXRefreshContent dXRefreshContent;
        DXRefreshComponent dXRefreshComponent = this.mRefreshHeader;
        if (dXRefreshComponent == null || dXRefreshComponent.onFinish(this, true) < Integer.MAX_VALUE) {
            if (this.mIsBeingDragged || this.mNestedInProgress) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.mIsBeingDragged) {
                    float f = this.mLastTouchY;
                    this.mTouchY = f;
                    this.mTouchSpinner = 0;
                    this.mIsBeingDragged = false;
                    super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, this.mLastTouchX, (f + this.mSpinner) - (this.mTouchSlop * 2), 0));
                    super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, this.mLastTouchX, this.mLastTouchY + this.mSpinner, 0));
                }
                if (this.mNestedInProgress) {
                    this.mTotalUnconsumed = 0;
                    super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, this.mLastTouchX, this.mLastTouchY, 0));
                    this.mNestedInProgress = false;
                    this.mTouchSpinner = 0;
                }
            }
            if (this.mEnableScrollContentWhenRefreshed && (dXRefreshContent = this.mRefreshContent) != null) {
                dXRefreshContent.scrollContentAfterLayout(this.mSpinner);
            }
            this.mKernel.moveSpinner(0, true);
            this.mKernel.setState(DXRefreshState.None);
        }
        return this;
    }

    public DXRefreshLayout failPullDownLoadMore() {
        this.mKernel.setState(DXRefreshState.PullDownLoadFail);
        return this;
    }

    public DXRefreshLayout noDataPullDownLoadMore() {
        this.mKernel.setState(DXRefreshState.PullDownLoadNoData);
        this.mKernel.moveSpinner(0, true);
        return this;
    }

    public DXRefreshLayout autoPullDownLoadMore() {
        this.mKernel.setState(DXRefreshState.PullDownLoading);
        return this;
    }

    public boolean isPullDownLoading() {
        return this.mState == DXRefreshState.PullDownLoading;
    }

    public boolean isPullDownNoData() {
        return this.mState == DXRefreshState.PullDownLoadNoData;
    }

    public DXRefreshLayout finishRefresh(int i) {
        return finishRefresh(i, true, Boolean.FALSE);
    }

    public DXRefreshLayout finishRefresh(boolean z) {
        if (z) {
            return finishRefresh(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300) << 16, true, Boolean.FALSE);
        }
        return finishRefresh(0, false, null);
    }

    public DXRefreshLayout finishRefresh(int i, final boolean z, final Boolean bool) {
        final int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        Runnable runnable = new Runnable() { // from class: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout.4
            int count = 0;

            @Override // java.lang.Runnable
            public void run() {
                int i4 = this.count;
                if (i4 == 0) {
                    DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
                    DXRefreshState dXRefreshState = dXRefreshLayout.mState;
                    DXRefreshState dXRefreshState2 = DXRefreshState.None;
                    if (dXRefreshState == dXRefreshState2 && dXRefreshLayout.mViceState == DXRefreshState.Refreshing) {
                        dXRefreshLayout.mViceState = dXRefreshState2;
                    } else {
                        ValueAnimator valueAnimator = dXRefreshLayout.reboundAnimator;
                        if (valueAnimator != null && dXRefreshState.isHeader && (dXRefreshState.isDragging || dXRefreshState == DXRefreshState.RefreshReleased)) {
                            valueAnimator.setDuration(0L);
                            DXRefreshLayout.this.reboundAnimator.cancel();
                            DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
                            dXRefreshLayout2.reboundAnimator = null;
                            if (dXRefreshLayout2.mKernel.animSpinner(0) == null) {
                                DXRefreshLayout.this.notifyStateChanged(dXRefreshState2);
                            } else {
                                DXRefreshLayout.this.notifyStateChanged(DXRefreshState.PullDownCanceled);
                            }
                        } else if (dXRefreshState == DXRefreshState.Refreshing && dXRefreshLayout.mRefreshHeader != null && dXRefreshLayout.mRefreshContent != null) {
                            this.count = i4 + 1;
                            dXRefreshLayout.mHandler.postDelayed(this, i2);
                            DXRefreshLayout.this.notifyStateChanged(DXRefreshState.RefreshFinish);
                            if (bool == Boolean.FALSE) {
                                DXRefreshLayout.this.setNoMoreData(false);
                            }
                        }
                    }
                    if (bool == Boolean.TRUE) {
                        DXRefreshLayout.this.setNoMoreData(true);
                        return;
                    }
                    return;
                }
                DXRefreshLayout dXRefreshLayout3 = DXRefreshLayout.this;
                int iOnFinish = dXRefreshLayout3.mRefreshHeader.onFinish(dXRefreshLayout3, z);
                if (iOnFinish < Integer.MAX_VALUE) {
                    DXRefreshLayout dXRefreshLayout4 = DXRefreshLayout.this;
                    if (dXRefreshLayout4.mIsBeingDragged || dXRefreshLayout4.mNestedInProgress) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        DXRefreshLayout dXRefreshLayout5 = DXRefreshLayout.this;
                        if (dXRefreshLayout5.mIsBeingDragged) {
                            float f = dXRefreshLayout5.mLastTouchY;
                            dXRefreshLayout5.mTouchY = f;
                            dXRefreshLayout5.mTouchSpinner = 0;
                            dXRefreshLayout5.mIsBeingDragged = false;
                            DXRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, dXRefreshLayout5.mLastTouchX, (f + dXRefreshLayout5.mSpinner) - (dXRefreshLayout5.mTouchSlop * 2), 0));
                            DXRefreshLayout dXRefreshLayout6 = DXRefreshLayout.this;
                            DXRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, dXRefreshLayout6.mLastTouchX, dXRefreshLayout6.mLastTouchY + dXRefreshLayout6.mSpinner, 0));
                        }
                        DXRefreshLayout dXRefreshLayout7 = DXRefreshLayout.this;
                        if (dXRefreshLayout7.mNestedInProgress) {
                            dXRefreshLayout7.mTotalUnconsumed = 0;
                            DXRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, dXRefreshLayout7.mLastTouchX, dXRefreshLayout7.mLastTouchY, 0));
                            DXRefreshLayout dXRefreshLayout8 = DXRefreshLayout.this;
                            dXRefreshLayout8.mNestedInProgress = false;
                            dXRefreshLayout8.mTouchSpinner = 0;
                        }
                    }
                    DXRefreshLayout dXRefreshLayout9 = DXRefreshLayout.this;
                    int i5 = dXRefreshLayout9.mSpinner;
                    if (i5 <= 0) {
                        if (i5 < 0) {
                            dXRefreshLayout9.animSpinner(0, iOnFinish, dXRefreshLayout9.mReboundInterpolator, dXRefreshLayout9.mReboundDuration);
                            return;
                        } else {
                            dXRefreshLayout9.mKernel.moveSpinner(0, false);
                            DXRefreshLayout.this.mKernel.setState(DXRefreshState.None);
                            return;
                        }
                    }
                    ValueAnimator valueAnimatorAnimSpinner = dXRefreshLayout9.animSpinner(0, iOnFinish, dXRefreshLayout9.mReboundInterpolator, dXRefreshLayout9.mReboundDuration);
                    DXRefreshLayout dXRefreshLayout10 = DXRefreshLayout.this;
                    ValueAnimator.AnimatorUpdateListener animatorUpdateListenerScrollContentWhenFinished = dXRefreshLayout10.mEnableScrollContentWhenRefreshed ? dXRefreshLayout10.mRefreshContent.scrollContentWhenFinished(dXRefreshLayout10.mSpinner) : null;
                    if (valueAnimatorAnimSpinner == null || animatorUpdateListenerScrollContentWhenFinished == null) {
                        return;
                    }
                    valueAnimatorAnimSpinner.addUpdateListener(animatorUpdateListenerScrollContentWhenFinished);
                }
            }
        };
        if (i3 > 0) {
            this.mHandler.postDelayed(runnable, i3);
        } else {
            runnable.run();
        }
        return this;
    }

    public DXRefreshLayout finishRefreshWithNoMoreData() {
        return finishRefresh(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.mLastOpenTime))), 300) << 16, true, Boolean.TRUE);
    }

    public DXRefreshLayout closeHeaderOrFooter() {
        DXRefreshState dXRefreshState;
        DXRefreshState dXRefreshState2 = this.mState;
        DXRefreshState dXRefreshState3 = DXRefreshState.None;
        if (dXRefreshState2 == dXRefreshState3 && ((dXRefreshState = this.mViceState) == DXRefreshState.Refreshing || dXRefreshState == DXRefreshState.Loading)) {
            this.mViceState = dXRefreshState3;
        }
        if (dXRefreshState2 == DXRefreshState.PullDownLoadNoData) {
            this.mKernel.moveSpinner(0, true);
            return this;
        }
        if (dXRefreshState2 == DXRefreshState.Refreshing) {
            finishRefresh();
        } else if (this.mKernel.animSpinner(0) == null) {
            notifyStateChanged(dXRefreshState3);
        } else if (this.mState.isHeader) {
            notifyStateChanged(DXRefreshState.PullDownCanceled);
        } else {
            notifyStateChanged(DXRefreshState.PullUpCanceled);
        }
        return this;
    }

    public boolean autoRefresh() {
        return autoRefresh(this.mAttachedToWindow ? 0 : 400, this.mReboundDuration, (this.mHeaderMaxDragRate + this.mHeaderTriggerRate) / 2.0f, false);
    }

    public boolean autoRefresh(int i) {
        return autoRefresh(i, this.mReboundDuration, (this.mHeaderMaxDragRate + this.mHeaderTriggerRate) / 2.0f, false);
    }

    public boolean autoRefreshAnimationOnly() {
        return autoRefresh(this.mAttachedToWindow ? 0 : 400, this.mReboundDuration, (this.mHeaderMaxDragRate + this.mHeaderTriggerRate) / 2.0f, true);
    }

    public boolean autoRefresh(int i, final int i2, final float f, final boolean z) {
        if (this.mState != DXRefreshState.None || !isEnableRefreshOrLoadMore(this.mEnableRefresh)) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout.5
            @Override // java.lang.Runnable
            public void run() {
                DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
                if (dXRefreshLayout.mViceState != DXRefreshState.Refreshing) {
                    return;
                }
                ValueAnimator valueAnimator = dXRefreshLayout.reboundAnimator;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(0L);
                    DXRefreshLayout.this.reboundAnimator.cancel();
                    DXRefreshLayout.this.reboundAnimator = null;
                }
                DXRefreshLayout.this.mLastTouchX = r0.getMeasuredWidth() / 2.0f;
                DXRefreshLayout.this.mKernel.setState(DXRefreshState.PullDownToRefresh);
                DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
                int i3 = dXRefreshLayout2.mHeaderHeight;
                float f2 = i3 == 0 ? dXRefreshLayout2.mHeaderTriggerRate : i3;
                float f3 = f;
                if (f3 < 10.0f) {
                    f3 *= f2;
                }
                dXRefreshLayout2.reboundAnimator = ValueAnimator.ofInt(dXRefreshLayout2.mSpinner, (int) f3);
                DXRefreshLayout.this.reboundAnimator.setDuration(i2);
                DXRefreshLayout.this.reboundAnimator.setInterpolator(new DXRefreshLayoutUtil(DXRefreshLayoutUtil.INTERPOLATOR_VISCOUS_FLUID));
                DXRefreshLayout.this.reboundAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout.5.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        DXRefreshLayout dXRefreshLayout3 = DXRefreshLayout.this;
                        if (dXRefreshLayout3.reboundAnimator == null || dXRefreshLayout3.mRefreshHeader == null) {
                            return;
                        }
                        dXRefreshLayout3.mKernel.moveSpinner(((Integer) valueAnimator2.getAnimatedValue()).intValue(), true);
                    }
                });
                DXRefreshLayout.this.reboundAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout.5.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (animator == null || animator.getDuration() != 0) {
                            DXRefreshLayout dXRefreshLayout3 = DXRefreshLayout.this;
                            dXRefreshLayout3.reboundAnimator = null;
                            if (dXRefreshLayout3.mRefreshHeader != null) {
                                DXRefreshState dXRefreshState = dXRefreshLayout3.mState;
                                DXRefreshState dXRefreshState2 = DXRefreshState.ReleaseToRefresh;
                                if (dXRefreshState != dXRefreshState2) {
                                    dXRefreshLayout3.mKernel.setState(dXRefreshState2);
                                }
                                DXRefreshLayout.this.setStateRefreshing(!z);
                                return;
                            }
                            dXRefreshLayout3.mKernel.setState(DXRefreshState.None);
                        }
                    }
                });
                DXRefreshLayout.this.reboundAnimator.start();
            }
        };
        setViceState(DXRefreshState.Refreshing);
        if (i > 0) {
            this.mHandler.postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }

    public boolean isRefreshing() {
        return this.mState == DXRefreshState.Refreshing;
    }

    private boolean canPullDown() {
        return this.mEnableOverScrollDrag || this.mEnableRefresh || isEnablePullLoadMore();
    }

    public class RefreshKernel {
        public RefreshKernel() {
        }

        @NonNull
        public DXRefreshLayout getRefreshLayout() {
            return DXRefreshLayout.this;
        }

        @NonNull
        public DXRefreshContent getRefreshContent() {
            return DXRefreshLayout.this.mRefreshContent;
        }

        public RefreshKernel setState(@NonNull DXRefreshState dXRefreshState) {
            if (dXRefreshState.isPullDownLoadState()) {
                DXRefreshLayout.this.notifyStateChanged(dXRefreshState);
                return null;
            }
            switch (C199716.f71246x3db8dee6[dXRefreshState.ordinal()]) {
                case 1:
                    DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
                    DXRefreshState dXRefreshState2 = dXRefreshLayout.mState;
                    DXRefreshState dXRefreshState3 = DXRefreshState.None;
                    if (dXRefreshState2 != dXRefreshState3 && dXRefreshLayout.mSpinner == 0) {
                        dXRefreshLayout.notifyStateChanged(dXRefreshState3);
                    } else if (dXRefreshLayout.mSpinner != 0) {
                        animSpinner(0);
                    }
                    return null;
                case 2:
                    DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
                    if (!dXRefreshLayout2.mState.isOpening && dXRefreshLayout2.isEnableRefreshOrLoadMore(dXRefreshLayout2.mEnableRefresh)) {
                        DXRefreshLayout.this.notifyStateChanged(DXRefreshState.PullDownToRefresh);
                    } else {
                        DXRefreshLayout.this.setViceState(DXRefreshState.PullDownToRefresh);
                    }
                    return null;
                case 3:
                    DXRefreshLayout dXRefreshLayout3 = DXRefreshLayout.this;
                    if (!dXRefreshLayout3.mState.isOpening && dXRefreshLayout3.isEnableRefreshOrLoadMore(dXRefreshLayout3.mEnableRefresh)) {
                        DXRefreshLayout.this.notifyStateChanged(DXRefreshState.ReleaseToRefresh);
                    } else {
                        DXRefreshLayout.this.setViceState(DXRefreshState.ReleaseToRefresh);
                    }
                    return null;
                case 4:
                    DXRefreshLayout dXRefreshLayout4 = DXRefreshLayout.this;
                    if (!dXRefreshLayout4.mState.isOpening && dXRefreshLayout4.isEnableRefreshOrLoadMore(dXRefreshLayout4.mEnableRefresh)) {
                        DXRefreshLayout.this.notifyStateChanged(DXRefreshState.ReleaseToTwoLevel);
                    } else {
                        DXRefreshLayout.this.setViceState(DXRefreshState.ReleaseToTwoLevel);
                    }
                    return null;
                case 5:
                    DXRefreshLayout dXRefreshLayout5 = DXRefreshLayout.this;
                    if (!dXRefreshLayout5.mState.isOpening && dXRefreshLayout5.isEnableRefreshOrLoadMore(dXRefreshLayout5.mEnableRefresh)) {
                        DXRefreshLayout.this.notifyStateChanged(DXRefreshState.RefreshReleased);
                    } else {
                        DXRefreshLayout.this.setViceState(DXRefreshState.RefreshReleased);
                    }
                    return null;
                case 6:
                    DXRefreshLayout.this.setStateRefreshing(true);
                    return null;
                default:
                    DXRefreshLayout.this.notifyStateChanged(dXRefreshState);
                    return null;
            }
        }

        public RefreshKernel finishTwoLevel() {
            DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
            if (dXRefreshLayout.mState == DXRefreshState.TwoLevel) {
                dXRefreshLayout.mKernel.setState(DXRefreshState.TwoLevelFinish);
                if (DXRefreshLayout.this.mSpinner == 0) {
                    moveSpinner(0, false);
                    DXRefreshLayout.this.notifyStateChanged(DXRefreshState.None);
                } else {
                    animSpinner(0).setDuration(DXRefreshLayout.this.mFloorDuration);
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public RefreshKernel moveSpinner(int i, boolean z) {
            boolean z2;
            int i2;
            DXRefreshComponent dXRefreshComponent;
            DXRefreshComponent dXRefreshComponent2;
            DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
            if (dXRefreshLayout.mSpinner == i && ((dXRefreshComponent2 = dXRefreshLayout.mRefreshHeader) == null || !dXRefreshComponent2.isSupportHorizontalDrag())) {
                return this;
            }
            DXRefreshLayout dXRefreshLayout2 = DXRefreshLayout.this;
            if (dXRefreshLayout2.mState == DXRefreshState.PullDownLoadNoData && i != 0) {
                if (dXRefreshLayout2.mSpinner == 0) {
                    return this;
                }
                i = 0;
            }
            int i3 = dXRefreshLayout2.mSpinner;
            dXRefreshLayout2.mSpinner = i;
            if (z) {
                DXRefreshState dXRefreshState = dXRefreshLayout2.mViceState;
                if ((dXRefreshState.isDragging || dXRefreshState.isOpening) && (!dXRefreshLayout2.isEnablePullLoadMore() || DXRefreshLayout.this.mSpinner < 0)) {
                    DXRefreshLayout dXRefreshLayout3 = DXRefreshLayout.this;
                    int i4 = dXRefreshLayout3.mSpinner;
                    float f = i4;
                    float f2 = dXRefreshLayout3.mHeaderTriggerRate;
                    if (f2 < 10.0f) {
                        f2 *= dXRefreshLayout3.mHeaderHeight;
                    }
                    if (f > f2) {
                        if (dXRefreshLayout3.mState != DXRefreshState.ReleaseToTwoLevel) {
                            dXRefreshLayout3.mKernel.setState(DXRefreshState.ReleaseToRefresh);
                        }
                    } else {
                        float f3 = -i4;
                        float f4 = dXRefreshLayout3.mFooterTriggerRate;
                        if (f4 < 10.0f) {
                            f4 *= dXRefreshLayout3.mFooterHeight;
                        }
                        if (f3 > f4 && !dXRefreshLayout3.mFooterNoMoreData) {
                            dXRefreshLayout3.mKernel.setState(DXRefreshState.ReleaseToLoad);
                        } else if (i4 < 0 && !dXRefreshLayout3.mFooterNoMoreData) {
                            dXRefreshLayout3.mKernel.setState(DXRefreshState.PullUpToLoad);
                        } else if (i4 > 0) {
                            dXRefreshLayout3.mKernel.setState(DXRefreshState.PullDownToRefresh);
                        }
                    }
                }
            }
            if (DXRefreshLayout.this.isEnablePullLoadMore()) {
                DXRefreshLayout dXRefreshLayout4 = DXRefreshLayout.this;
                if (dXRefreshLayout4.mEnableAutoPullLoadMore && dXRefreshLayout4.mSpinner > 0 && dXRefreshLayout4.mState == DXRefreshState.None) {
                    dXRefreshLayout4.mKernel.setState(DXRefreshState.PullDownLoading);
                }
            }
            DXRefreshLayout dXRefreshLayout5 = DXRefreshLayout.this;
            if (dXRefreshLayout5.mRefreshContent != null) {
                if (i < 0) {
                    z2 = false;
                    i2 = 0;
                    if (z2) {
                        DXRefreshLayout.this.mRefreshContent.moveSpinner(i2, -1, -1);
                        DXRefreshLayout dXRefreshLayout6 = DXRefreshLayout.this;
                        if (((dXRefreshLayout6.mEnableClipHeaderWhenFixedBehind && (dXRefreshComponent = dXRefreshLayout6.mRefreshHeader) != null && dXRefreshComponent.getSpinnerStyle() == DXSpinnerStyle.FixedBehind) || DXRefreshLayout.this.mHeaderBackgroundColor != 0) && (i2 >= 0 || i3 > 0)) {
                            dXRefreshLayout2.invalidate();
                        }
                    }
                } else {
                    if (dXRefreshLayout5.isEnableTranslationContent(dXRefreshLayout5.mEnableHeaderTranslationContent, dXRefreshLayout5.mRefreshHeader)) {
                        i2 = i;
                    } else {
                        if (i3 < 0) {
                            i2 = 0;
                        }
                        z2 = false;
                        i2 = 0;
                        if (z2) {
                        }
                    }
                    z2 = true;
                    if (z2) {
                    }
                }
            }
            if ((i >= 0 || i3 > 0) && DXRefreshLayout.this.mRefreshHeader != null) {
                int iMax = Math.max(i, 0);
                DXRefreshLayout dXRefreshLayout7 = DXRefreshLayout.this;
                int i5 = dXRefreshLayout7.mHeaderHeight;
                float f5 = dXRefreshLayout7.mHeaderMaxDragRate;
                if (f5 < 10.0f) {
                    f5 *= i5;
                }
                int i6 = (int) f5;
                float f6 = iMax * 1.0f;
                float f7 = dXRefreshLayout7.mHeaderTriggerRate;
                if (f7 < 10.0f) {
                    f7 *= i5;
                }
                float f8 = f6 / f7;
                if (dXRefreshLayout7.isEnableRefreshOrLoadMore(dXRefreshLayout7.mEnableRefresh) || DXRefreshLayout.this.isEnablePullLoadMore() || (DXRefreshLayout.this.mState == DXRefreshState.RefreshFinish && !z)) {
                    DXRefreshLayout dXRefreshLayout8 = DXRefreshLayout.this;
                    if (i3 != dXRefreshLayout8.mSpinner) {
                        if (dXRefreshLayout8.mRefreshHeader.getSpinnerStyle() == DXSpinnerStyle.Translate) {
                            DXRefreshLayout.this.mRefreshHeader.getView().setTranslationY(DXRefreshLayout.this.mSpinner);
                            DXRefreshLayout dXRefreshLayout9 = DXRefreshLayout.this;
                            if (dXRefreshLayout9.mHeaderBackgroundColor != 0 && dXRefreshLayout9.mPaint != null && !dXRefreshLayout9.isEnableTranslationContent(dXRefreshLayout9.mEnableHeaderTranslationContent, dXRefreshLayout9.mRefreshHeader)) {
                                dXRefreshLayout2.invalidate();
                            }
                        } else if (DXRefreshLayout.this.mRefreshHeader.getSpinnerStyle().scale) {
                            View view = DXRefreshLayout.this.mRefreshHeader.getView();
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : DXRefreshLayout.sDefaultMarginLP;
                            view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((DXRefreshLayout.this.mSpinner - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                            int i7 = marginLayoutParams.leftMargin;
                            int i8 = marginLayoutParams.topMargin + DXRefreshLayout.this.mHeaderInsetStart;
                            view.layout(i7, i8, view.getMeasuredWidth() + i7, view.getMeasuredHeight() + i8);
                        }
                        DXRefreshLayout.this.mRefreshHeader.onMoving(z, f8, iMax, i5, i6);
                    }
                    if (z && DXRefreshLayout.this.mRefreshHeader.isSupportHorizontalDrag()) {
                        int i9 = (int) DXRefreshLayout.this.mLastTouchX;
                        int width = dXRefreshLayout2.getWidth();
                        DXRefreshLayout dXRefreshLayout10 = DXRefreshLayout.this;
                        dXRefreshLayout10.mRefreshHeader.onHorizontalDrag(dXRefreshLayout10.mLastTouchX / (width != 0 ? width : 1), i9, width);
                    }
                }
            }
            return this;
        }

        public ValueAnimator animSpinner(int i) {
            DXRefreshLayout dXRefreshLayout = DXRefreshLayout.this;
            return dXRefreshLayout.animSpinner(i, 0, dXRefreshLayout.mReboundInterpolator, dXRefreshLayout.mReboundDuration);
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout$6 */
    public static /* synthetic */ class C199716 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$android$dinamicx$widget$refresh$layout$constant$DXRefreshState */
        static final /* synthetic */ int[] f71246x3db8dee6;

        static {
            int[] iArr = new int[DXRefreshState.values().length];
            f71246x3db8dee6 = iArr;
            try {
                iArr[DXRefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71246x3db8dee6[DXRefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71246x3db8dee6[DXRefreshState.ReleaseToRefresh.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71246x3db8dee6[DXRefreshState.ReleaseToTwoLevel.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71246x3db8dee6[DXRefreshState.RefreshReleased.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71246x3db8dee6[DXRefreshState.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }
}
