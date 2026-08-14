package com.taobao.android.dinamicx.widget.recycler.expose;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeStayCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeViewVisibleCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ExposeChildAttachListener implements RecyclerView.OnChildAttachStateChangeListener {
    private final long delay;
    private final HashMap<Integer, Long> mCacheViewSet = new HashMap<>();

    /* JADX INFO: renamed from: rv */
    private final RecyclerView f71239rv;
    private final IExposeStayCallback stayListener;
    private final IExposeViewVisibleCallback visibleCallback;

    public void clearCache() {
    }

    public ExposeChildAttachListener(RecyclerView recyclerView, IExposeStayCallback iExposeStayCallback, IExposeViewVisibleCallback iExposeViewVisibleCallback, long j) {
        this.f71239rv = recyclerView;
        this.stayListener = iExposeStayCallback;
        this.visibleCallback = iExposeViewVisibleCallback;
        this.delay = j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewAttachedToWindow(View view) {
        RecyclerView recyclerView;
        int childAdapterPosition;
        if (view == null || (recyclerView = this.f71239rv) == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(view)) < 0) {
            return;
        }
        addCacheView(childAdapterPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewDetachedFromWindow(View view) {
        int childAdapterPosition;
        if (!(view == null && this.f71239rv == null) && (childAdapterPosition = this.f71239rv.getChildAdapterPosition(view)) >= 0) {
            try {
                exposeStayTime(childAdapterPosition);
            } catch (Throwable th) {
                ExposeUtils.loge(DXExceptionUtil.getStackTrace(th));
            }
        }
    }

    private void exposeStayTime(int i) {
        if (this.stayListener != null) {
            exposeStay(i, this.f71239rv);
        }
        this.mCacheViewSet.remove(Integer.valueOf(i));
    }

    private void exposeStay(int i, RecyclerView recyclerView) {
        if (recyclerView == null || recyclerView.getLayoutManager() == null || this.stayListener == null || recyclerView.getLayoutManager().findViewByPosition(i) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = this.mCacheViewSet.get(Integer.valueOf(i)).longValue();
        if (jLongValue <= 0 || jLongValue >= jCurrentTimeMillis) {
            return;
        }
        long j = jCurrentTimeMillis - jLongValue;
        this.mCacheViewSet.put(Integer.valueOf(i), 0L);
        if (j >= this.delay) {
            this.stayListener.exposeStay(i, j);
        }
    }

    private void addCacheView(int i) {
        if (this.mCacheViewSet.get(Integer.valueOf(i)) == null || this.mCacheViewSet.get(Integer.valueOf(i)).longValue() <= 0) {
            this.mCacheViewSet.put(Integer.valueOf(i), 0L);
        }
    }

    public void forceExposeStay() {
        try {
            RecyclerView recyclerView = this.f71239rv;
            if (recyclerView != null && recyclerView.getLayoutManager() != null && this.stayListener != null) {
                for (Map.Entry<Integer, Long> entry : this.mCacheViewSet.entrySet()) {
                    if (ExposeUtils.calculateViewRectVisiblePercent(this.f71239rv.getLayoutManager().findViewByPosition(entry.getKey().intValue()), this.visibleCallback.visiblePercent())) {
                        exposeStay(entry.getKey().intValue(), this.f71239rv);
                    }
                }
            }
        } catch (Throwable th) {
            ExposeUtils.loge(DXExceptionUtil.getStackTrace(th));
        }
    }

    public void addExposeStayTag() {
        try {
            RecyclerView recyclerView = this.f71239rv;
            if (recyclerView != null && recyclerView.getLayoutManager() != null && this.stayListener != null) {
                for (Integer num : new ArrayList(this.mCacheViewSet.keySet())) {
                    int iIntValue = num.intValue();
                    View viewFindViewByPosition = this.f71239rv.getLayoutManager().findViewByPosition(iIntValue);
                    if (viewFindViewByPosition != null) {
                        long jLongValue = this.mCacheViewSet.get(num).longValue();
                        if (jLongValue == 0 && ExposeUtils.calculateViewRectVisiblePercent(viewFindViewByPosition, this.visibleCallback.visiblePercent())) {
                            this.mCacheViewSet.put(num, Long.valueOf(System.currentTimeMillis()));
                        } else if (jLongValue > 0 && ExposeUtils.calculateViewRectVisibleLessThanPercent(viewFindViewByPosition, 0.1f)) {
                            exposeStay(iIntValue, this.f71239rv);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ExposeUtils.loge(DXExceptionUtil.getStackTrace(th));
        }
    }

    public void resumeExposeStay() {
        addExposeStayTag();
    }
}
