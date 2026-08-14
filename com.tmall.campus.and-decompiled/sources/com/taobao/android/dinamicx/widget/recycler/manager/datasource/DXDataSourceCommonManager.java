package com.taobao.android.dinamicx.widget.recycler.manager.datasource;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.dinamicx.DXRecyclerEmptyLayout;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.monitor.opentracer.DXOpenTracerUtil;
import com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.manager.DXRecyclerTemplateUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataSourceCommonManager extends DXDataSourceBaseManager {
    private int header;

    public DXDataSourceCommonManager() {
        this.header = 0;
    }

    public DXDataSourceCommonManager(DXDataSourceLruManager dXDataSourceLruManager) {
        super(dXDataSourceLruManager);
        this.header = 0;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager
    public DXWidgetNode generateItemWithData(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, @NonNull Object obj, List<Object> list, List<DXWidgetNode> list2, int i, FalcoSpan falcoSpan) {
        DXTemplateWidgetNode dXTemplateWidgetNodeDeepCopyChildForTemplate = null;
        if (list2 != null && !list2.isEmpty()) {
            for (int i2 = this.header; i2 < list2.size() && (dXTemplateWidgetNodeDeepCopyChildForTemplate = deepCopyChildForTemplate(dXAbsContainerBaseLayout, list2.get(i2), obj, list, i, falcoSpan, false)) == null; i2++) {
            }
        }
        if (dXTemplateWidgetNodeDeepCopyChildForTemplate != null) {
            return dXTemplateWidgetNodeDeepCopyChildForTemplate;
        }
        DXRecyclerEmptyLayout dXRecyclerEmptyLayout = new DXRecyclerEmptyLayout();
        dXRecyclerEmptyLayout.setDXRuntimeContext(dXAbsContainerBaseLayout.getDXRuntimeContext().cloneWithWidgetNode(dXAbsContainerBaseLayout));
        dXRecyclerEmptyLayout.setVisibility(2);
        return dXRecyclerEmptyLayout;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager
    public ArrayList<DXWidgetNode> generateWidgetNodeByData(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, List<Object> list, List<DXWidgetNode> list2, int i, int i2, FalcoSpan falcoSpan) {
        ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
        if (list2 != null && !list2.isEmpty() && list != null && !list.isEmpty()) {
            for (int i3 = i; i3 < i2; i3++) {
                Object obj = list.get(i3);
                DXTemplateWidgetNode dXTemplateWidgetNodeDeepCopyChildForTemplate = null;
                for (int i4 = this.header; i4 < list2.size() && (dXTemplateWidgetNodeDeepCopyChildForTemplate = deepCopyChildForTemplate(dXAbsContainerBaseLayout, list2.get(i4), obj, list, i3, falcoSpan, false)) == null; i4++) {
                }
                if (dXTemplateWidgetNodeDeepCopyChildForTemplate == null) {
                    DXRecyclerEmptyLayout dXRecyclerEmptyLayout = new DXRecyclerEmptyLayout();
                    dXRecyclerEmptyLayout.setDXRuntimeContext(dXAbsContainerBaseLayout.getDXRuntimeContext().cloneWithWidgetNode(dXRecyclerEmptyLayout));
                    dXRecyclerEmptyLayout.setVisibility(2);
                    arrayList.add(dXRecyclerEmptyLayout);
                } else {
                    arrayList.add(dXTemplateWidgetNodeDeepCopyChildForTemplate);
                }
            }
        }
        return arrayList;
    }

    public DXWidgetNode generateHeaderByData(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, JSONObject jSONObject, List<DXWidgetNode> list, FalcoSpan falcoSpan, boolean z) {
        new ArrayList();
        if (list == null || list.isEmpty() || jSONObject == null) {
            return null;
        }
        return deepCopyChildForHeader(dXAbsContainerBaseLayout, list.get(0), jSONObject, falcoSpan, z);
    }

    public DXTemplateWidgetNode deepCopyChildForHeader(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, DXWidgetNode dXWidgetNode, JSONObject jSONObject, FalcoSpan falcoSpan, boolean z) {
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
                } catch (Throwable th) {
                    th = th;
                    falcoContainerSpanBuildContainerOpenTrackSpan = null;
                }
                try {
                    DXOpenTracerUtil.setTracerTag(falcoContainerSpanBuildContainerOpenTrackSpan, "deepCopyChildForHeader", ((DXTemplateWidgetNode) dXWidgetNode).getName() + "_" + ((DXTemplateWidgetNode) dXWidgetNode).getVersion());
                    dXRuntimeContextCloneWithWidgetNode.setOpenTracerSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
                } catch (Throwable th2) {
                    th = th2;
                    th.getStackTrace();
                }
            }
            dXRuntimeContextCloneWithWidgetNode.setSubData(jSONObject);
            dXRuntimeContextCloneWithWidgetNode.setData(jSONObject);
            dXRuntimeContextCloneWithWidgetNode.bindBase(dXAbsContainerBaseLayout.getDXRuntimeContext());
            if (z || DXRecyclerTemplateUtil.getIfValue(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode)) {
                DXWidgetNode dXWidgetNodeDeepCopyChildNode = ((DXTemplateWidgetNode) dXWidgetNode).deepCopyChildNode(dXRuntimeContextCloneWithWidgetNode);
                ((DXTemplateWidgetNode) dXWidgetNodeDeepCopyChildNode).setSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
                dXWidgetNodeDeepCopyChildNode.setParentWidget(dXAbsContainerBaseLayout);
                DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNodeDeepCopyChildNode;
                DXRecyclerTemplateUtil.processTemplateProperties(dXTemplateWidgetNode, 0);
                return dXTemplateWidgetNode;
            }
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager
    public int getHeader() {
        return this.header;
    }

    public void setHeader(int i) {
        if (i > 0) {
            this.header = 1;
        } else {
            this.header = 0;
        }
    }
}
