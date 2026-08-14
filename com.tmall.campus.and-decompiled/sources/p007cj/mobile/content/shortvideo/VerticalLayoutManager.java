package p007cj.mobile.content.shortvideo;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class VerticalLayoutManager extends LinearLayoutManager implements RecyclerView.OnChildAttachStateChangeListener {
    public int mDrift;
    public OnViewPagerListener onViewPagerListener;
    public PagerSnapHelper pagerSnapHelper;
    public View viewTemp;

    public VerticalLayoutManager(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return super.canScrollVertically();
    }

    public OnViewPagerListener getOnViewPagerListener() {
        return this.onViewPagerListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        recyclerView.addOnChildAttachStateChangeListener(this);
        this.pagerSnapHelper.attachToRecyclerView(recyclerView);
        super.onAttachedToWindow(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewAttachedToWindow(@NonNull View view) {
        int i = this.mDrift;
        if (i > 0) {
            if (this.onViewPagerListener == null || Math.abs(i) != view.getHeight()) {
                return;
            }
            this.onViewPagerListener.onPageSelected(false, view);
            return;
        }
        if (this.onViewPagerListener == null || Math.abs(i) != view.getHeight()) {
            return;
        }
        this.onViewPagerListener.onPageSelected(true, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewDetachedFromWindow(@NonNull View view) {
        OnViewPagerListener onViewPagerListener;
        int i = this.mDrift;
        if (i > 0) {
            OnViewPagerListener onViewPagerListener2 = this.onViewPagerListener;
            if (onViewPagerListener2 != null) {
                onViewPagerListener2.onPageRelease(true, view);
                return;
            }
            return;
        }
        if (i >= 0 || (onViewPagerListener = this.onViewPagerListener) == null) {
            return;
        }
        onViewPagerListener.onPageRelease(false, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            View viewFindSnapView = this.pagerSnapHelper.findSnapView(this);
            OnViewPagerListener onViewPagerListener = this.onViewPagerListener;
            if (onViewPagerListener != null) {
                onViewPagerListener.onPageSelected(false, viewFindSnapView);
            }
        }
        super.onScrollStateChanged(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.mDrift = i;
        return super.scrollVerticallyBy(i, recycler, state);
    }

    public void setOnViewPagerListener(OnViewPagerListener onViewPagerListener) {
        this.onViewPagerListener = onViewPagerListener;
    }

    public VerticalLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        this.pagerSnapHelper = new PagerSnapHelper();
    }
}
