package com.taobao.android.dinamicx.widget.utils;

import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXLowMemoryComponentCallback;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerViewCacheExtension extends RecyclerView.ViewCacheExtension implements DXLowMemoryComponentCallback.LowMemoryListener {
    public static final int CACHE_VIEW_POSITION_TAG = C19660R.id.cache_view_position_tag;
    public static final int DX_RECYCLER_VIEW_CACHE_SCROLL_LISTENER = C19660R.id.dx_recycler_view_cache_scroll_listener;
    public static final int INVALID_PRE_RENDING_STATE = -1;

    @Nullable
    private final String mBizType;
    private final SparseArray<SparseArray<View>> mExtraCache = new SparseArray<>();
    private WeakReference<RecyclerView.Recycler> mRecyclerRef;
    private WeakReference<RecyclerView> mRecyclerViewRef;

    public interface PreRenderStrategy {
        boolean isItemNeedPreRender(int i);

        @Nullable
        View onCreateCachedView(RecyclerView recyclerView, int i);
    }

    public DXRecyclerViewCacheExtension(@Nullable String str) {
        DinamicXEngine.registerLowMemoryListener(this);
        this.mBizType = str;
    }

    public static void setupWithRecyclerViewWithPosition(final RecyclerView recyclerView, final DXRecyclerViewCacheExtension dXRecyclerViewCacheExtension, final int i) {
        recyclerView.setViewCacheExtension(dXRecyclerViewCacheExtension);
        int i2 = DX_RECYCLER_VIEW_CACHE_SCROLL_LISTENER;
        Object tag = recyclerView.getTag(i2);
        if (tag instanceof RecyclerView.OnScrollListener) {
            recyclerView.removeOnScrollListener((RecyclerView.OnScrollListener) tag);
        }
        if (tag instanceof View.OnAttachStateChangeListener) {
            recyclerView.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) tag);
        }
        if (dXRecyclerViewCacheExtension == null) {
            if (tag != null) {
                recyclerView.setTag(i2, null);
                return;
            }
            return;
        }
        ScrollListener scrollListener = dXRecyclerViewCacheExtension.new ScrollListener();
        recyclerView.setTag(i2, scrollListener);
        recyclerView.addOnScrollListener(scrollListener);
        recyclerView.addOnAttachStateChangeListener(scrollListener);
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXRecyclerViewCacheExtension", recyclerView + " setupWithRecyclerViewWithPosition: " + i);
        }
        dXRecyclerViewCacheExtension.setRecyclerView(recyclerView);
        if (dXRecyclerViewCacheExtension.getRecycler() == null) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension.1
                @Override // java.lang.Runnable
                public void run() {
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78477e("DXRecyclerViewCacheExtension", recyclerView + " setupWithRecyclerViewWithPosition preRender: " + i);
                    }
                    dXRecyclerViewCacheExtension.preRenderViewAtPosition(i, recyclerView);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
    public View getViewForPositionAndType(RecyclerView.Recycler recycler, int i, int i2) {
        RecyclerView recyclerView = getRecyclerView();
        if (this.mRecyclerRef == null && recycler != null && recyclerView != null) {
            preRenderAroundCurrentPosition(i, recyclerView, true);
        }
        this.mRecyclerRef = new WeakReference<>(recycler);
        return null;
    }

    public RecyclerView.Recycler getRecycler() {
        WeakReference<RecyclerView.Recycler> weakReference = this.mRecyclerRef;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void preRenderViewAtPosition(int i, @Nullable RecyclerView recyclerView) {
        try {
            if (isMainThread() && recyclerView != null) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if ((adapter instanceof PreRenderStrategy) && i >= 0 && i <= adapter.getItemCount() - 1) {
                    if (!((PreRenderStrategy) adapter).isItemNeedPreRender(i)) {
                        if (DinamicXEngine.isDebug()) {
                            DXLog.m78477e("DXRecyclerViewCacheExtension", recyclerView + "isItemNeedPreRender false 跳过预渲染 at " + i);
                            return;
                        }
                        return;
                    }
                    int itemViewType = adapter.getItemViewType(i);
                    RecyclerView.Recycler recycler = getRecycler();
                    if (recycler != null) {
                        preRenderByRecycler(recycler, i, itemViewType, recyclerView);
                    } else {
                        preRenderByStrategy((PreRenderStrategy) adapter, i, itemViewType, recyclerView);
                    }
                }
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            String str = this.mBizType;
            if (str == null) {
                str = "dinamicx";
            }
            DXError dXError = new DXError(str);
            dXError.dxErrorInfoList = new ArrayList();
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RECYCLER, DXMonitorConstant.DX_MONITOR_RECYCLER, DXError.DX_CONTAINER_PRE_RENDER_ERROR);
            dXErrorInfo.reason = th.getMessage();
            HashMap map = new HashMap();
            dXErrorInfo.extraParams = map;
            map.put(AgooConstants.MESSAGE_TRACE, DXExceptionUtil.getStackTrace(th));
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
        }
    }

    @Nullable
    public View getExtraCacheView(int i) {
        SparseArray<View> sparseArray = this.mExtraCache.get(i);
        if (sparseArray == null || sparseArray.size() == 0) {
            return null;
        }
        int size = sparseArray.size() - 1;
        View viewValueAt = sparseArray.valueAt(size);
        if (viewValueAt != null) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXRecyclerViewCacheExtension", getRecyclerView() + "extraCache 命中缓存 withViewType " + i);
            }
            sparseArray.removeAt(size);
        } else if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXRecyclerViewCacheExtension", getRecyclerView() + "extraCache 未命中缓存 withViewType " + i);
        }
        return viewValueAt;
    }

    public void preRenderByRecycler(@NonNull RecyclerView.Recycler recycler, int i, int i2, RecyclerView recyclerView) {
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXRecyclerViewCacheExtension", recyclerView + "start 预渲染 by recycler View at " + i);
        }
        View viewForPosition = recycler.getViewForPosition(i);
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXRecyclerViewCacheExtension", recyclerView + "end 预渲染 by recycler View at " + i);
        }
        recycler.recycleView(viewForPosition);
    }

    public void preRenderByStrategy(@NonNull PreRenderStrategy preRenderStrategy, int i, int i2, RecyclerView recyclerView) {
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXRecyclerViewCacheExtension", recyclerView + " start 预渲染 by strategy View at " + i);
        }
        View viewOnCreateCachedView = preRenderStrategy.onCreateCachedView(recyclerView, i);
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXRecyclerViewCacheExtension", recyclerView + " end 预渲染 by strategy View at " + i);
        }
        if (viewOnCreateCachedView == null) {
            return;
        }
        SparseArray<View> sparseArray = this.mExtraCache.get(i2);
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.mExtraCache.put(i2, sparseArray);
        }
        sparseArray.put(i, viewOnCreateCachedView);
    }

    public void preRenderAroundCurrentPosition(final int i, @NonNull final RecyclerView recyclerView, boolean z) {
        if (i < 0) {
            return;
        }
        if (z) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension.2
                @Override // java.lang.Runnable
                public void run() {
                    DXRecyclerViewCacheExtension.this.preRenderViewAtPosition(i - 1, recyclerView);
                    DXRecyclerViewCacheExtension.this.preRenderViewAtPosition(i + 1, recyclerView);
                }
            });
        } else {
            preRenderViewAtPosition(i - 1, recyclerView);
            preRenderViewAtPosition(i + 1, recyclerView);
        }
    }

    public void tryPreRenderAroundCurrentPosition(int i) {
        RecyclerView recyclerView = getRecyclerView();
        if (getRecycler() != null || recyclerView == null) {
            return;
        }
        preRenderAroundCurrentPosition(i, recyclerView, true);
    }

    public void setRecyclerView(@Nullable RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.mRecyclerViewRef = null;
        } else {
            this.mRecyclerViewRef = new WeakReference<>(recyclerView);
        }
    }

    public RecyclerView getRecyclerView() {
        WeakReference<RecyclerView> weakReference = this.mRecyclerViewRef;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public boolean isMainThread() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public void clearAllCache() {
        this.mExtraCache.clear();
    }

    @Override // com.taobao.android.dinamicx.DXLowMemoryComponentCallback.LowMemoryListener
    public void onLowMemory() {
        clearAllCache();
    }

    @Override // com.taobao.android.dinamicx.DXLowMemoryComponentCallback.LowMemoryListener
    @Nullable
    public String getMemoryInfo() {
        if (!DinamicXEngine.isDebug()) {
            return null;
        }
        int size = 0;
        for (int i = 0; i < this.mExtraCache.size(); i++) {
            SparseArray<View> sparseArray = this.mExtraCache.get(i);
            if (sparseArray != null) {
                size += sparseArray.size();
            }
        }
        return " DXRecyclerViewCacheExtension mExtraCacheSize: " + size;
    }

    public class ScrollListener extends RecyclerView.OnScrollListener implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        public ScrollListener() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXRecyclerViewCacheExtension", view + " detached clearAllCache");
            }
            DXRecyclerViewCacheExtension.this.clearAllCache();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(final RecyclerView recyclerView, final int i, final int i2) {
            if (recyclerView == null) {
                return;
            }
            final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension.ScrollListener.1
                @Override // java.lang.Runnable
                public void run() {
                    RecyclerView.LayoutManager layoutManager2 = layoutManager;
                    if (layoutManager2 instanceof LinearLayoutManager) {
                        ScrollListener.this.preRenderNextByLinearLayoutManager(recyclerView, (LinearLayoutManager) layoutManager2, i, i2);
                    } else if (layoutManager2 instanceof StaggeredGridLayoutManager) {
                        ScrollListener.this.preRenderNextByStaggeredGridLayoutManager(recyclerView, (StaggeredGridLayoutManager) layoutManager2, i, i2);
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void preRenderNextByLinearLayoutManager(@NonNull final RecyclerView recyclerView, @NonNull LinearLayoutManager linearLayoutManager, int i, int i2) {
            int position;
            if (linearLayoutManager.getOrientation() != 0) {
                i = i2;
            }
            if (i == 0 || linearLayoutManager.getChildCount() == 0) {
                return;
            }
            if (i > 0) {
                View childAt = linearLayoutManager.getChildAt(linearLayoutManager.getReverseLayout() ? 0 : linearLayoutManager.getChildCount() - 1);
                if (childAt != null) {
                    i = linearLayoutManager.getReverseLayout() ? -1 : 1;
                    position = linearLayoutManager.getPosition(childAt);
                    i += position;
                }
            } else {
                View childAt2 = linearLayoutManager.getChildAt(linearLayoutManager.getReverseLayout() ? linearLayoutManager.getChildCount() - 1 : 0);
                if (childAt2 != null) {
                    i = linearLayoutManager.getReverseLayout() ? 1 : -1;
                    position = linearLayoutManager.getPosition(childAt2);
                    i += position;
                }
            }
            if (i >= 0) {
                DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension.ScrollListener.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DXRecyclerViewCacheExtension.this.preRenderViewAtPosition(i, recyclerView);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void preRenderNextByStaggeredGridLayoutManager(@NonNull final RecyclerView recyclerView, @NonNull StaggeredGridLayoutManager staggeredGridLayoutManager, int i, int i2) {
            int i3;
            int position;
            if (staggeredGridLayoutManager.getOrientation() != 0) {
                i = i2;
            }
            if (i == 0 || staggeredGridLayoutManager.getChildCount() == 0) {
                return;
            }
            if (staggeredGridLayoutManager.getSpanCount() != 1) {
                return;
            }
            final int i4 = -1;
            if (i > 0) {
                View childAt = staggeredGridLayoutManager.getChildAt(staggeredGridLayoutManager.getReverseLayout() ? 0 : staggeredGridLayoutManager.getChildCount() - 1);
                if (childAt != null) {
                    i3 = staggeredGridLayoutManager.getReverseLayout() ? -1 : 1;
                    position = staggeredGridLayoutManager.getPosition(childAt);
                    i4 = position + i3;
                }
            } else {
                View childAt2 = staggeredGridLayoutManager.getChildAt(staggeredGridLayoutManager.getReverseLayout() ? staggeredGridLayoutManager.getChildCount() - 1 : 0);
                if (childAt2 != null) {
                    i3 = staggeredGridLayoutManager.getReverseLayout() ? 1 : -1;
                    position = staggeredGridLayoutManager.getPosition(childAt2);
                    i4 = position + i3;
                }
            }
            if (i4 < 0) {
                return;
            }
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension.ScrollListener.3
                @Override // java.lang.Runnable
                public void run() {
                    DXRecyclerViewCacheExtension.this.preRenderViewAtPosition(i4, recyclerView);
                }
            });
        }
    }
}
