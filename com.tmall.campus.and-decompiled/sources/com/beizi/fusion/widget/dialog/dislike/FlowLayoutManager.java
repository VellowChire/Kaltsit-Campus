package com.beizi.fusion.widget.dialog.dislike;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class FlowLayoutManager extends RecyclerView.LayoutManager {

    /* JADX INFO: renamed from: b */
    protected int f27369b;

    /* JADX INFO: renamed from: c */
    protected int f27370c;

    /* JADX INFO: renamed from: d */
    private int f27371d;

    /* JADX INFO: renamed from: e */
    private int f27372e;

    /* JADX INFO: renamed from: f */
    private int f27373f;

    /* JADX INFO: renamed from: g */
    private int f27374g;

    /* JADX INFO: renamed from: a */
    final FlowLayoutManager f27368a = this;

    /* JADX INFO: renamed from: h */
    private int f27375h = 0;

    /* JADX INFO: renamed from: i */
    protected int f27376i = 0;

    /* JADX INFO: renamed from: j */
    private C6737b f27377j = new C6737b();

    /* JADX INFO: renamed from: k */
    private List f27378k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private SparseArray f27379l = new SparseArray();

    /* JADX INFO: renamed from: com.beizi.fusion.widget.dialog.dislike.FlowLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6736a {

        /* JADX INFO: renamed from: a */
        int f27380a;

        /* JADX INFO: renamed from: b */
        View f27381b;

        /* JADX INFO: renamed from: c */
        Rect f27382c;

        public C6736a(int i, View view, Rect rect) {
            this.f27380a = i;
            this.f27381b = view;
            this.f27382c = rect;
        }

        /* JADX INFO: renamed from: a */
        public void m25475a(Rect rect) {
            this.f27382c = rect;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.dialog.dislike.FlowLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6737b {

        /* JADX INFO: renamed from: a */
        float f27384a;

        /* JADX INFO: renamed from: b */
        float f27385b;

        /* JADX INFO: renamed from: c */
        List f27386c = new ArrayList();

        public C6737b() {
        }

        /* JADX INFO: renamed from: a */
        public void m25476a(float f) {
            this.f27384a = f;
        }

        /* JADX INFO: renamed from: b */
        public void m25478b(float f) {
            this.f27385b = f;
        }

        /* JADX INFO: renamed from: a */
        public void m25477a(C6736a c6736a) {
            this.f27386c.add(c6736a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25473a(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.isPreLayout() || getItemCount() == 0) {
            return;
        }
        new Rect(getPaddingLeft(), getPaddingTop() + this.f27375h, getWidth() - getPaddingRight(), this.f27375h + (getHeight() - getPaddingBottom()));
        for (int i = 0; i < this.f27378k.size(); i++) {
            C6737b c6737b = (C6737b) this.f27378k.get(i);
            float f = c6737b.f27384a;
            List list = c6737b.f27386c;
            for (int i2 = 0; i2 < list.size(); i2++) {
                View view = ((C6736a) list.get(i2)).f27381b;
                measureChildWithMargins(view, 0, 0);
                addView(view);
                Rect rect = ((C6736a) list.get(i2)).f27382c;
                int i3 = rect.left;
                int i4 = rect.top;
                int i5 = this.f27375h;
                layoutDecoratedWithMargins(view, i3, i4 - i5, rect.right, rect.bottom - i5);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private int m25474b() {
        return (this.f27368a.getHeight() - this.f27368a.getPaddingBottom()) - this.f27368a.getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.f27376i = 0;
        int i = this.f27372e;
        this.f27377j = new C6737b();
        this.f27378k.clear();
        this.f27379l.clear();
        removeAllViews();
        if (getItemCount() == 0) {
            detachAndScrapAttachedViews(recycler);
            this.f27375h = 0;
            return;
        }
        if (getChildCount() == 0 && state.isPreLayout()) {
            return;
        }
        detachAndScrapAttachedViews(recycler);
        if (getChildCount() == 0) {
            this.f27369b = getWidth();
            this.f27370c = getHeight();
            this.f27371d = getPaddingLeft();
            this.f27373f = getPaddingRight();
            this.f27372e = getPaddingTop();
            this.f27374g = (this.f27369b - this.f27371d) - this.f27373f;
        }
        int i2 = 0;
        int iMax = 0;
        for (int i3 = 0; i3 < getItemCount(); i3++) {
            View viewForPosition = recycler.getViewForPosition(i3);
            if (8 != viewForPosition.getVisibility()) {
                measureChildWithMargins(viewForPosition, 0, 0);
                int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewForPosition);
                int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewForPosition);
                int i4 = i2 + decoratedMeasuredWidth;
                if (i4 <= this.f27374g) {
                    int i5 = this.f27371d + i2;
                    Rect rect = (Rect) this.f27379l.get(i3);
                    if (rect == null) {
                        rect = new Rect();
                    }
                    rect.set(i5, i, decoratedMeasuredWidth + i5, i + decoratedMeasuredHeight);
                    this.f27379l.put(i3, rect);
                    iMax = Math.max(iMax, decoratedMeasuredHeight);
                    this.f27377j.m25477a(new C6736a(decoratedMeasuredHeight, viewForPosition, rect));
                    this.f27377j.m25476a(i);
                    this.f27377j.m25478b(iMax);
                    i2 = i4;
                } else {
                    m25472a();
                    i += iMax;
                    this.f27376i += iMax;
                    int i6 = this.f27371d;
                    Rect rect2 = (Rect) this.f27379l.get(i3);
                    if (rect2 == null) {
                        rect2 = new Rect();
                    }
                    rect2.set(i6, i, i6 + decoratedMeasuredWidth, i + decoratedMeasuredHeight);
                    this.f27379l.put(i3, rect2);
                    this.f27377j.m25477a(new C6736a(decoratedMeasuredHeight, viewForPosition, rect2));
                    this.f27377j.m25476a(i);
                    this.f27377j.m25478b(decoratedMeasuredHeight);
                    i2 = decoratedMeasuredWidth;
                    iMax = decoratedMeasuredHeight;
                }
                if (i3 == getItemCount() - 1) {
                    m25472a();
                    this.f27376i += iMax;
                }
            }
        }
        this.f27376i = Math.max(this.f27376i, m25474b());
        m25473a(recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2 = this.f27375h;
        int i3 = i2 + i;
        if (i3 < 0) {
            i = -i2;
        } else if (i3 > this.f27376i - m25474b()) {
            i = (this.f27376i - m25474b()) - this.f27375h;
        }
        this.f27375h += i;
        offsetChildrenVertical(-i);
        m25473a(recycler, state);
        return i;
    }

    /* JADX INFO: renamed from: a */
    private void m25472a() {
        List list = this.f27377j.f27386c;
        for (int i = 0; i < list.size(); i++) {
            C6736a c6736a = (C6736a) list.get(i);
            int position = getPosition(c6736a.f27381b);
            float f = ((Rect) this.f27379l.get(position)).top;
            C6737b c6737b = this.f27377j;
            if (f < c6737b.f27384a + ((c6737b.f27385b - ((C6736a) list.get(i)).f27380a) / 2.0f)) {
                Rect rect = (Rect) this.f27379l.get(position);
                if (rect == null) {
                    rect = new Rect();
                }
                int i2 = ((Rect) this.f27379l.get(position)).left;
                C6737b c6737b2 = this.f27377j;
                int i3 = (int) (c6737b2.f27384a + ((c6737b2.f27385b - ((C6736a) list.get(i)).f27380a) / 2.0f));
                int i4 = ((Rect) this.f27379l.get(position)).right;
                C6737b c6737b3 = this.f27377j;
                rect.set(i2, i3, i4, (int) (c6737b3.f27384a + ((c6737b3.f27385b - ((C6736a) list.get(i)).f27380a) / 2.0f) + getDecoratedMeasuredHeight(r3)));
                this.f27379l.put(position, rect);
                c6736a.m25475a(rect);
                list.set(i, c6736a);
            }
        }
        C6737b c6737b4 = this.f27377j;
        c6737b4.f27386c = list;
        this.f27378k.add(c6737b4);
        this.f27377j = new C6737b();
    }
}
