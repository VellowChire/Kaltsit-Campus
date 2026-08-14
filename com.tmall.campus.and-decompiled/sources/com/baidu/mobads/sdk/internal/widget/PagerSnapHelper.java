package com.baidu.mobads.sdk.internal.widget;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.baidu.mobads.sdk.internal.C5715av;

/* JADX INFO: loaded from: classes2.dex */
public class PagerSnapHelper extends SnapHelper {

    /* JADX INFO: renamed from: a */
    private static final int f21715a = 100;

    /* JADX INFO: renamed from: b */
    private static final float f21716b = 100.0f;

    /* JADX INFO: renamed from: g */
    private static final boolean f21717g = C5715av.m18060a((Class<?>) OrientationHelper.class, "getLayoutManager", (Class<?>[]) new Class[0]);

    /* JADX INFO: renamed from: c */
    @Nullable
    private OrientationHelper f21718c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private RecyclerView.LayoutManager f21719d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private OrientationHelper f21720e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private RecyclerView.LayoutManager f21721f;

    /* JADX INFO: renamed from: h */
    private RecyclerView f21722h;

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        super.attachToRecyclerView(recyclerView);
        if (this.f21722h == recyclerView) {
            return;
        }
        this.f21722h = recyclerView;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @NonNull
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = m18640a(layoutManager, view, m18648d(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = m18640a(layoutManager, view, m18647c(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return m18641a(layoutManager, m18647c(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return m18641a(layoutManager, m18648d(layoutManager));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        OrientationHelper orientationHelperM18646b;
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0 || (orientationHelperM18646b = m18646b(layoutManager)) == null) {
            return -1;
        }
        int childCount = layoutManager.getChildCount();
        View view = null;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = layoutManager.getChildAt(i5);
            if (childAt != null) {
                int iM18640a = m18640a(layoutManager, childAt, orientationHelperM18646b);
                if (iM18640a <= 0 && iM18640a > i4) {
                    view2 = childAt;
                    i4 = iM18640a;
                }
                if (iM18640a >= 0 && iM18640a < i3) {
                    view = childAt;
                    i3 = iM18640a;
                }
            }
        }
        boolean zM18645a = m18645a(layoutManager, i, i2);
        if (zM18645a && view != null) {
            return layoutManager.getPosition(view);
        }
        if (!zM18645a && view2 != null) {
            return layoutManager.getPosition(view2);
        }
        if (zM18645a) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = layoutManager.getPosition(view) + (m18644a(layoutManager) == zM18645a ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }

    /* JADX INFO: renamed from: a */
    private boolean m18645a(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        return layoutManager.canScrollHorizontally() ? i > 0 : i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private boolean m18644a(RecyclerView.LayoutManager layoutManager) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public LinearSmoothScroller createSnapScroller(RecyclerView.LayoutManager layoutManager) {
        RecyclerView recyclerView;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (recyclerView = this.f21722h) == null) {
            return null;
        }
        return new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.baidu.mobads.sdk.internal.widget.PagerSnapHelper.1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                if (PagerSnapHelper.this.f21722h == null || PagerSnapHelper.this.f21722h.getLayoutManager() == null) {
                    return;
                }
                PagerSnapHelper pagerSnapHelper = PagerSnapHelper.this;
                int[] iArrCalculateDistanceToFinalSnap = pagerSnapHelper.calculateDistanceToFinalSnap(pagerSnapHelper.f21722h.getLayoutManager(), view);
                int i = iArrCalculateDistanceToFinalSnap[0];
                int i2 = iArrCalculateDistanceToFinalSnap[1];
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                if (iCalculateTimeForDeceleration > 0) {
                    action.update(i, i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                }
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public void onStop() {
                RecyclerView.LayoutManager layoutManager2;
                super.onStop();
                if (!PagerSnapHelper.f21717g || PagerSnapHelper.this.f21722h == null || PagerSnapHelper.this.f21722h.getScrollState() == 0 || (layoutManager2 = PagerSnapHelper.this.f21722h.getLayoutManager()) == null || layoutManager2.getChildCount() > 1) {
                    return;
                }
                PagerSnapHelper.this.f21722h.stopScroll();
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public int calculateTimeForScrolling(int i) {
                return Math.min(100, super.calculateTimeForScrolling(i));
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private int m18640a(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view, OrientationHelper orientationHelper) {
        return (orientationHelper.getDecoratedStart(view) + (orientationHelper.getDecoratedMeasurement(view) / 2)) - (orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private View m18641a(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int startAfterPadding = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int iAbs = Math.abs((orientationHelper.getDecoratedStart(childAt) + (orientationHelper.getDecoratedMeasurement(childAt) / 2)) - startAfterPadding);
            if (iAbs < i) {
                view = childAt;
                i = iAbs;
            }
        }
        return view;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private OrientationHelper m18646b(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return m18647c(layoutManager);
        }
        if (layoutManager.canScrollHorizontally()) {
            return m18648d(layoutManager);
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    private OrientationHelper m18647c(@NonNull RecyclerView.LayoutManager layoutManager) {
        if (this.f21718c == null || this.f21719d != layoutManager) {
            this.f21719d = layoutManager;
            this.f21718c = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.f21718c;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    private OrientationHelper m18648d(@NonNull RecyclerView.LayoutManager layoutManager) {
        if (this.f21720e == null || this.f21721f != layoutManager) {
            this.f21721f = layoutManager;
            this.f21720e = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.f21720e;
    }
}
