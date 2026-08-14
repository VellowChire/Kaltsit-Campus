package com.taobao.android.dinamicx.widget.recycler.expose;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.videoc.adapter.DXRecyclerViewExposeCallback;
import com.taobao.android.dinamicx.videoc.expose.RecyclerViewExposureEngine;
import com.taobao.android.dinamicx.videoc.expose.core.IExposure;
import com.taobao.android.dinamicx.videoc.expose.core.IExposureEngine;
import com.taobao.android.dinamicx.videoc.expose.core.listener.ExposureLifecycle;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeDistinctCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeViewVisibleCallback;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class DXRecyclerExposeAdapter extends DXRecyclerViewExposeCallback implements ExposureLifecycle<Integer, WeakReference<View>> {
    private final IExposureEngine<Integer, WeakReference<View>> exposeEngine;
    private final HashSet<String> mDistinctSet;
    private final ExposeHelperBuilder mExposeHelperBuilder;
    private final HashSet<String> mRepeatExposeSet;
    private final RecyclerView mRv;

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnAfterCancelDataExposeListener
    public void onAfterCancelDataExpose(Integer num, WeakReference<View> weakReference, String str) {
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnValidateExposeDataListener
    public /* bridge */ /* synthetic */ boolean onValidateExposeData(Object obj, Object obj2, String str, Map map) {
        return onValidateExposeData((Integer) obj, (WeakReference<View>) obj2, str, (Map<Integer, WeakReference<View>>) map);
    }

    public DXRecyclerExposeAdapter(RecyclerView recyclerView, ExposeHelperBuilder exposeHelperBuilder) {
        super(null, "dinamicx");
        this.mDistinctSet = new HashSet<>();
        this.mRepeatExposeSet = new HashSet<>();
        this.mExposeHelperBuilder = exposeHelperBuilder;
        this.mRv = recyclerView;
        this.exposeEngine = new RecyclerViewExposureEngine.Builder(recyclerView, this).withExposure(this, exposeHelperBuilder.getDelay(), "recyclerLayoutExpose" + recyclerView.hashCode()).build();
    }

    @Override // com.taobao.android.dinamicx.videoc.adapter.DXRecyclerViewExposeCallback, com.taobao.android.dinamicx.videoc.expose.impl.RecyclerViewZone.OnRecyclerViewExposeCallback
    public void onScrollExpose(IExposure<Integer, WeakReference<View>> iExposure, String str, RecyclerView recyclerView, int i, int i2) {
        exposeCache();
    }

    @Override // com.taobao.android.dinamicx.videoc.adapter.DXRecyclerViewExposeCallback, com.taobao.android.dinamicx.videoc.expose.impl.RecyclerViewZone.OnRecyclerViewExposeCallback
    public void onChildDetachExpose(IExposure<Integer, WeakReference<View>> iExposure, String str, RecyclerView recyclerView, View view) {
        super.onChildDetachExpose(iExposure, str, recyclerView, view);
        if (this.mExposeHelperBuilder.getRepeatExposeCallback() != null) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            this.mRepeatExposeSet.remove(childAdapterPosition + "");
            this.mExposeHelperBuilder.getRepeatExposeCallback().repeatRemoved(childAdapterPosition);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnBeforeDataExposeListener
    public boolean onBeforeExposeData(Integer num, WeakReference<View> weakReference, String str) {
        ExposeHelperBuilder exposeHelperBuilder = this.mExposeHelperBuilder;
        if (exposeHelperBuilder == null || exposeHelperBuilder.getFilterCallback() == null) {
            return false;
        }
        return this.mExposeHelperBuilder.getFilterCallback().filter(num.intValue());
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnDataExposeListener
    public void onDataExpose(Integer num, WeakReference<View> weakReference, String str) {
        if (this.mExposeHelperBuilder != null) {
            if (DXConfigCenter.isNeedOptExposeLogic()) {
                String strDistinct = this.mExposeHelperBuilder.getDistinctCallback().distinct(num.intValue());
                if (!this.mDistinctSet.contains(strDistinct)) {
                    if (this.mExposeHelperBuilder.getExposeCallback() != null) {
                        this.mExposeHelperBuilder.getExposeCallback().expose(num.intValue());
                    }
                    this.mDistinctSet.add(strDistinct);
                    this.mRepeatExposeSet.add(strDistinct);
                    return;
                }
                if (this.mRepeatExposeSet.contains(strDistinct)) {
                    return;
                }
                if (this.mExposeHelperBuilder.getRepeatExposeCallback() != null) {
                    this.mExposeHelperBuilder.getRepeatExposeCallback().repeatExpose(num.intValue());
                }
                this.mRepeatExposeSet.add(strDistinct);
                return;
            }
            if (this.mExposeHelperBuilder.getExposeCallback() != null) {
                this.mExposeHelperBuilder.getExposeCallback().expose(num.intValue());
            }
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnDataExposeListener
    public void onBatchDataExpose(@NonNull List<Pair<Integer, WeakReference<View>>> list, String str) {
        for (Pair<Integer, WeakReference<View>> pair : list) {
            onDataExpose((Integer) pair.first, (WeakReference<View>) pair.second, str);
        }
    }

    public boolean onValidateExposeData(Integer num, WeakReference<View> weakReference, String str, Map<Integer, WeakReference<View>> map) {
        View viewFindViewByPosition;
        if (DXConfigCenter.isNeedOptExposeLogic()) {
            return onValidateExpose(num.intValue(), this.mRv.getLayoutManager().findViewByPosition(num.intValue()));
        }
        ExposeHelperBuilder exposeHelperBuilder = this.mExposeHelperBuilder;
        if (exposeHelperBuilder == null) {
            return false;
        }
        if (exposeHelperBuilder.getDistinctCallback() == null) {
            return true;
        }
        if (this.mDistinctSet.contains(String.valueOf(num)) || (viewFindViewByPosition = this.mRv.getLayoutManager().findViewByPosition(num.intValue())) == null || this.mExposeHelperBuilder.getVisibleCallback() == null) {
            return false;
        }
        boolean zCalculateViewRectVisiblePercent = ExposeUtils.calculateViewRectVisiblePercent(viewFindViewByPosition, this.mExposeHelperBuilder.getVisibleCallback().visiblePercent());
        if (zCalculateViewRectVisiblePercent) {
            this.mDistinctSet.add(String.valueOf(num));
        }
        return zCalculateViewRectVisiblePercent;
    }

    private boolean onValidateExpose(int i, View view) {
        ExposeHelperBuilder exposeHelperBuilder = this.mExposeHelperBuilder;
        if (exposeHelperBuilder == null || view == null) {
            return false;
        }
        IExposeDistinctCallback distinctCallback = exposeHelperBuilder.getDistinctCallback();
        IExposeViewVisibleCallback visibleCallback = this.mExposeHelperBuilder.getVisibleCallback();
        if (distinctCallback == null) {
            if (visibleCallback != null) {
                return ExposeUtils.calculateViewRectVisiblePercent(view, visibleCallback.visiblePercent());
            }
            return true;
        }
        if (this.mRepeatExposeSet.contains(distinctCallback.distinct(i))) {
            return false;
        }
        if (visibleCallback != null) {
            return ExposeUtils.calculateViewRectVisiblePercent(view, visibleCallback.visiblePercent());
        }
        return true;
    }

    public void clearDistinctCache() {
        this.mDistinctSet.clear();
        this.mRepeatExposeSet.clear();
    }

    public void start() {
        IExposureEngine<Integer, WeakReference<View>> iExposureEngine = this.exposeEngine;
        if (iExposureEngine == null) {
            return;
        }
        iExposureEngine.runZone();
    }

    public void stop() {
        IExposureEngine<Integer, WeakReference<View>> iExposureEngine = this.exposeEngine;
        if (iExposureEngine == null) {
            return;
        }
        iExposureEngine.stopZone();
    }

    public void triggerExpose() {
        IExposureEngine<Integer, WeakReference<View>> iExposureEngine = this.exposeEngine;
        if (iExposureEngine == null) {
            return;
        }
        iExposureEngine.exposeCache();
        this.exposeEngine.triggerExpose();
    }

    public void exposeCache() {
        IExposureEngine<Integer, WeakReference<View>> iExposureEngine = this.exposeEngine;
        if (iExposureEngine == null) {
            return;
        }
        iExposureEngine.exposeCache();
    }
}
