package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.view.DXNativeRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXHorizontalAutoScrollLayoutWidgetNode extends DXScrollerLayout {
    public static final long DXHORIZONTALAUTOSCROLLLAYOUT_ENABLEMANUALSCROLL = -4474873398134391738L;
    public static final long DXHORIZONTALAUTOSCROLLLAYOUT_HORIZONTALAUTOSCROLLLAYOUT = -5197949290532568118L;
    public static final long DXHORIZONTALAUTOSCROLLLAYOUT_SPEED = 19481003436246L;
    public static final long DXHORIZONTALAUTOSCROLLLAYOUT_TRIGGERBYPLAYCONTROL_ANDROID = -2201584159554498174L;
    private static final String TAG = "HorizontalAutoScrollLayoutWidgetNode";
    private boolean enableManualScroll = false;
    private boolean triggerByPlayControl_android = false;
    private double speed = 30.0d;
    private boolean isDetached = false;

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXHorizontalAutoScrollLayoutWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXHorizontalAutoScrollLayoutWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode instanceof DXHorizontalAutoScrollLayoutWidgetNode) {
            super.onClone(dXWidgetNode, z);
            DXHorizontalAutoScrollLayoutWidgetNode dXHorizontalAutoScrollLayoutWidgetNode = (DXHorizontalAutoScrollLayoutWidgetNode) dXWidgetNode;
            this.enableManualScroll = dXHorizontalAutoScrollLayoutWidgetNode.enableManualScroll;
            this.triggerByPlayControl_android = dXHorizontalAutoScrollLayoutWidgetNode.triggerByPlayControl_android;
            this.speed = dXHorizontalAutoScrollLayoutWidgetNode.speed;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.videoc.expose.core.IVideoControlWidgetNode
    public void triggerVideoPlayControl() {
        View nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXNativeRecyclerView) {
            doAutoScrollAnimation((RecyclerView) nativeView, true);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.videoc.expose.core.IVideoControlWidgetNode
    public void stopVideoPlayControl() {
        View nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView != null) {
            nativeView.clearAnimation();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        int contentOffset;
        DXNativeRecyclerView dXNativeRecyclerView = new DXNativeRecyclerView(context) { // from class: com.taobao.android.dinamicx.widget.DXHorizontalAutoScrollLayoutWidgetNode.1
            @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                if (!DXHorizontalAutoScrollLayoutWidgetNode.this.enableManualScroll) {
                    return motionEvent.getAction() == 2 || super.onTouchEvent(motionEvent);
                }
                clearAnimation();
                return super.onTouchEvent(motionEvent);
            }

            @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                if (DXHorizontalAutoScrollLayoutWidgetNode.this.isDetached) {
                    DXHorizontalAutoScrollLayoutWidgetNode.this.isDetached = false;
                    DXRemoteLog.remoteLoge("HorizontalAutoScrollLayoutWidgetNode onAttachedToWindow after onDetachedFromWindow");
                    DXHorizontalAutoScrollLayoutWidgetNode.this.doAutoScrollAnimation(this, false);
                }
            }

            @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
            public void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                DXRemoteLog.remoteLoge("HorizontalAutoScrollLayoutWidgetNode onDetachedFromWindow");
                DXHorizontalAutoScrollLayoutWidgetNode.this.isDetached = true;
            }
        };
        closeDefaultAnimator(dXNativeRecyclerView);
        if (getOrientation() == 0 && (contentOffset = getContentOffset()) > 0) {
            DXRemoteLog.remoteLoge("HorizontalAutoScrollLayoutWidgetNode " + dXNativeRecyclerView.hashCode() + ", createView contentOffset: " + contentOffset);
            dXNativeRecyclerView.scrollBy(contentOffset, 0);
        }
        return dXNativeRecyclerView;
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        super.onRenderView(context, view);
        if (getOrientation() == 0 && (view instanceof RecyclerView)) {
            doAutoScrollAnimation((RecyclerView) view, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAutoScrollAnimation(RecyclerView recyclerView, boolean z) {
        int contentOffset;
        DXHorizontalAutoScrollLayoutWidgetNode dXHorizontalAutoScrollLayoutWidgetNode;
        if (!this.triggerByPlayControl_android || z) {
            DXHorizontalAutoScrollLayoutWidgetNode dXHorizontalAutoScrollLayoutWidgetNode2 = (DXHorizontalAutoScrollLayoutWidgetNode) getDXRuntimeContext().getWidgetNode();
            Object tag = recyclerView.getTag(DXWidgetNode.TAG_WIDGET_NODE);
            if ((tag instanceof DXHorizontalAutoScrollLayoutWidgetNode) && (dXHorizontalAutoScrollLayoutWidgetNode = (DXHorizontalAutoScrollLayoutWidgetNode) tag) != dXHorizontalAutoScrollLayoutWidgetNode2) {
                DXRemoteLog.remoteLoge(recyclerView.hashCode() + " onAttachedToWindow scrollerLayout not match");
                dXHorizontalAutoScrollLayoutWidgetNode2 = dXHorizontalAutoScrollLayoutWidgetNode;
            }
            if (dXHorizontalAutoScrollLayoutWidgetNode2 == null) {
                return;
            }
            int measuredWidth = dXHorizontalAutoScrollLayoutWidgetNode2.contentHorizontalLength - dXHorizontalAutoScrollLayoutWidgetNode2.getMeasuredWidth();
            if (measuredWidth <= 0 || dXHorizontalAutoScrollLayoutWidgetNode2.getContentOffset() <= 0) {
                contentOffset = 0;
            } else {
                contentOffset = dXHorizontalAutoScrollLayoutWidgetNode2.getContentOffset();
                measuredWidth -= contentOffset;
            }
            int iMax = Math.max(measuredWidth, 0);
            long j = (long) ((((double) iMax) / this.speed) * 1000.0d);
            DXRemoteLog.remoteLoge("HorizontalAutoScrollLayoutWidgetNode , animationDistance: " + iMax);
            if (iMax <= 0 || iMax == dXHorizontalAutoScrollLayoutWidgetNode2.getContentOffset()) {
                return;
            }
            Animation animation = new Animation(contentOffset, iMax, recyclerView) { // from class: com.taobao.android.dinamicx.widget.DXHorizontalAutoScrollLayoutWidgetNode.2
                private int appliedOffset;
                final /* synthetic */ int val$animationDistance;
                final /* synthetic */ int val$initContentOffset;
                final /* synthetic */ RecyclerView val$recyclerView;

                {
                    this.val$initContentOffset = contentOffset;
                    this.val$animationDistance = iMax;
                    this.val$recyclerView = recyclerView;
                    this.appliedOffset = contentOffset;
                }

                @Override // android.view.animation.Animation
                public void applyTransformation(float f, Transformation transformation) {
                    int i = ((int) (this.val$animationDistance * f)) + this.val$initContentOffset;
                    int iMax2 = Math.max(i - this.appliedOffset, 0);
                    if (iMax2 > 0) {
                        DXHorizontalAutoScrollLayoutWidgetNode.this.logAnimationProcess(this.val$recyclerView, i, this.appliedOffset, iMax2);
                        this.val$recyclerView.scrollBy(iMax2, 0);
                        this.appliedOffset = i;
                    }
                }
            };
            animation.setInterpolator(new LinearInterpolator());
            animation.setDuration(j);
            recyclerView.clearAnimation();
            recyclerView.startAnimation(animation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logAnimationProcess(RecyclerView recyclerView, int i, int i2, int i3) {
        if (DinamicXEngine.isDebug()) {
            DXRemoteLog.remoteLoge("HorizontalAutoScrollLayoutWidgetNode " + recyclerView.hashCode() + " targetOffset:" + i + ", appliedOffset: " + i2 + ", nodeContentOffset: " + getNodeContentOffset(recyclerView) + ", deltaOffset: " + i3);
        }
    }

    private int getNodeContentOffset(RecyclerView recyclerView) {
        int contentOffset;
        try {
            Object tag = recyclerView.getTag(DXWidgetNode.TAG_WIDGET_NODE);
            if (tag instanceof DXHorizontalAutoScrollLayoutWidgetNode) {
                contentOffset = ((DXHorizontalAutoScrollLayoutWidgetNode) tag).getContentOffset();
            } else {
                contentOffset = getContentOffset();
            }
            return contentOffset;
        } catch (Throwable th) {
            DXRemoteLog.remoteLoge("HorizontalAutoScrollLayoutWidgetNode getNodeContentOffset error: " + th.getLocalizedMessage());
            return 0;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        if (j == DXHORIZONTALAUTOSCROLLLAYOUT_SPEED) {
            this.speed = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXHORIZONTALAUTOSCROLLLAYOUT_ENABLEMANUALSCROLL) {
            this.enableManualScroll = i != 0;
        } else if (j == DXHORIZONTALAUTOSCROLLLAYOUT_TRIGGERBYPLAYCONTROL_ANDROID) {
            this.triggerByPlayControl_android = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public double getDefaultValueForDoubleAttr(long j) {
        if (j == DXHORIZONTALAUTOSCROLLLAYOUT_SPEED) {
            return 30.0d;
        }
        return super.getDefaultValueForDoubleAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXHORIZONTALAUTOSCROLLLAYOUT_ENABLEMANUALSCROLL || j == DXHORIZONTALAUTOSCROLLLAYOUT_TRIGGERBYPLAYCONTROL_ANDROID) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }
}
