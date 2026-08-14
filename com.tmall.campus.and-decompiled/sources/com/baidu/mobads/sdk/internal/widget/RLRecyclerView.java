package com.baidu.mobads.sdk.internal.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes2.dex */
public class RLRecyclerView extends SwipeRefreshLayout {

    /* JADX INFO: renamed from: a */
    private RecyclerView f21724a;

    /* JADX INFO: renamed from: b */
    private int[] f21725b;

    /* JADX INFO: renamed from: c */
    private int[] f21726c;

    /* JADX INFO: renamed from: d */
    private int[] f21727d;

    public RLRecyclerView(Context context) {
        super(context);
        this.f21726c = new int[2];
        this.f21727d = new int[2];
        m18650a(context);
    }

    public RLRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21726c = new int[2];
        this.f21727d = new int[2];
        m18650a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m18650a(Context context) {
        this.f21724a = new RecyclerView(context);
        addView(this.f21724a, new ViewGroup.LayoutParams(-1, -1));
    }

    public void setLayoutManager(int i, int i2, int i3) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            if (1 == i) {
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            } else if (2 == i) {
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), i2));
            } else if (3 == i) {
                recyclerView.setLayoutManager(new StaggeredGridLayoutManager(i2, i3));
            }
        }
    }

    public int[] findVisibleItemPositions() {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView == null) {
            return null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            this.f21727d[0] = gridLayoutManager.findFirstVisibleItemPosition();
            this.f21727d[1] = gridLayoutManager.findLastVisibleItemPosition();
            return this.f21727d;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            this.f21727d[0] = linearLayoutManager.findFirstVisibleItemPosition();
            this.f21727d[1] = linearLayoutManager.findLastVisibleItemPosition();
            return this.f21727d;
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return null;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        if (this.f21725b == null) {
            this.f21725b = new int[staggeredGridLayoutManager.getSpanCount()];
        }
        staggeredGridLayoutManager.findFirstVisibleItemPositions(this.f21725b);
        this.f21727d[0] = m18649a(this.f21725b);
        staggeredGridLayoutManager.findLastVisibleItemPositions(this.f21725b);
        this.f21727d[1] = m18651b(this.f21725b);
        return this.f21727d;
    }

    public View getRvChildAt(int i) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            return recyclerView.getChildAt(i);
        }
        return null;
    }

    public int getRvChildCount() {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            return recyclerView.getChildCount();
        }
        return 0;
    }

    public int indexOfRvChild(View view) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            return recyclerView.indexOfChild(view);
        }
        return -1;
    }

    public int getChildAdapterPosition(View view) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            return recyclerView.getChildAdapterPosition(view);
        }
        return -1;
    }

    public int[] getLayoutManagerCounts() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return null;
        }
        this.f21726c[0] = layoutManager.getItemCount();
        this.f21726c[1] = layoutManager.getChildCount();
        return this.f21726c;
    }

    public void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(onScrollListener);
        }
    }

    public void setRecyclerViewPadding(int i, int i2, int i3, int i4) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            recyclerView.setPadding(i, i2, i3, i4);
        }
    }

    public void scrollToPosition(int i) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(i);
        }
    }

    public void setItemDecoration(int i, int i2, int i3, int i4) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new NormalItemDecoration(i, i2, i3, i4));
        }
    }

    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        RecyclerView recyclerView = this.f21724a;
        if (recyclerView != null) {
            recyclerView.setAdapter(adapter);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m18649a(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return -1;
        }
        int i = iArr[0];
        for (int i2 : iArr) {
            if (i2 < i) {
                i = i2;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    private int m18651b(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return -1;
        }
        int i = iArr[0];
        for (int i2 : iArr) {
            if (i2 > i) {
                i = i2;
            }
        }
        return i;
    }

    public static class NormalItemDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a */
        private final int f21728a;

        /* JADX INFO: renamed from: b */
        private final int f21729b;

        /* JADX INFO: renamed from: c */
        private final int f21730c;

        /* JADX INFO: renamed from: d */
        private final int f21731d;

        public NormalItemDecoration(int i, int i2, int i3, int i4) {
            this.f21728a = i;
            this.f21729b = i2;
            this.f21730c = i3;
            this.f21731d = i4;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            rect.left = this.f21728a;
            rect.top = this.f21729b;
            rect.right = this.f21730c;
            rect.bottom = this.f21731d;
        }
    }
}
