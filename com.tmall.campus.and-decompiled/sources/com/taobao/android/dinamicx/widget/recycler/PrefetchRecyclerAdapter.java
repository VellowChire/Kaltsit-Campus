package com.taobao.android.dinamicx.widget.recycler;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRecyclerEmptyLayout;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.asyncrender.DXAsyncRenderCallback;
import com.taobao.android.dinamicx.asyncrender.DXAsyncRenderManager;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class PrefetchRecyclerAdapter extends RecyclerAdapter {
    public static final int DEFAULT_BATCH_SIZE = Runtime.getRuntime().availableProcessors();
    protected int batchSize;
    private boolean needScheduleOnPrefetch;
    private int nextBatchStart;
    private int prefetchType;
    protected Map<Integer, PreLoadTask> preloadingItems;

    public PrefetchRecyclerAdapter(Context context, boolean z) {
        super(context, z);
        this.batchSize = DEFAULT_BATCH_SIZE;
        this.preloadingItems = new LinkedHashMap();
        this.nextBatchStart = 0;
        this.prefetchType = 0;
        this.needScheduleOnPrefetch = true;
    }

    public PrefetchRecyclerAdapter(Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.batchSize = DEFAULT_BATCH_SIZE;
        this.preloadingItems = new LinkedHashMap();
        this.nextBatchStart = 0;
        this.prefetchType = 0;
        this.needScheduleOnPrefetch = true;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.BaseStickyAdapter
    public void setUp() {
        super.setUp();
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: com.taobao.android.dinamicx.widget.recycler.PrefetchRecyclerAdapter.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i, int i2) {
                try {
                    if (PrefetchRecyclerAdapter.this.reverser()) {
                        PrefetchRecyclerAdapter.this.nextBatchStart += i2;
                        DXLog.m78477e("RecyclerPrefetch", "更新 nextBatchStart" + PrefetchRecyclerAdapter.this.nextBatchStart);
                    } else if (PrefetchRecyclerAdapter.this.dataSourceSize() - i2 == i) {
                        int i3 = PrefetchRecyclerAdapter.this.nextBatchStart;
                        int i4 = PrefetchRecyclerAdapter.this.nextBatchStart;
                        PrefetchRecyclerAdapter prefetchRecyclerAdapter = PrefetchRecyclerAdapter.this;
                        int iMin = Math.min(i4 + prefetchRecyclerAdapter.batchSize, prefetchRecyclerAdapter.dataSourceSize());
                        if (iMin > i3) {
                            PrefetchRecyclerAdapter.this.nextBatchStart += PrefetchRecyclerAdapter.this.batchSize;
                            PrefetchRecyclerAdapter prefetchRecyclerAdapter2 = PrefetchRecyclerAdapter.this;
                            prefetchRecyclerAdapter2.nextBatchStart = Math.min(prefetchRecyclerAdapter2.dataSourceSize(), PrefetchRecyclerAdapter.this.nextBatchStart);
                            PrefetchRecyclerAdapter.this.preLoadItems(i3, iMin);
                        }
                    }
                } catch (Throwable th) {
                    PrefetchRecyclerAdapter.this.trackerPrefetchError(th);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i, int i2) {
                PrefetchRecyclerAdapter.this.cancelPreLoadTask(i, i2);
                if (i > PrefetchRecyclerAdapter.this.nextBatchStart) {
                    return;
                }
                PrefetchRecyclerAdapter prefetchRecyclerAdapter = PrefetchRecyclerAdapter.this;
                prefetchRecyclerAdapter.nextBatchStart = Math.max(0, Math.min(prefetchRecyclerAdapter.nextBatchStart - i, i2));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i, int i2) {
                PrefetchRecyclerAdapter.this.cancelPreLoadTask(i, i2);
            }
        });
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter, com.taobao.android.dinamicx.widget.recycler.BaseStickyAdapter
    public void onBindViewHolderForUnSticky(RecyclerView.ViewHolder viewHolder, int i) {
        super.onBindViewHolderForUnStickyInternal(viewHolder, i);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter
    public void onBeforeRenderItemWidgetNode(int i, DXWidgetNode dXWidgetNode, FalcoContainerSpan falcoContainerSpan, String str, RecyclerAdapter.ItemViewHolder itemViewHolder) {
        super.onBeforeRenderItemWidgetNode(i, dXWidgetNode, falcoContainerSpan, str, itemViewHolder);
        if (reverser()) {
            preLoadNextBatchReverser(i);
        } else {
            preLoadNextBatch(i);
        }
        cancelPreLoadTask(i, true);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter
    public void setDataSource(ArrayList<DXWidgetNode> arrayList) {
        try {
            super.setDataSource(arrayList);
            reloadPrefetch();
            if (arrayList != null && DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
                DXLog.m78477e("RecyclerPrefetch", "调用 setDataSource reloadPrefetch " + arrayList.size() + "  nextBatchStart " + this.nextBatchStart);
            }
            if (arrayList != null && arrayList.size() > 0) {
                if (reverser()) {
                    preLoadNextBatchReverser(Math.max(dataSourceSize() - 1, 0));
                } else {
                    preLoadNextBatch(0);
                }
            }
        } catch (Throwable th) {
            trackerPrefetchError(th);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter
    public void setDataSourceManager(DXDataSourceBaseManager dXDataSourceBaseManager) {
        super.setDataSourceManager(dXDataSourceBaseManager);
        reloadPrefetch();
    }

    public int[] getWHSpec(DXWidgetNode dXWidgetNode) {
        boolean zIsFullSpan = dXWidgetNode instanceof DXTemplateWidgetNode ? ((DXTemplateWidgetNode) dXWidgetNode).isFullSpan() : false;
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
        if (dXRecyclerLayout == null) {
            return null;
        }
        int measuredWidth = dXRecyclerLayout.getMeasuredWidth();
        if (!zIsFullSpan) {
            measuredWidth = (((measuredWidth - ((this.recyclerLayout.getColumnCount() - 1) * this.recyclerLayout.getColumnGap())) - this.recyclerLayout.getLeftGap()) - this.recyclerLayout.getRightGap()) / this.recyclerLayout.getColumnCount();
        } else if (this.recyclerLayout.isEnableLeftGapWhenSingleColumn()) {
            measuredWidth = (measuredWidth - this.recyclerLayout.getLeftGap()) - this.recyclerLayout.getRightGap();
        }
        return new int[]{DXWidgetNode.DXMeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), DXWidgetNode.DXMeasureSpec.makeMeasureSpec(8388607, 0)};
    }

    public void reloadPrefetch() {
        int iMin;
        if (reverser()) {
            reloadPrefetchReverser();
            return;
        }
        stopPreLoading();
        this.nextBatchStart = this.batchSize;
        if (dataSourceSize() > 0 && (iMin = Math.min(this.batchSize, dataSourceSize())) > 1) {
            preLoadItems(1, iMin);
        }
    }

    public void reloadPrefetchReverser() {
        int iMax;
        int iMax2;
        stopPreLoading();
        this.nextBatchStart = Math.max(dataSourceSize() - 1, 0);
        if (dataSourceSize() > 0 && (iMax2 = Math.max(0, dataSourceSize() - this.batchSize)) < (iMax = Math.max(dataSourceSize() - 1, 0))) {
            preLoadItems(iMax, iMax2);
        }
    }

    public void preLoadNextBatch(int i) {
        int i2 = this.nextBatchStart - this.batchSize;
        if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
            Log.e("RecyclerPrefetch", "preLoadNextBatch " + i);
        }
        if (i2 != i) {
            return;
        }
        int i3 = this.nextBatchStart;
        int iMin = Math.min(this.batchSize + i3, dataSourceSize());
        if (iMin > i3) {
            this.nextBatchStart += this.batchSize;
            this.nextBatchStart = Math.min(dataSourceSize(), this.nextBatchStart);
            if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
                Log.e("RecyclerPrefetch", i + "开始预加载下一批: " + i3 + "-" + iMin + "/ nextBatchStart: " + this.nextBatchStart);
            }
            preLoadItems(i3, iMin);
            return;
        }
        if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
            Log.e("RecyclerPrefetch", i + "加载不了下一批emm: " + i3 + "-" + iMin + "/ nextBatchStart: " + this.nextBatchStart);
        }
    }

    public void preLoadNextBatchReverser(int i) {
        int i2 = this.nextBatchStart;
        DinamicXEngine.isDebug();
        if (i2 != i) {
            return;
        }
        int i3 = this.nextBatchStart;
        int iMax = Math.max(i3 - this.batchSize, 0);
        if (iMax < i3) {
            int i4 = this.nextBatchStart - this.batchSize;
            this.nextBatchStart = i4;
            this.nextBatchStart = Math.max(0, i4);
            if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
                Log.e("RecyclerPrefetch", i + "preLoadNextBatchReverser 开始预加载下一批: " + i3 + "-" + iMax + "/ nextBatchStart: " + this.nextBatchStart);
            }
            preLoadItems(iMax, i3);
            return;
        }
        if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
            Log.e("RecyclerPrefetch", i + "preLoadNextBatchReverser 加载不了下一批emm: " + i3 + "-" + iMax + "/ nextBatchStart: " + this.nextBatchStart);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x001a, B:9:0x0029, B:14:0x0039, B:17:0x0040, B:20:0x0049, B:22:0x005b, B:24:0x005f, B:27:0x0095), top: B:31:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void preLoadItems(int i, int i2) {
        try {
            if (dataSourceSize() <= 0) {
                return;
            }
            int iMax = Math.max(0, Math.min(dataSourceSize(), i2));
            for (int iMax2 = Math.max(0, i); iMax2 < iMax; iMax2++) {
                PreLoadTask preLoadTask = this.preloadingItems.get(Integer.valueOf(iMax2));
                if (preLoadTask != null) {
                    cancelPreLoadTask(iMax2, true);
                    if (preLoadTask.widgetNode != getItem(iMax2)) {
                        DXWidgetNode item = getItem(iMax2);
                        if (item == null) {
                            return;
                        }
                        if (!item.getStatInPrivateFlags(32)) {
                            DXRuntimeContext dXRuntimeContextCloneDxRuntimeContextResetError = cloneDxRuntimeContextResetError(item);
                            DinamicXEngine engine = dXRuntimeContextCloneDxRuntimeContextResetError.getEngineContext().getEngine();
                            int[] wHSpec = getWHSpec(item);
                            if (wHSpec == null) {
                                stopPreLoading();
                                return;
                            }
                            item.setLayoutWidth(-1);
                            item.setLayoutHeight(-2);
                            DXRenderOptions dXRenderOptionsBuild = new DXRenderOptions.Builder().withPreType(1).withFromStage(2).withToStage(4).withWidthSpec(wHSpec[0]).withNeedScheduleOnPrefetch(this.needScheduleOnPrefetch).withHeightSpec(wHSpec[1]).build();
                            if (!(item instanceof DXRecyclerEmptyLayout)) {
                                final PreLoadTask preLoadTask2 = new PreLoadTask(iMax2, item, dXRuntimeContextCloneDxRuntimeContextResetError, wHSpec[0], wHSpec[1]);
                                this.preloadingItems.put(Integer.valueOf(iMax2), preLoadTask2);
                                engine.prefetchTemplateForSimple(dXRuntimeContextCloneDxRuntimeContextResetError, dXRenderOptionsBuild, null, new DXAsyncRenderCallback<DXRuntimeContext>() { // from class: com.taobao.android.dinamicx.widget.recycler.PrefetchRecyclerAdapter.2
                                    @Override // com.taobao.android.dinamicx.asyncrender.DXAsyncRenderCallback
                                    public void onRenderSuccess(DXRuntimeContext dXRuntimeContext) {
                                        PrefetchRecyclerAdapter.this.onPreLoadTaskDone(preLoadTask2, false, dXRuntimeContext);
                                    }

                                    @Override // com.taobao.android.dinamicx.asyncrender.DXAsyncRenderCallback
                                    public void onRenderFailed(DXRuntimeContext dXRuntimeContext, Throwable th) {
                                        PrefetchRecyclerAdapter.this.onPreLoadTaskDone(preLoadTask2, true, dXRuntimeContext);
                                    }
                                });
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            trackerPrefetchError(th);
        }
    }

    public void stopPreLoading() {
        DXAsyncRenderManager dxAsyncRenderManager;
        Iterator<Integer> it = this.preloadingItems.keySet().iterator();
        while (it.hasNext()) {
            cancelPreLoadTask(it.next().intValue(), false);
        }
        this.preloadingItems.clear();
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
        if (dXRecyclerLayout == null || (dxAsyncRenderManager = dXRecyclerLayout.getDXRuntimeContext().getEngineContext().getEngine().getDxAsyncRenderManager()) == null) {
            return;
        }
        dxAsyncRenderManager.scheduleClearCompletedSimpleTasks();
    }

    public void cancelPreLoadTask(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            try {
                cancelPreLoadTask(i3, true);
            } catch (Throwable th) {
                trackerPrefetchError(th);
                return;
            }
        }
    }

    public void cancelPreLoadTask(int i, boolean z) {
        try {
            cancelPreLoadTask(z ? this.preloadingItems.remove(Integer.valueOf(i)) : this.preloadingItems.get(Integer.valueOf(i)));
        } catch (Throwable th) {
            trackerPrefetchError(th);
        }
    }

    public void cancelPreLoadTask(PreLoadTask preLoadTask) {
        if (preLoadTask == null) {
            return;
        }
        preLoadTask.isDeprecated = true;
        if (preLoadTask.isDone) {
            return;
        }
        DXRuntimeContext dXRuntimeContext = preLoadTask.widgetNode.getDXRuntimeContext();
        DXAsyncRenderManager dxAsyncRenderManager = dXRuntimeContext.getEngineContext().getEngine().getDxAsyncRenderManager();
        if (dxAsyncRenderManager == null) {
            return;
        }
        dxAsyncRenderManager.beforeSimpleRenderTemplate(dXRuntimeContext);
    }

    public void onPreLoadTaskDone(@NonNull PreLoadTask preLoadTask, boolean z, DXRuntimeContext dXRuntimeContext) {
        int i;
        if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
            Log.e("RecyclerPrefetch", preLoadTask.index + " 主线程回调回来: " + dXRuntimeContext.getCacheIdentifyWithSubData());
        }
        try {
            preLoadTask.isDone = true;
            this.preloadingItems.remove(Integer.valueOf(preLoadTask.index));
            if (preLoadTask.isDeprecated) {
                if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog()) {
                    Log.e("RecyclerPrefetch", preLoadTask.index + " 主线程已渲染，跳过: " + dXRuntimeContext.getCacheIdentifyWithSubData());
                    return;
                }
                return;
            }
            if (dXRuntimeContext != null && (i = preLoadTask.index) >= 0 && i < dataSourceSize()) {
                DXWidgetNode item = getItem(preLoadTask.index);
                if (dXRuntimeContext.getWidgetNode() != null && item != null) {
                    dXRuntimeContext.getWidgetNode().setParentWidget(item.getParentWidget());
                    if (DXABGlobalManager.isOpenRecyclerLayoutPrefetchLog() && dXRuntimeContext.getWidgetNode() != null) {
                        Log.e("RecyclerPrefetch", item.hashCode() + "  替换 index: " + dXRuntimeContext.getWidgetNode().hashCode());
                    }
                    setItem(preLoadTask.index, dXRuntimeContext.getWidgetNode());
                }
            }
        } catch (Throwable th) {
            trackerPrefetchError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackerPrefetchError(Throwable th) {
        DXExceptionUtil.printStack(th);
        DXError dXError = new DXError("recycler");
        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DX_RECYCLER_PREFETCH_CRASH);
        dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
        dXError.dxErrorInfoList.add(dXErrorInfo);
        DXAppMonitor.trackerError(dXError);
    }

    public void setBatchSize(int i) {
        if (i <= 0) {
            i = DEFAULT_BATCH_SIZE;
        }
        this.batchSize = i;
    }

    public static class PreLoadTask {
        int heightSpec;
        int index;
        boolean isDeprecated;
        boolean isDone;
        DXRuntimeContext runtimeContext;
        DXWidgetNode widgetNode;
        int widthSpec;

        public PreLoadTask(int i, DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, int i2, int i3) {
            this.index = i;
            this.widgetNode = dXWidgetNode;
            this.runtimeContext = dXRuntimeContext;
            this.widthSpec = i2;
            this.heightSpec = i3;
        }
    }

    public void setPrefetchType(int i) {
        this.prefetchType = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean reverser() {
        return this.prefetchType == 1;
    }

    public void setNeedScheduleOnPrefetch(boolean z) {
        this.needScheduleOnPrefetch = z;
    }
}
