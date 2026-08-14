package com.kwad.components.core.page.recycle;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.kwad.components.core.page.recycle.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13875b extends C13880g {
    private Rect aeQ;
    private int aeR;
    private int aeS;
    private boolean aeT;
    private int aeU;
    private a aeV;
    private boolean aeW;
    private boolean aeX;

    /* JADX INFO: renamed from: com.kwad.components.core.page.recycle.b$a */
    public interface a {
        /* JADX INFO: renamed from: uJ */
        boolean m64330uJ();
    }

    public C13875b(Context context) {
        this(context, null);
    }

    public C13875b(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C13875b(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aeU = Integer.MIN_VALUE;
        this.aeX = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.aeR != 0) {
            m64328uH();
            Rect rect = this.aeQ;
            if (rect != null && !rect.isEmpty()) {
                canvas.save();
                canvas.clipRect(this.aeQ);
                canvas.drawColor(this.aeR);
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    public void setIgnoreTouchSwipeHandler(a aVar) {
        this.aeV = aVar;
    }

    public void setUseCustomScrollToPosition(boolean z) {
        this.aeT = z;
    }

    public void setDisableScroll(boolean z) {
        this.aeW = z;
    }

    public void setUnderneathColor(int i) {
        this.aeR = i;
        m64328uH();
        invalidate();
    }

    /* JADX INFO: renamed from: uH */
    private void m64328uH() {
        Rect rect = this.aeQ;
        if (rect == null) {
            this.aeQ = new Rect();
        } else {
            rect.setEmpty();
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                this.aeQ.union(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        if (this.aeT) {
            scrollToPositionWithOffset(i, 0);
        } else {
            super.scrollToPosition(i);
        }
    }

    private void scrollToPositionWithOffset(int i, int i2) {
        m64327a(i, getHeight(), 0);
    }

    /* JADX INFO: renamed from: a */
    private void m64327a(int i, int i2, int i3) {
        while (true) {
            if (this.aeU == Integer.MIN_VALUE) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                this.aeU = iArr[1];
            }
            int iFindFirstVisibleItemPosition = C13879f.m64335b(this).findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = C13879f.m64335b(this).findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1) {
                return;
            }
            if (i >= iFindFirstVisibleItemPosition && i <= iFindLastVisibleItemPosition) {
                int i4 = i - iFindFirstVisibleItemPosition;
                if (getChildCount() > i4) {
                    int[] iArr2 = new int[2];
                    getChildAt(i4).getLocationOnScreen(iArr2);
                    scrollBy(0, (iArr2[1] - this.aeU) - i3);
                    return;
                }
                return;
            }
            if (i > iFindLastVisibleItemPosition) {
                scrollBy(0, i2);
                m64327a(i, i2, i3);
                return;
            }
            scrollBy(0, -i2);
        }
    }

    public void setDownStop(boolean z) {
        this.aeX = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.aeW) {
            return false;
        }
        if (motionEvent.getAction() == 0 && this.aeX) {
            stopScroll();
        }
        a aVar = this.aeV;
        if (aVar == null || !aVar.m64330uJ()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.aeW) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int i3 = this.aeS;
        if (i3 > 0 && i3 < size) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.aeS, View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m64329uI();
    }

    /* JADX INFO: renamed from: uI */
    private void m64329uI() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter instanceof AbstractC13877d) {
            ((AbstractC13877d) adapter).m64333uM();
        }
    }
}
