package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.components.core.innerEc.live.widget.AbstractC13742g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13741f extends LinearLayoutManager {

    /* JADX INFO: renamed from: YL */
    @NonNull
    private final RecyclerView f59260YL;

    /* JADX INFO: renamed from: YM */
    private boolean f59261YM;

    /* JADX INFO: renamed from: YN */
    private int f59262YN;

    /* JADX INFO: renamed from: YO */
    private int f59263YO;

    /* JADX INFO: renamed from: YP */
    private AbstractC13742g f59264YP;

    /* JADX INFO: renamed from: YQ */
    private boolean f59265YQ;

    @NonNull
    private final Context mContext;
    private int maxHeight;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return false;
    }

    public C13741f(@NonNull RecyclerView recyclerView) {
        super(recyclerView.getContext(), 1, false);
        this.f59264YP = AbstractC13742g.c.f59277YZ;
        this.maxHeight = 0;
        this.f59265YQ = false;
        this.f59260YL = recyclerView;
        this.mContext = recyclerView.getContext();
        setStackFromEnd(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m63834a(@Nullable a aVar) {
        this.f59261YM = aVar.f59269YM;
        this.f59262YN = aVar.f59270YU;
        this.f59263YO = aVar.f59271YV;
        C14994c.m68254i("LiveCommentLinearLayoutManager", "updateComments, setLiveCommentScrollConfigmEnableNewSpeedStrategy" + this.f59261YM + "mFastScrollSpeedPx" + this.f59262YN + "mSlowScrollSpeedPx" + this.f59263YO);
    }

    /* JADX INFO: renamed from: b */
    public final void m63836b(AbstractC13742g abstractC13742g) {
        C14994c.m68254i("LiveCommentLinearLayoutManager", "setScrollStrategyscrollStrategy" + abstractC13742g);
        this.f59264YP = abstractC13742g;
    }

    /* JADX INFO: renamed from: sS */
    public final AbstractC13742g m63837sS() {
        return this.f59264YP;
    }

    /* JADX INFO: renamed from: aL */
    public final void m63835aL(boolean z) {
        this.f59265YQ = z;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        b bVar = new b(recyclerView.getContext());
        bVar.setTargetPosition(i);
        startSmoothScroll(bVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int getExtraLayoutSpace(RecyclerView.State state) {
        if (this.f59265YQ) {
            if (this.maxHeight < getHeight()) {
                this.maxHeight = getHeight();
            }
            int i = this.maxHeight;
            return Math.max(i << 2, i);
        }
        return super.getExtraLayoutSpace(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IllegalArgumentException e) {
            C14994c.m68250e("LiveCommentLinearLayoutManager", "onLayoutChildrenException", e);
            m63826a(recycler);
            m63833sT();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m63826a(RecyclerView.Recycler recycler) {
        m63825a(this.f59260YL.getItemAnimator());
        this.f59260YL.stopScroll();
        this.f59260YL.stopNestedScroll();
        detachAndScrapAttachedViews(recycler);
        removeAndRecycleAllViews(recycler);
        if (this.f59260YL.getAdapter() != null) {
            this.f59260YL.scrollToPosition(r2.getAdapter().getItemCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m63825a(@Nullable RecyclerView.ItemAnimator itemAnimator) {
        if (itemAnimator != null) {
            int i = 0;
            while (i < 10 && itemAnimator.isRunning()) {
                i++;
                try {
                    itemAnimator.endAnimations();
                } catch (IllegalArgumentException e) {
                    C14994c.m68250e("LiveCommentLinearLayoutManager", "resetRecyclerState, clearCount: " + i, e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: sT */
    private void m63833sT() {
        this.f59260YL.postDelayed(new Runnable() { // from class: com.kwad.components.core.innerEc.live.widget.f.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C13741f.this.f59260YL.isComputingLayout()) {
                    return;
                }
                final RecyclerView.ItemAnimator itemAnimator = C13741f.this.f59260YL.getItemAnimator();
                C13741f c13741f = C13741f.this;
                C13741f.m63825a(itemAnimator);
                C13741f.this.f59260YL.setItemAnimator(null);
                C13741f.this.requestLayout();
                C13741f.this.f59260YL.postDelayed(new Runnable() { // from class: com.kwad.components.core.innerEc.live.widget.f.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13741f.this.f59260YL.setItemAnimator(itemAnimator);
                    }
                }, 48L);
            }
        }, 32L);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.f$b */
    public class b extends LinearSmoothScroller {

        /* JADX INFO: renamed from: YW */
        private final Interpolator f59273YW;

        public b(Context context) {
            super(context);
            this.f59273YW = new a(this, (byte) 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        @Nullable
        public final PointF computeScrollVectorForPosition(int i) {
            return C13741f.this.computeScrollVectorForPosition(i);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateTimeForScrolling(int i) {
            if (C13741f.this.f59264YP instanceof AbstractC13742g.a) {
                return ((AbstractC13742g.a) C13741f.this.f59264YP).m63851sU();
            }
            if (!(C13741f.this.f59264YP instanceof AbstractC13742g.d)) {
                if (!(C13741f.this.f59264YP instanceof AbstractC13742g.f)) {
                    if (C13741f.this.f59261YM) {
                        return m63844bf(i);
                    }
                    return m63842bd(i);
                }
                return m63845bg(i);
            }
            return m63843be(i);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0030 A[PHI: r0
  0x0030: PHI (r0v10 float) = (r0v7 float), (r0v8 float) binds: [B:14:0x002e, B:17:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: bd */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private int m63842bd(int i) {
            if (C13741f.this.f59264YP instanceof AbstractC13742g.e) {
                return super.calculateTimeForScrolling(i);
            }
            if (i == 0) {
                return 0;
            }
            if (i == 10000) {
                return 4000;
            }
            float fPx2dip = C14445a.px2dip(C13741f.this.mContext, i) / 26.0f;
            float f = 3.4f;
            if (fPx2dip < 3.4f) {
                fPx2dip = f;
            } else {
                f = 10.0f;
                if (fPx2dip > 10.0f) {
                }
            }
            return (int) (fPx2dip * 30.0f);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateTimeForDeceleration(int i) {
            if (C13741f.this.f59264YP instanceof AbstractC13742g.a) {
                return 0;
            }
            if (!(C13741f.this.f59264YP instanceof AbstractC13742g.d)) {
                if (!(C13741f.this.f59264YP instanceof AbstractC13742g.f)) {
                    if (C13741f.this.f59261YM) {
                        return m63844bf(i);
                    }
                    return super.calculateTimeForDeceleration(i);
                }
                return m63845bg(i);
            }
            return m63843be(i);
        }

        /* JADX INFO: renamed from: be */
        private int m63843be(int i) {
            AbstractC13742g abstractC13742g = C13741f.this.f59264YP;
            if (!m63847c(abstractC13742g)) {
                return m63846bh(i);
            }
            int iM63853bi = ((AbstractC13742g.d) abstractC13742g).m63853bi(i);
            return iM63853bi == 0 ? m63846bh(i) : iM63853bi;
        }

        /* JADX INFO: renamed from: bf */
        private int m63844bf(int i) {
            int iM63846bh;
            if (i != 0) {
                if (C13741f.this.f59264YP instanceof AbstractC13742g.b) {
                    iM63846bh = (i * 1000) / C14445a.m66635a(C13741f.this.mContext, 1000.0f);
                } else if (!(C13741f.this.f59264YP instanceof AbstractC13742g.e)) {
                    if (C13741f.this.f59264YP instanceof AbstractC13742g.c) {
                        iM63846bh = C13741f.this.f59262YN == 0 ? super.calculateTimeForScrolling(i) : (i * 1000) / C13741f.this.f59262YN;
                    } else {
                        iM63846bh = m63846bh(i);
                    }
                } else {
                    iM63846bh = C13741f.this.f59263YO == 0 ? super.calculateTimeForScrolling(i) : (i * 1000) / C13741f.this.f59263YO;
                }
                int iMax = Math.max(iM63846bh, 10);
                C14994c.m68254i("LiveCommentLinearLayoutManager", "updateComments, calculateTimeForScrollingForNewStrategydx" + i + "adjustTime" + iMax + "time" + iM63846bh);
                return iMax;
            }
            C14994c.m68254i("LiveCommentLinearLayoutManager", "updateComments, calculateTimeForScrollingForNewStrategy, dx == 0");
            return 0;
        }

        /* JADX INFO: renamed from: bg */
        private int m63845bg(int i) {
            if (i != 0) {
                int iM63855sW = C13741f.this.f59264YP instanceof AbstractC13742g.f ? ((AbstractC13742g.f) C13741f.this.f59264YP).m63855sW() : 0;
                int iM63846bh = iM63855sW == 0 ? m63846bh(i) : (i * 1000) / iM63855sW;
                int iMax = Math.max(iM63846bh, 10);
                C14994c.m68254i("LiveCommentLinearLayoutManager", "updateComments, calculateTimeForScrollingForNewStrategydx" + i + "adjustTime" + iMax + "time" + iM63846bh);
                return iMax;
            }
            C14994c.m68254i("LiveCommentLinearLayoutManager", "updateComments, calculateTimeForScrollingForOptimalStrategy, dx == 0");
            return 0;
        }

        /* JADX INFO: renamed from: c */
        private static boolean m63847c(AbstractC13742g abstractC13742g) {
            return abstractC13742g instanceof AbstractC13742g.d;
        }

        /* JADX INFO: renamed from: bh */
        private int m63846bh(int i) {
            return Math.max(super.calculateTimeForScrolling(i), 10);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            if (C13741f.this.f59264YP instanceof AbstractC13742g.e) {
                return 8.0f / displayMetrics.density;
            }
            return super.calculateSpeedPerPixel(displayMetrics);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            int iCalculateDxToMakeVisible = calculateDxToMakeVisible(view, getHorizontalSnapPreference());
            int iCalculateDyToMakeVisible = calculateDyToMakeVisible(view, getVerticalSnapPreference());
            if (C13741f.this.f59264YP instanceof AbstractC13742g.a) {
                int iM63851sU = ((AbstractC13742g.a) C13741f.this.f59264YP).m63851sU();
                if (iM63851sU <= 1) {
                    iM63851sU = 300;
                }
                action.update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, iM63851sU, new InterpolatorC13737b(0.42f, 0.0f, 0.58f, 1.0f));
                return;
            }
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
            if (iCalculateTimeForDeceleration > 0) {
                action.update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, iCalculateTimeForDeceleration, m63847c(C13741f.this.f59264YP) ? this.f59273YW : this.mDecelerateInterpolator);
            }
        }

        /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.f$b$a */
        public class a implements Interpolator {

            /* JADX INFO: renamed from: YX */
            private final Interpolator f59274YX;

            private a() {
                this.f59274YX = new DecelerateInterpolator();
            }

            public /* synthetic */ a(b bVar, byte b) {
                this();
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                AbstractC13742g abstractC13742g = C13741f.this.f59264YP;
                if (!(abstractC13742g instanceof AbstractC13742g.d)) {
                    return m63849f(f);
                }
                List<C13746k> listM63854sV = ((AbstractC13742g.d) abstractC13742g).m63854sV();
                if (!AbstractC13742g.m63850n(listM63854sV)) {
                    return m63849f(f);
                }
                try {
                    return m63848a(f, listM63854sV);
                } catch (Exception e) {
                    C14994c.m68254i("LiveCommentLinearLayoutManager", "calculateSegmentInterpolation error" + e);
                    return m63849f(f);
                }
            }

            /* JADX INFO: renamed from: f */
            private float m63849f(float f) {
                return ((LinearSmoothScroller) b.this).mDecelerateInterpolator.getInterpolation(f);
            }

            /* JADX INFO: renamed from: a */
            private float m63848a(float f, List<C13746k> list) {
                C13746k next;
                Iterator<C13746k> it = list.iterator();
                float fM63877tg = 0.0f;
                float fM63878th = 0.0f;
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (f - fM63877tg <= next.m63877tg()) {
                        break;
                    }
                    fM63877tg += next.m63877tg();
                    fM63878th += next.m63878th();
                }
                if (next == null) {
                    return f;
                }
                return fM63878th + (this.f59274YX.getInterpolation((f - fM63877tg) / next.m63877tg()) * next.m63878th());
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.f$a */
    public static class a {

        /* JADX INFO: renamed from: YM */
        private boolean f59269YM = true;

        /* JADX INFO: renamed from: YU */
        private int f59270YU = 250;

        /* JADX INFO: renamed from: YV */
        private int f59271YV = 200;

        public a(boolean z, int i, int i2) {
        }
    }
}
