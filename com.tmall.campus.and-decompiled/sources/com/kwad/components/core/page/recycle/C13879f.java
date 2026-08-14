package com.kwad.components.core.page.recycle;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.utils.C15571az;

/* JADX INFO: renamed from: com.kwad.components.core.page.recycle.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13879f {
    final RecyclerView afs;
    final RecyclerView.LayoutManager aft;

    private C13879f(RecyclerView recyclerView) {
        this.afs = recyclerView;
        this.aft = recyclerView.getLayoutManager();
    }

    /* JADX INFO: renamed from: b */
    public static C13879f m64335b(RecyclerView recyclerView) {
        C15571az.checkNotNull(recyclerView);
        return new C13879f(recyclerView);
    }

    public final int findFirstVisibleItemPosition() {
        View viewM64334a = m64334a(0, this.aft.getChildCount(), false, true);
        if (viewM64334a == null) {
            return -1;
        }
        return this.afs.getChildAdapterPosition(viewM64334a);
    }

    public final int findLastVisibleItemPosition() {
        View viewM64334a = m64334a(this.aft.getChildCount() - 1, -1, false, true);
        if (viewM64334a == null) {
            return -1;
        }
        return this.afs.getChildAdapterPosition(viewM64334a);
    }

    /* JADX INFO: renamed from: a */
    private View m64334a(int i, int i2, boolean z, boolean z2) {
        OrientationHelper orientationHelperCreateHorizontalHelper;
        if (this.aft.canScrollVertically()) {
            orientationHelperCreateHorizontalHelper = OrientationHelper.createVerticalHelper(this.aft);
        } else {
            orientationHelperCreateHorizontalHelper = OrientationHelper.createHorizontalHelper(this.aft);
        }
        int startAfterPadding = orientationHelperCreateHorizontalHelper.getStartAfterPadding();
        int endAfterPadding = orientationHelperCreateHorizontalHelper.getEndAfterPadding();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = this.aft.getChildAt(i);
            int decoratedStart = orientationHelperCreateHorizontalHelper.getDecoratedStart(childAt);
            int decoratedEnd = orientationHelperCreateHorizontalHelper.getDecoratedEnd(childAt);
            if (decoratedStart < endAfterPadding && decoratedEnd > startAfterPadding) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }
}
