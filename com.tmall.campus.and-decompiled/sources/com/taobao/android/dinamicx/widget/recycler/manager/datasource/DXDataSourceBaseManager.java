package com.taobao.android.dinamicx.widget.recycler.manager.datasource;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.dinamicx.DXLowMemoryComponentCallback;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXWidgetNodeParser;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.opentracer.DXOpenTracerUtil;
import com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.manager.DXRecyclerTemplateUtil;
import com.taobao.android.dinamicx_v4.parser.DXNodeParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataSourceBaseManager implements IDXDataSourceManager, DXLowMemoryComponentCallback.LowMemoryListener {
    private List<Object> dataSource;
    protected DXDataSourceLruManager dataSourceLruManager;
    private List<DXWidgetNode> itemWidgetNodes;
    private DXNodeParser nodeParserV4;
    private Map<Integer, DXDataSourceModel> viewModels;
    protected DXWidgetNodeParser widgetNodeParser;

    public DXWidgetNode generateItemWithData(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, @NonNull Object obj, List<Object> list, List<DXWidgetNode> list2, int i, FalcoSpan falcoSpan) {
        return null;
    }

    public List<DXWidgetNode> generateSectionItemWithData(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, @NonNull JSONObject jSONObject, List<Object> list, List<DXWidgetNode> list2, int i, int i2, FalcoSpan falcoSpan) {
        return null;
    }

    public ArrayList<DXWidgetNode> generateWidgetNodeByData(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, List<Object> list, List<DXWidgetNode> list2, int i, int i2, FalcoSpan falcoSpan) {
        return null;
    }

    public int getHeader() {
        return 0;
    }

    public DXDataSourceBaseManager() {
        this(null);
    }

    public DXDataSourceBaseManager(DXDataSourceLruManager dXDataSourceLruManager) {
        this.dataSourceLruManager = dXDataSourceLruManager;
        registerLowMemoryListener();
    }

    public DXTemplateWidgetNode deepCopyChildForTemplate(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, DXWidgetNode dXWidgetNode, Object obj, List<Object> list, int i, FalcoSpan falcoSpan, boolean z) {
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
            dXRuntimeContextCloneWithWidgetNode.bindBase(dXAbsContainerBaseLayout.getDXRuntimeContext());
            HashMap map = new HashMap();
            dXRuntimeContextCloneWithWidgetNode.setEnv(map);
            map.put("i", DXExprVar.ofInt(i));
            if (list instanceof JSONArray) {
                map.put("dataSource", DXExprVar.ofArray((JSONArray) list));
            } else if (dXRuntimeContextCloneWithWidgetNode.getDataProxy() != null && (list instanceof Object)) {
                map.put("dataSource", DXExprVar.ofJavaObject(list));
            }
            if (z || DXRecyclerTemplateUtil.getIfValue(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode)) {
                DXWidgetNode dXWidgetNodeDeepCopyChildNode = ((DXTemplateWidgetNode) dXWidgetNode).deepCopyChildNode(dXRuntimeContextCloneWithWidgetNode);
                ((DXTemplateWidgetNode) dXWidgetNodeDeepCopyChildNode).setSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
                dXWidgetNodeDeepCopyChildNode.setParentWidget(dXAbsContainerBaseLayout);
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

    private void parseTemplateWidgetNodeV4(DXTemplateWidgetNode dXTemplateWidgetNode) {
        if (this.nodeParserV4 == null) {
            this.nodeParserV4 = new DXNodeParser();
        }
        this.nodeParserV4.processProperties(dXTemplateWidgetNode);
        this.nodeParserV4.processFlag(dXTemplateWidgetNode, true);
        if (!TextUtils.isEmpty(dXTemplateWidgetNode.getSlotId())) {
            throw new RuntimeException("slot 相关的还未处理");
        }
    }

    public List<DXWidgetNode> getItemWidgetNodes() {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.getItemWidgetNodes();
        }
        return this.itemWidgetNodes;
    }

    public void setItemWidgetNodes(List<DXWidgetNode> list) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            dXDataSourceLruManager.setItemWidgetNodes(list);
        } else {
            this.itemWidgetNodes = list;
        }
    }

    public List<Object> getDataSource() {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.getDataSource();
        }
        return this.dataSource;
    }

    public void setDataSource(List<Object> list) {
        if (getDataSource() != list) {
            this.viewModels = new HashMap();
        }
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            dXDataSourceLruManager.setDataSource(list);
        } else {
            this.dataSource = list;
        }
    }

    @Nullable
    public DXDataSourceModel getViewModel(int i) {
        if (getDataSource() == null || this.viewModels == null || i < 0 || i > r0.size() - 1) {
            return null;
        }
        if (this.viewModels.get(Integer.valueOf(i)) == null) {
            this.viewModels.put(Integer.valueOf(i), new DXDataSourceModel());
        }
        return this.viewModels.get(Integer.valueOf(i));
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public DXWidgetNode getItem(int i) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.getItem(i);
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.itemWidgetNodes.get(i);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public void addItem(DXWidgetNode dXWidgetNode) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            dXDataSourceLruManager.addItem(dXWidgetNode);
            return;
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list != null) {
            list.add(dXWidgetNode);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public void addItem(int i, DXWidgetNode dXWidgetNode) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            dXDataSourceLruManager.addItem(i, dXWidgetNode);
            return;
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list != null) {
            if (i < 0 || i > list.size()) {
                DXRemoteLog.remoteLoge("DXRecyclerLayout appendItem indexOutOfBounds: " + i + " size: " + this.itemWidgetNodes.size());
            }
            this.itemWidgetNodes.add(i, dXWidgetNode);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public boolean addWidgetNodeOnly(int i, DXWidgetNode dXWidgetNode) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.addWidgetNodeOnly(i, dXWidgetNode);
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list == null || i < 0 || i > list.size()) {
            return false;
        }
        this.itemWidgetNodes.add(i, dXWidgetNode);
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public void addAllItem(int i, Collection<DXWidgetNode> collection) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            dXDataSourceLruManager.addAllItem(i, collection);
            return;
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list != null) {
            list.addAll(i, collection);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public int indexOfItem(DXWidgetNode dXWidgetNode) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.indexOfItem(dXWidgetNode);
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list == null) {
            return -1;
        }
        return list.indexOf(dXWidgetNode);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public DXWidgetNode removeItem(int i) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.removeItem(i);
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list == null) {
            return null;
        }
        return list.remove(i);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public boolean isItemsEmpty() {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.isItemsEmpty();
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list == null) {
            return true;
        }
        return list.isEmpty();
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public boolean isItemsNull() {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.isItemsNull();
        }
        return this.itemWidgetNodes == null;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public int getItemSize() {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.getItemSize();
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public int getRealCount() {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            return dXDataSourceLruManager.getRealCount();
        }
        List<Object> list = this.dataSource;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.dataSource.size();
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public void setItem(int i, DXWidgetNode dXWidgetNode) {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            dXDataSourceLruManager.setItem(i, dXWidgetNode);
            return;
        }
        List<DXWidgetNode> list = this.itemWidgetNodes;
        if (list != null) {
            list.set(i, dXWidgetNode);
        }
    }

    public void clearWidgetsCache() {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            dXDataSourceLruManager.clearWidgetsCache();
        }
    }

    @Override // com.taobao.android.dinamicx.DXLowMemoryComponentCallback.LowMemoryListener
    public void onLowMemory() {
        DXDataSourceLruManager dXDataSourceLruManager = this.dataSourceLruManager;
        if (dXDataSourceLruManager != null) {
            dXDataSourceLruManager.clearWidgetsCache();
        }
    }

    @Override // com.taobao.android.dinamicx.DXLowMemoryComponentCallback.LowMemoryListener
    @Nullable
    public String getMemoryInfo() {
        if (!DinamicXEngine.isDebug() || this.dataSourceLruManager == null) {
            return null;
        }
        return " RecyclerLayout lruCacheSize: " + this.dataSourceLruManager.getItemSize();
    }

    public void registerLowMemoryListener() {
        DinamicXEngine.registerLowMemoryListener(this);
    }
}
