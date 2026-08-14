package com.kwad.components.core.page.recycle;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.kwad.components.core.p1037t.RunnableC13982y;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15547ab;

/* JADX INFO: loaded from: classes5.dex */
public class DetailWebRecycleView extends C13875b {
    private int aeY;
    private boolean aeZ;
    private boolean afa;
    private int afb;
    private int afc;
    private boolean afd;
    InterfaceC13873a afe;
    private Runnable aff;
    private RunnableC13982y afg;

    /* JADX INFO: renamed from: ph */
    private int f59368ph;

    /* JADX INFO: renamed from: com.kwad.components.core.page.recycle.DetailWebRecycleView$a */
    public interface InterfaceC13873a {
        /* JADX INFO: renamed from: uK */
        boolean m64320uK();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (i & 2) != 0;
    }

    public DetailWebRecycleView(Context context) {
        this(context, null);
    }

    public DetailWebRecycleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DetailWebRecycleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aeY = 1000;
        this.aeZ = false;
        this.afa = false;
        Runnable runnable = new Runnable() { // from class: com.kwad.components.core.page.recycle.DetailWebRecycleView.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Object field = C15547ab.getField(DetailWebRecycleView.this, "mGapWorker");
                    if (field != null) {
                        C15547ab.callMethod(field, "postFromTraversal", DetailWebRecycleView.this, 0, Integer.valueOf(DetailWebRecycleView.this.aeY));
                    }
                } catch (RuntimeException e) {
                    C14994c.printStackTraceOnly(e);
                }
            }
        };
        this.aff = runnable;
        this.afg = new RunnableC13982y(runnable);
        if (context instanceof Activity) {
            this.f59368ph = C14445a.m66662k((Activity) context);
        } else {
            this.f59368ph = C14445a.getScreenHeight(context);
        }
    }

    public void setTopViewHeight(int i) {
        this.afb = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(this.afg, 50L);
    }

    @Override // com.kwad.components.core.page.recycle.C13875b, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.afg);
    }

    public void setInterceptRequestFocusForWeb(boolean z) {
        this.aeZ = z;
    }

    public void setInterceptRequestFocusForWebFiredOnce(boolean z) {
        this.afa = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.afa) {
            this.afa = false;
        } else {
            if (this.aeZ) {
                return;
            }
            super.requestChildFocus(view, view2);
        }
    }

    @Override // com.kwad.components.core.page.recycle.C13875b, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC13873a interfaceC13873a = this.afe;
        if (interfaceC13873a != null && interfaceC13873a.m64320uK()) {
            return true;
        }
        this.afc = computeVerticalScrollOffset();
        if (motionEvent.getY() <= this.afb - this.afc) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int iComputeVerticalScrollOffset = computeVerticalScrollOffset();
        this.afc = iComputeVerticalScrollOffset;
        if (i2 > 0 && iComputeVerticalScrollOffset < this.afb && !this.afd && iComputeVerticalScrollOffset < this.f59368ph) {
            scrollBy(0, i2);
            iArr[1] = i2;
        }
        if (i2 >= 0 || this.afc <= 0 || ViewCompat.canScrollVertically(view, -1)) {
            return;
        }
        scrollBy(0, i2);
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        int iComputeVerticalScrollOffset = computeVerticalScrollOffset();
        this.afc = iComputeVerticalScrollOffset;
        if (iComputeVerticalScrollOffset >= this.afb) {
            return false;
        }
        fling((int) f, (int) f2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0) {
            View childAt = getLayoutManager().getChildAt(getLayoutManager().getChildCount() - 1);
            if (childAt != null) {
                int bottom = childAt.getBottom();
                int bottom2 = getBottom() - getPaddingBottom();
                int position = getLayoutManager().getPosition(childAt);
                if (bottom == bottom2 && position == getLayoutManager().getItemCount() - 1) {
                    this.afd = true;
                    return;
                }
            }
            this.afd = false;
        }
    }

    public void setInterceptTouchListener(InterfaceC13873a interfaceC13873a) {
        this.afe = interfaceC13873a;
    }
}
