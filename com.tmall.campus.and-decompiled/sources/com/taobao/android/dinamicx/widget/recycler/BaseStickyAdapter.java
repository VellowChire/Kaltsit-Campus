package com.taobao.android.dinamicx.widget.recycler;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.widget.recycler.view.DXRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseStickyAdapter extends RecyclerView.Adapter implements IStickyAdapter {
    private static final int DEFAULT_STICKY_POSITION = -1;
    private boolean isStreamRender;
    private int maxStreamRenderCount;
    private StreamRender streamRender;
    private int firstStickyPosition = -1;
    private List<Integer> stickyPositionList = new ArrayList();
    private List<Integer> stickChangedList = new ArrayList();

    public abstract void onBindViewHolderForUnSticky(RecyclerView.ViewHolder viewHolder, int i);

    public BaseStickyAdapter() {
        setUpStickyPosition();
    }

    public void setUp() {
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: com.taobao.android.dinamicx.widget.recycler.BaseStickyAdapter.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                BaseStickyAdapter.this.setUpStickyPosition();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
                BaseStickyAdapter.this.setUpStickyPosition();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
                BaseStickyAdapter.this.setUpStickyPosition();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
                BaseStickyAdapter.this.setUpStickyPosition();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
                BaseStickyAdapter.this.setUpStickyPosition();
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (!this.isStreamRender) {
            loadItem(i, viewHolder);
        } else {
            this.streamRender.loadItemByFrame(viewHolder, i);
        }
    }

    public void loadItem(int i, RecyclerView.ViewHolder viewHolder) {
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.beginSection("bindData position=" + i);
        }
        if (isSticky(i)) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            viewHolder.itemView.requestLayout();
            this.stickChangedList.add(Integer.valueOf(i));
        } else {
            onBindViewHolderForUnSticky(viewHolder, i);
        }
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.endSection();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IStickyAdapter
    public List<Integer> getStickChangedList() {
        return this.stickChangedList;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IStickyAdapter
    public int getStickyPosition(int i) {
        List<Integer> list = this.stickyPositionList;
        if (list == null || i < 0 || i >= list.size()) {
            return -1;
        }
        return this.stickyPositionList.get(i).intValue();
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IStickyAdapter
    public int getFirstStickyPosition() {
        return this.firstStickyPosition;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IStickyAdapter
    public boolean hasPreSticky(int i) {
        return getStickyPosition(i) >= 0;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IStickyAdapter
    public void onBindStickyHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i < 0 || i >= getItemCount()) {
            return;
        }
        onBindViewHolderForUnSticky(viewHolder, i);
    }

    public void setUpStickyPosition() {
        this.stickyPositionList.clear();
        this.firstStickyPosition = -1;
        int itemCount = getItemCount();
        int i = -1;
        for (int i2 = 0; i2 < itemCount; i2++) {
            if (isSticky(i2)) {
                if (this.firstStickyPosition == -1) {
                    this.firstStickyPosition = i2;
                }
                i = i2;
            }
            this.stickyPositionList.add(Integer.valueOf(i));
        }
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        if ((recyclerView instanceof DXRecyclerView) && this.isStreamRender) {
            StreamRender streamRender = this.streamRender;
            if (streamRender != null) {
                streamRender.reset(this.maxStreamRenderCount);
            } else {
                this.streamRender = new StreamRender((DXRecyclerView) recyclerView, this, this.maxStreamRenderCount);
            }
        }
    }

    public void setStreamRender(boolean z) {
        this.isStreamRender = z;
    }

    public void setMaxStreamCount(int i) {
        this.maxStreamRenderCount = i;
    }
}
