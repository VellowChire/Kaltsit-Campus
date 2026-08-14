package com.taobao.android.dinamicx.widget;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.dinamicx.DXRecyclerEmptyLayout;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXWidgetNodeParser;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXViewEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.opentracer.DXOpenTracerUtil;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter;
import com.taobao.android.dinamicx.widget.recycler.WaterfallLayout;
import com.taobao.android.dinamicx.widget.recycler.manager.DXRecyclerTemplateUtil;
import com.taobao.android.dinamicx.widget.scroller.IDXScrollableLoadMoreListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXAbsContainerBaseLayout extends DXLinearLayoutWidgetNode implements IDXScrollableLoadMoreListener {
    public static final long DXABSCONTAINERBASELAYOUT_POSTEVENTSAMPLING = 6334795214712177940L;
    public static final long DXDXABSCONTAINERBASELAYOUT_DATASOURCE = -5948810534719014123L;
    public static final long DXDXABSCONTAINERBASELAYOUT_ONCREATE = 5288680013941347641L;
    public static final long DXDXABSCONTAINERBASELAYOUT_ONSCROLL = 5288751146867425108L;
    public static final long DXDXABSCONTAINERBASELAYOUT_ONSCROLLBEGIN = 9144262755562405950L;
    public static final long DXDXABSCONTAINERBASELAYOUT_ONSCROLLEND = 2691126191158604142L;
    public static final int DXRECYCLERLAYOUT_ISOPENLOADMORE_TRUE = 1;
    public static final int DXRECYCLERLAYOUT_ISOPENPULLTOREFRESH_TRUE = 1;
    public static final long DXRECYCLERLAYOUT_ONENDREACHED = -2277119638481222228L;
    public static final long DXRECYCLERLAYOUT_ORIENTATION = -7199229155167727177L;
    public static final int LOAD_MORE_EMPTY_INT = 6;
    public static final int LOAD_MORE_END = 4;
    public static final int LOAD_MORE_FAIL = 3;
    public static final int LOAD_MORE_IDLE = 1;
    public static final int LOAD_MORE_LOADING = 2;
    public static final int LOAD_MORE_NO_DATA = 5;
    public static final String TAG = "DXAbsContainerBaseLayout";
    protected List<WeakReference<DXWidgetNode>> appearWidgets;
    List<Object> dataSource;
    private JSONArray exportMethods;
    private ArrayList<DXWidgetNode> itemWidgetNodes;
    protected ArrayList<DXWidgetNode> originWidgetNodes;
    private int postEventSampling = 1;
    private int samplingCount = 1;
    int scrollPosition = -1;
    protected WaterfallLayout waterfallLayout;
    protected DXWidgetNodeParser widgetNodeParser;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadMoreStatus {
    }

    public void onDeepCopyChildForTemplate(DXRuntimeContext dXRuntimeContext, int i) {
    }

    public DXAbsContainerBaseLayout() {
        this.markContainer = true;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXLayout();
        }
    }

    public void setScrollPosition(int i) {
        this.scrollPosition = i;
    }

    public int getScrollPosition() {
        return this.scrollPosition;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXLayout();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        if (this.originWidgetNodes == null) {
            ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
            this.originWidgetNodes = arrayList;
            arrayList.addAll(getChildren());
        }
        if (this.dataSource == null) {
            DXRemoteLog.remoteLoge(getUserId() + " datasource 是空重新构建一个");
            this.dataSource = new JSONArray();
        }
        Iterator<DXWidgetNode> it = this.originWidgetNodes.iterator();
        while (it.hasNext()) {
            bindContext(it.next());
        }
        List<Object> list = this.dataSource;
        setItemWidgetNodes(generateWidgetNodeByData(list, this.originWidgetNodes, 0, list.size(), null));
        removeAllChild();
        if (DXConfigCenter.isRemoveAllChildren()) {
            Iterator<DXWidgetNode> it2 = getItemWidgetNodes().iterator();
            while (it2.hasNext()) {
                addChild(it2.next(), false);
            }
        }
        setDisableFlatten(true);
    }

    public ArrayList<DXWidgetNode> generateWidgetNodeByData(List<Object> list, List<DXWidgetNode> list2, int i, int i2, FalcoSpan falcoSpan) {
        ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
        if (list2 != null && !list2.isEmpty() && list != null && !list.isEmpty()) {
            while (i < i2) {
                Object obj = list.get(i);
                DXWidgetNode dXRecyclerEmptyLayout = null;
                for (int i3 = 0; i3 < list2.size() && (dXRecyclerEmptyLayout = deepCopyChildForTemplate(list2.get(i3), obj, i, falcoSpan)) == null; i3++) {
                }
                if (dXRecyclerEmptyLayout == null) {
                    dXRecyclerEmptyLayout = new DXRecyclerEmptyLayout();
                    dXRecyclerEmptyLayout.setDXRuntimeContext(getDXRuntimeContext().cloneWithWidgetNode(dXRecyclerEmptyLayout));
                    dXRecyclerEmptyLayout.setVisibility(2);
                }
                arrayList.add(dXRecyclerEmptyLayout);
                i++;
            }
        }
        return arrayList;
    }

    public void bindContext(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode.getSourceWidget() == null) {
            dXWidgetNode.setSourceWidget(dXWidgetNode);
        }
        List<DXWidgetNode> children = dXWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<DXWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindContext(it.next());
        }
    }

    public void bindSourceWidget(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode.getSourceWidget() == null) {
            dXWidgetNode.setSourceWidget(dXWidgetNode);
        }
        List<DXWidgetNode> children = dXWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<DXWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindSourceWidget(it.next());
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode queryWTByAutoId(int i) {
        DXWidgetNode dXWidgetNodeQueryWTByAutoId = super.queryWTByAutoId(i);
        if (dXWidgetNodeQueryWTByAutoId == null) {
            if (getItemWidgetNodes() == null) {
                return null;
            }
            Iterator<DXWidgetNode> it = getItemWidgetNodes().iterator();
            while (it.hasNext() && (dXWidgetNodeQueryWTByAutoId = it.next().queryWTByAutoId(i)) == null) {
            }
        }
        return dXWidgetNodeQueryWTByAutoId;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode queryWTByUserId(String str) {
        DXWidgetNode dXWidgetNodeQueryWTByUserId = super.queryWTByUserId(str);
        if (dXWidgetNodeQueryWTByUserId == null) {
            if (getItemWidgetNodes() == null) {
                return null;
            }
            Iterator<DXWidgetNode> it = getItemWidgetNodes().iterator();
            while (it.hasNext()) {
                DXWidgetNode dXWidgetNodeQueryWTByUserId2 = it.next().queryWTByUserId(str);
                if (dXWidgetNodeQueryWTByUserId2 != null) {
                    return dXWidgetNodeQueryWTByUserId2;
                }
            }
        }
        return dXWidgetNodeQueryWTByUserId;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void sendBroadcastEvent(DXEvent dXEvent) {
        if (dXEvent == null) {
            return;
        }
        if (DXHashConstant.DX_VIEW_EVENT_ON_APPEAR == dXEvent.getEventId()) {
            postEvent(dXEvent);
            broadcastChildrenEvent(new DXViewEvent(-8975334121118753601L));
        } else if (DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR == dXEvent.getEventId()) {
            postEvent(dXEvent);
            broadcastChildrenEvent(new DXViewEvent(-5201408949358043646L));
        } else {
            postEvent(dXEvent);
            broadcastChildrenEvent(dXEvent);
        }
    }

    private void broadcastChildrenEvent(DXEvent dXEvent) {
        Iterator<WeakReference<DXWidgetNode>> it;
        try {
            List<WeakReference<DXWidgetNode>> list = this.appearWidgets;
            if (list == null || list.size() == 0 || (it = this.appearWidgets.iterator()) == null) {
                return;
            }
            while (it.hasNext()) {
                WeakReference<DXWidgetNode> next = it.next();
                DXWidgetNode dXWidgetNode = next.get();
                if (next.get() == null) {
                    it.remove();
                } else if (dXEvent instanceof DXViewEvent) {
                    ((DXViewEvent) dXEvent).setItemIndex(dXWidgetNode.getDXRuntimeContext().getSubdataIndex());
                } else {
                    dXWidgetNode.sendBroadcastEvent(dXEvent);
                }
            }
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
    }

    public void addAppearWidget(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return;
        }
        if (this.appearWidgets == null) {
            this.appearWidgets = new ArrayList();
        }
        this.appearWidgets.add(new WeakReference<>(dXWidgetNode));
        if (dXWidgetNode instanceof DXTemplateWidgetNode) {
            ((DXTemplateWidgetNode) dXWidgetNode).setAppearing(true);
        }
    }

    public boolean removeAppearWidget(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode != null) {
            try {
                if (this.appearWidgets != null) {
                    if (dXWidgetNode instanceof DXTemplateWidgetNode) {
                        ((DXTemplateWidgetNode) dXWidgetNode).setAppearing(false);
                    }
                    Iterator<WeakReference<DXWidgetNode>> it = this.appearWidgets.iterator();
                    if (it == null) {
                        return false;
                    }
                    while (it.hasNext()) {
                        WeakReference<DXWidgetNode> next = it.next();
                        if (next == null || next.get() == null) {
                            it.remove();
                        } else if (next.get() == dXWidgetNode) {
                            it.remove();
                            return true;
                        }
                    }
                    return false;
                }
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        }
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void updateRefreshType(final int i) {
        if (DXConfigCenter.fixGridLayoutPartRefresh() && getDXRuntimeContext().isRefreshPart() && i == 0) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    DXRuntimeContext dXRuntimeContext = DXAbsContainerBaseLayout.this.dXRuntimeContext;
                    if (dXRuntimeContext != null) {
                        dXRuntimeContext.setRefreshType(i);
                    }
                    if (DXAbsContainerBaseLayout.this.getItemWidgetNodes() != null) {
                        Iterator<DXWidgetNode> it = DXAbsContainerBaseLayout.this.getItemWidgetNodes().iterator();
                        while (it.hasNext()) {
                            it.next().updateRefreshType(i);
                        }
                    }
                }
            });
            return;
        }
        DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
        if (dXRuntimeContext != null) {
            dXRuntimeContext.setRefreshType(i);
        }
        if (getItemWidgetNodes() != null) {
            Iterator<DXWidgetNode> it = getItemWidgetNodes().iterator();
            while (it.hasNext()) {
                it.next().updateRefreshType(i);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.scroller.IDXScrollableLoadMoreListener
    public void onLoadMore() {
        DXLog.m78478i(TAG, "收到loadMore1");
        updateLoadMoreStatus(2);
        postOnLoadMoreEvent();
    }

    private void postOnLoadMoreEvent() {
        postEvent(new DXEvent(-2277119638481222228L));
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean onEvent(DXEvent dXEvent) {
        return super.onEvent(dXEvent);
    }

    public boolean updateLoadMoreStatus(int i) {
        RecyclerView recycler;
        RecyclerAdapter recyclerAdapter;
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout == null || (recycler = waterfallLayout.getRecycler()) == null || (recyclerAdapter = (RecyclerAdapter) recycler.getAdapter()) == null) {
            return false;
        }
        recyclerAdapter.updateStatus(i);
        DXLog.m78478i(TAG, "更新状态" + i);
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void bindRuntimeContext(DXRuntimeContext dXRuntimeContext, boolean z) {
        Object subData;
        int subdataIndex;
        if (dXRuntimeContext == null) {
            return;
        }
        if (z) {
            subData = this.dXRuntimeContext.getSubData();
            subdataIndex = this.dXRuntimeContext.getSubdataIndex();
        } else {
            subData = null;
            subdataIndex = 0;
        }
        if (this.dXRuntimeContext != dXRuntimeContext) {
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXRuntimeContext.cloneWithWidgetNode(this);
            this.dXRuntimeContext = dXRuntimeContextCloneWithWidgetNode;
            if (z) {
                dXRuntimeContextCloneWithWidgetNode.setSubData(subData);
                this.dXRuntimeContext.setSubdataIndex(subdataIndex);
            }
        }
        if (getItemWidgetNodes() != null) {
            Iterator<DXWidgetNode> it = getItemWidgetNodes().iterator();
            while (it.hasNext()) {
                it.next().bindRuntimeContext(dXRuntimeContext, z);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode instanceof DXAbsContainerBaseLayout) {
            super.onClone(dXWidgetNode, z);
            DXAbsContainerBaseLayout dXAbsContainerBaseLayout = (DXAbsContainerBaseLayout) dXWidgetNode;
            this.dataSource = dXAbsContainerBaseLayout.dataSource;
            setItemWidgetNodes(dXAbsContainerBaseLayout.getItemWidgetNodes());
            this.appearWidgets = dXAbsContainerBaseLayout.appearWidgets;
            this.originWidgetNodes = dXAbsContainerBaseLayout.originWidgetNodes;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getMarginLeft() {
        return super.getMarginLeft();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getMarginRight() {
        return super.getMarginRight();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public JSONArray exportMethods() {
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout.2
            };
            this.exportMethods.addAll(super.exportMethods());
        }
        return this.exportMethods;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        removeAllChild();
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (j == -5948810534719014123L) {
            if (DXConfigCenter.isBugfixForViewPager()) {
                List<Object> list = this.dataSource;
                int size = list != null ? list.size() : 0;
                this.dataSource = jSONArray;
                this.propertyInitFlag |= 2;
                if ((jSONArray != null ? jSONArray.size() : 0) != size) {
                    this.dataSizeChange = true;
                    return;
                }
                return;
            }
            this.dataSource = jSONArray;
            this.propertyInitFlag |= 2;
            return;
        }
        super.onSetListAttribute(j, jSONArray);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXABSCONTAINERBASELAYOUT_POSTEVENTSAMPLING) {
            if (i <= 0) {
                i = 1;
            }
            this.postEventSampling = i;
            return;
        }
        super.onSetIntAttribute(j, i);
    }

    public final boolean postEventWithSampling(DXEvent dXEvent) {
        int i = this.samplingCount;
        if (i % this.postEventSampling != 0) {
            this.samplingCount = i + 1;
            return false;
        }
        this.samplingCount = 1;
        if (!this.isFlatten) {
            return onEvent(dXEvent);
        }
        return getReferenceNode().onEvent(dXEvent);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public String getDefaultValueForStringAttr(long j) {
        return super.getDefaultValueForStringAttr(j);
    }

    public DXTemplateWidgetNode deepCopyChildForTemplate(DXWidgetNode dXWidgetNode, Object obj, int i, FalcoSpan falcoSpan) {
        Map<String, String> mapInjectContextToMap;
        FalcoContainerSpan falcoContainerSpanBuildContainerOpenTrackSpan;
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
        if (dXWidgetNode instanceof DXTemplateWidgetNode) {
            boolean zOptimizePerformance = DXOpenTracerUtil.optimizePerformance();
            if (zOptimizePerformance) {
                mapInjectContextToMap = null;
            } else {
                mapInjectContextToMap = DXOpenTracerUtil.injectContextToMap(falcoSpan);
                if (mapInjectContextToMap == null && (dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode()) != null && (dXWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof DXTemplateWidgetNode)) {
                    mapInjectContextToMap = DXOpenTracerUtil.injectContextToMap(((DXTemplateWidgetNode) dXWidgetNodeQueryRootWidgetNode.getParentWidget()).getSpan());
                }
            }
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
            if (zOptimizePerformance || mapInjectContextToMap == null) {
                falcoContainerSpanBuildContainerOpenTrackSpan = null;
            } else {
                try {
                    falcoContainerSpanBuildContainerOpenTrackSpan = DXOpenTracerUtil.buildContainerOpenTrackSpan(mapInjectContextToMap, "DX", "renderTemplateTime");
                    try {
                        DXOpenTracerUtil.setTracerTag(falcoContainerSpanBuildContainerOpenTrackSpan, "deepCopyChildForTemplate", ((DXTemplateWidgetNode) dXWidgetNode).getName() + "_" + ((DXTemplateWidgetNode) dXWidgetNode).getVersion() + "_index_" + i);
                        dXRuntimeContextCloneWithWidgetNode.setOpenTracerSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
                    } catch (Throwable th) {
                        th = th;
                        th.getStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    falcoContainerSpanBuildContainerOpenTrackSpan = null;
                }
            }
            dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
            dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i);
            HashMap map = new HashMap();
            dXRuntimeContextCloneWithWidgetNode.setEnv(map);
            map.put("i", DXExprVar.ofInt(i));
            List<Object> list = this.dataSource;
            if (list instanceof JSONArray) {
                map.put("dataSource", DXExprVar.ofArray((JSONArray) list));
            } else if (dXRuntimeContextCloneWithWidgetNode.getDataProxy() != null) {
                List<Object> list2 = this.dataSource;
                if (list2 instanceof Object) {
                    map.put("dataSource", DXExprVar.ofJavaObject(list2));
                }
            }
            onDeepCopyChildForTemplate(dXRuntimeContextCloneWithWidgetNode, i);
            if (DXRecyclerTemplateUtil.getIfValue(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode)) {
                DXWidgetNode dXWidgetNodeDeepCopyChildNode = ((DXTemplateWidgetNode) dXWidgetNode).deepCopyChildNode(dXRuntimeContextCloneWithWidgetNode);
                ((DXTemplateWidgetNode) dXWidgetNodeDeepCopyChildNode).setSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
                dXWidgetNodeDeepCopyChildNode.setParentWidget(this);
                DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNodeDeepCopyChildNode;
                DXRecyclerTemplateUtil.processTemplateProperties(dXTemplateWidgetNode, i);
                return dXTemplateWidgetNode;
            }
        }
        return null;
    }

    private void parseTemplateWidgetNode(DXTemplateWidgetNode dXTemplateWidgetNode) {
        if (this.widgetNodeParser == null) {
            this.widgetNodeParser = new DXWidgetNodeParser();
        }
        this.widgetNodeParser.parseWidgetNodeAttrOnly(dXTemplateWidgetNode, true);
        if (TextUtils.isEmpty(dXTemplateWidgetNode.getSlotId())) {
            return;
        }
        dXTemplateWidgetNode.processContainsSlotIdTemplate();
    }

    public List<Object> getDataSource() {
        return this.dataSource;
    }

    public void trackError(int i, String str, String str2, String str3) {
        DXAppMonitor.trackerError(getDXRuntimeContext().getBizType(), getDXRuntimeContext().getDxTemplateItem(), DXMonitorConstant.DX_MONITOR_RECYCLER, DXMonitorConstant.DX_MONITOR_RECYCLER_ERROR, i, str);
    }

    public List<DXWidgetNode> getItemWidgetNodes() {
        return this.itemWidgetNodes;
    }

    public void setItemWidgetNodes(List<DXWidgetNode> list) {
        this.itemWidgetNodes = (ArrayList) list;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetUserDefinedListAttribute(long j, List<Object> list) {
        if (-5948810534719014123L == j) {
            this.dataSource = list;
            this.propertyInitFlag |= 2;
        } else {
            super.onSetUserDefinedListAttribute(j, list);
        }
    }
}
