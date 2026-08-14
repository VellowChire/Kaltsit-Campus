package com.taobao.android.dinamicx.widget.recycler;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class StickyItemDecoration extends RecyclerView.ItemDecoration {
    private static final String TAG = "StickyItemDecoration";
    private boolean disableRecycle;
    private IStickyAdapter mSectionAdapter;
    private StickyLayout mSectionLayout;
    private SparseArray<List<RecyclerView.ViewHolder>> mSectionScrapArray = new SparseArray<>();
    private SparseArray<RecyclerView.ViewHolder> mWfSectionArray = new SparseArray<>();
    private Set<Integer> mDrawnSections = new HashSet();
    private List<String> mOnStickyStatusPos = new ArrayList();
    private SparseArray<RecyclerView.ViewHolder> mSparseArray = new SparseArray<>();

    public StickyItemDecoration(boolean z) {
        this.disableRecycle = false;
        this.disableRecycle = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSectionAdapter(RecyclerView.Adapter adapter) {
        if (adapter instanceof IStickyAdapter) {
            this.mSectionAdapter = (IStickyAdapter) adapter;
        }
    }

    public void setSectionLayout(StickyLayout stickyLayout) {
        this.mSectionLayout = stickyLayout;
    }

    public RecyclerView.ViewHolder getSectionHolder(RecyclerView recyclerView, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        int stickyPosition = this.mSectionAdapter.getStickyPosition(i);
        RecyclerView.ViewHolder sectionHolder = this.disableRecycle ? this.mSparseArray.get(stickyPosition) : getSectionHolder(stickyPosition);
        List<Integer> stickChangedList = this.mSectionAdapter.getStickChangedList();
        int iIndexOf = stickChangedList != null ? stickChangedList.indexOf(Integer.valueOf(stickyPosition)) : -1;
        RecyclerView.ViewHolder viewHolderRemove = null;
        if (sectionHolder != null && iIndexOf >= 0) {
            scrapSectionHolder(stickyPosition, sectionHolder);
            sectionHolder = null;
        }
        if (sectionHolder == null) {
            List<RecyclerView.ViewHolder> list = this.mSectionScrapArray.get(this.mSectionAdapter.getItemViewType(stickyPosition));
            if (list != null && list.size() > 0) {
                viewHolderRemove = list.remove(0);
            }
            if (viewHolderRemove == null) {
                IStickyAdapter iStickyAdapter = this.mSectionAdapter;
                sectionHolder = iStickyAdapter.onCreateViewHolder(recyclerView, iStickyAdapter.getItemViewType(stickyPosition));
            } else {
                sectionHolder = viewHolderRemove;
            }
            View view = sectionHolder.itemView;
            view.setTag(C19660R.id.dx_recycler_sticky_holder, sectionHolder);
            view.setTag(C19660R.id.dx_recycler_sticky_key, Integer.valueOf(stickyPosition));
            this.mSectionAdapter.onBindStickyHolder(sectionHolder, stickyPosition);
            if (iIndexOf >= 0) {
                stickChangedList.remove(iIndexOf);
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i3 = marginLayoutParams.leftMargin;
                i4 = marginLayoutParams.topMargin;
                i5 = marginLayoutParams.rightMargin;
                i2 = marginLayoutParams.bottomMargin;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((((recyclerView.getMeasuredWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight()) - i3) - i5, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(i3, i4, view.getMeasuredWidth() + i5, view.getMeasuredHeight() + i2);
            saveSectionView(stickyPosition, sectionHolder);
        }
        if (z && sectionHolder.itemView.getParent() == null && this.mSectionLayout != null) {
            this.mSectionLayout.addView(sectionHolder.itemView, sectionHolder.itemView.getLayoutParams());
        }
        if (this.disableRecycle) {
            this.mSparseArray.put(stickyPosition, sectionHolder);
        }
        return sectionHolder;
    }

    private RecyclerView.ViewHolder getSectionHolder(int i) {
        return this.mWfSectionArray.get(i);
    }

    private void saveSectionView(int i, RecyclerView.ViewHolder viewHolder) {
        this.mWfSectionArray.put(i, viewHolder);
    }

    private boolean isSticky(int i) {
        IStickyAdapter iStickyAdapter = this.mSectionAdapter;
        return iStickyAdapter != null && iStickyAdapter.isSticky(i);
    }

    private int getStickyOffset(int i) {
        IStickyAdapter iStickyAdapter = this.mSectionAdapter;
        if (iStickyAdapter == null) {
            return 0;
        }
        return iStickyAdapter.getStickyOffset(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        rect.set(0, 0, 0, 0);
        if (recyclerView.getAdapter() == null || this.mSectionAdapter == null) {
            return;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        updateSections(recyclerView, childAdapterPosition);
        if (isSticky(childAdapterPosition)) {
            RecyclerView.ViewHolder sectionHolder = getSectionHolder(recyclerView, childAdapterPosition, true);
            ViewGroup.LayoutParams layoutParams = sectionHolder.itemView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i4 = marginLayoutParams.leftMargin;
                i2 = marginLayoutParams.topMargin;
                i3 = marginLayoutParams.rightMargin;
                i = marginLayoutParams.bottomMargin;
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            rect.set(i4, sectionHolder.itemView.getMeasuredHeight() - i2, i3, i);
        }
    }

    private void updateSections(RecyclerView recyclerView, int i) {
        IStickyAdapter iStickyAdapter;
        if (!DXConfigCenter.fixStickyViewHolderScrapBug() || (iStickyAdapter = this.mSectionAdapter) == null || i >= iStickyAdapter.getFirstStickyPosition()) {
            if (this.disableRecycle) {
                this.mSparseArray.clear();
            } else {
                this.mDrawnSections.clear();
                int childCount = recyclerView.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i2));
                    if (isSticky(childAdapterPosition) || (i2 == 0 && this.mSectionAdapter.hasPreSticky(childAdapterPosition))) {
                        this.mDrawnSections.add(Integer.valueOf(this.mSectionAdapter.getStickyPosition(childAdapterPosition)));
                    }
                }
            }
            scrapUnusedSection();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
        if (this.mSectionAdapter == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof BaseStickyAdapter) {
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                if (isSticky(childAdapterPosition) || (i == 0 && this.mSectionAdapter.hasPreSticky(childAdapterPosition))) {
                    drawSection(canvas, recyclerView, childAt, adapter, childAdapterPosition, i);
                }
            }
        }
    }

    private void scrapUnusedSection() {
        ArrayList arrayList = new ArrayList(0);
        for (int i = 0; i < this.mSectionLayout.getChildCount(); i++) {
            View childAt = this.mSectionLayout.getChildAt(i);
            int stickyPosition = this.mSectionAdapter.getStickyPosition(((Integer) childAt.getTag(C19660R.id.dx_recycler_sticky_key)).intValue());
            if (!this.mDrawnSections.contains(Integer.valueOf(stickyPosition))) {
                scrapSectionHolder(stickyPosition, (RecyclerView.ViewHolder) childAt.getTag(C19660R.id.dx_recycler_sticky_holder));
                arrayList.add(childAt);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.mSectionLayout.removeView((View) it.next());
        }
    }

    private void drawSection(Canvas canvas, RecyclerView recyclerView, View view, RecyclerView.Adapter adapter, int i, int i2) {
        View view2 = getSectionHolder(recyclerView, i, true).itemView;
        canvas.save();
        Rect rect = new Rect();
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().calculateItemDecorationsForChild(view, rect);
        }
        int paddingLeft = recyclerView.getPaddingLeft();
        if (!DXConfigCenter.fixStickyBug() || isSticky(i)) {
            int i3 = rect.left;
            paddingLeft += i3;
        }
        int i4 = paddingLeft;
        int stickyOffset = getStickyOffset(i);
        int sectionTop = getSectionTop(recyclerView, adapter.getItemCount(), view, view2, i, i2, stickyOffset);
        int measuredHeight = view2.getMeasuredHeight() + sectionTop;
        if (measuredHeight <= 0 || sectionTop >= recyclerView.getMeasuredHeight()) {
            return;
        }
        int stickyPosition = this.mSectionAdapter.getStickyPosition(i);
        if (isSticky(stickyPosition)) {
            String strValueOf = String.valueOf(stickyPosition);
            if (sectionTop == stickyOffset) {
                if (!this.mOnStickyStatusPos.contains(strValueOf)) {
                    this.mOnStickyStatusPos.add(strValueOf);
                    this.mSectionAdapter.onStickyChange(stickyPosition, true);
                }
            } else if (sectionTop > DXConfigCenter.getRecyclerLayoutStickyOffset() + stickyOffset && this.mOnStickyStatusPos.contains(strValueOf)) {
                this.mOnStickyStatusPos.remove(strValueOf);
                this.mSectionAdapter.onStickyChange(stickyPosition, false);
            }
        }
        canvas.translate(i4, sectionTop);
        view2.draw(canvas);
        canvas.restore();
        view2.layout(i4, sectionTop, view2.getMeasuredWidth() + i4, measuredHeight);
    }

    private void scrapSectionHolder(int i, RecyclerView.ViewHolder viewHolder) {
        this.mWfSectionArray.remove(i);
        if (viewHolder == null) {
            return;
        }
        int itemViewType = this.mSectionAdapter.getItemViewType(i);
        List<RecyclerView.ViewHolder> linkedList = this.mSectionScrapArray.get(itemViewType);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.mSectionScrapArray.put(itemViewType, linkedList);
        }
        linkedList.add(viewHolder);
    }

    private int getSectionTop(RecyclerView recyclerView, int i, View view, View view2, int i2, int i3, int i4) {
        int height = view2.getHeight();
        int y = ((int) view.getY()) - height;
        if (i3 == 0) {
            int childCount = recyclerView.getChildCount();
            int stickyPosition = this.mSectionAdapter.getStickyPosition(i2);
            int i5 = 1;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                int childAdapterPosition = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i5));
                if (childAdapterPosition == -1 || !this.mSectionAdapter.hasPreSticky(childAdapterPosition) || stickyPosition == this.mSectionAdapter.getStickyPosition(childAdapterPosition)) {
                    i5++;
                } else {
                    int y2 = ((int) recyclerView.getChildAt(i5).getY()) - (height + getSectionHolder(recyclerView, childAdapterPosition, false).itemView.getHeight());
                    if (y2 < 0) {
                        return y2;
                    }
                }
            }
            y = Math.max(i4, y);
        }
        return Math.max(i4, y);
    }

    public void clearStickyStatus() {
        this.mOnStickyStatusPos.clear();
    }

    private String toStr() {
        return "  mSectionScrapArray " + this.mSectionScrapArray.size() + " key " + this.mSectionScrapArray.keyAt(0) + " mWfSectionArray " + this.mWfSectionArray.size() + " key " + this.mWfSectionArray.keyAt(0) + "_" + this.mWfSectionArray.keyAt(1) + "  mDrawnSections " + this.mDrawnSections.size() + " key " + this.mDrawnSections.toArray()[0];
    }
}
