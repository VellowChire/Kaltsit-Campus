package com.taobao.android.dinamicx.widget.recycler.manager.datasource;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.dinamicx.DXRecyclerEmptyLayout;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout;
import com.taobao.android.dinamicx.widget.DXSectionLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.manager.DXRecyclerTemplateUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataSourceOneDimManager extends DXDataSourceBaseManager {
    Map<Integer, Integer> cellIdToSectionId;
    List copiedDataSource;
    List<Object> originDataSource;
    Map<Integer, List<Integer>> sectionIdToCellId;

    public DXDataSourceOneDimManager() {
        this(null);
    }

    public DXDataSourceOneDimManager(DXDataSourceLruManager dXDataSourceLruManager) {
        super(dXDataSourceLruManager);
        this.copiedDataSource = new JSONArray();
        this.cellIdToSectionId = new HashMap();
        this.sectionIdToCellId = new HashMap();
    }

    public List<DXTemplateWidgetNode> deepCopyChildForSection(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, DXWidgetNode dXWidgetNode, Object obj, List<Object> list, int i, int i2, FalcoSpan falcoSpan) {
        DXTemplateWidgetNode dXTemplateWidgetNodeDeepCopyChildForTemplate;
        if (dXWidgetNode instanceof DXSectionLayout) {
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
            dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
            dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i);
            HashMap map = new HashMap();
            dXRuntimeContextCloneWithWidgetNode.setEnv(map);
            map.put("i", DXExprVar.ofInt(i));
            if (list instanceof JSONArray) {
                map.put("dataSource", DXExprVar.ofArray((JSONArray) list));
            } else if (dXRuntimeContextCloneWithWidgetNode.getDataProxy() != null && (list instanceof Object)) {
                map.put("dataSource", DXExprVar.ofJavaObject(list));
            }
            if (!DXRecyclerTemplateUtil.getIfValue(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode) || dXWidgetNode.getChildrenCount() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int i3 = i2;
            for (DXWidgetNode dXWidgetNode2 : dXWidgetNode.getChildren()) {
                if ((dXWidgetNode2 instanceof DXTemplateWidgetNode) && (dXTemplateWidgetNodeDeepCopyChildForTemplate = deepCopyChildForTemplate(dXAbsContainerBaseLayout, dXWidgetNode2, obj, list, i3, falcoSpan, true)) != null) {
                    this.copiedDataSource.add(obj);
                    putIndex(i, i3);
                    i3++;
                    arrayList.add(dXTemplateWidgetNodeDeepCopyChildForTemplate);
                }
            }
            return arrayList;
        }
        return null;
    }

    private void putIndex(int i, int i2) {
        List<Integer> arrayList = this.sectionIdToCellId.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sectionIdToCellId.put(Integer.valueOf(i), arrayList);
        }
        if (arrayList.indexOf(Integer.valueOf(i2)) == -1) {
            arrayList.add(Integer.valueOf(i2));
        }
        this.cellIdToSectionId.put(Integer.valueOf(i2), Integer.valueOf(i));
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager
    public List<DXWidgetNode> generateSectionItemWithData(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, @NonNull JSONObject jSONObject, List<Object> list, List<DXWidgetNode> list2, int i, int i2, FalcoSpan falcoSpan) {
        List<DXTemplateWidgetNode> listDeepCopyChildForSection = null;
        for (int i3 = 0; i3 < list2.size(); i3++) {
            listDeepCopyChildForSection = deepCopyChildForSection(dXAbsContainerBaseLayout, list2.get(i3), jSONObject, list, i, i2, falcoSpan);
            if (listDeepCopyChildForSection != null && listDeepCopyChildForSection.size() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(listDeepCopyChildForSection);
                return arrayList;
            }
        }
        if (listDeepCopyChildForSection != null) {
            return null;
        }
        DXRecyclerEmptyLayout dXRecyclerEmptyLayout = new DXRecyclerEmptyLayout();
        dXRecyclerEmptyLayout.setDXRuntimeContext(dXAbsContainerBaseLayout.getDXRuntimeContext().cloneWithWidgetNode(dXRecyclerEmptyLayout));
        dXRecyclerEmptyLayout.setVisibility(2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(dXRecyclerEmptyLayout);
        return arrayList2;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager
    public ArrayList<DXWidgetNode> generateWidgetNodeByData(DXAbsContainerBaseLayout dXAbsContainerBaseLayout, List<Object> list, List<DXWidgetNode> list2, int i, int i2, FalcoSpan falcoSpan) {
        this.originDataSource = list;
        ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
        if (list2 != null && !list2.isEmpty() && list != null && !list.isEmpty()) {
            for (int i3 = i; i3 < i2; i3++) {
                Object obj = list.get(i3);
                int size = this.copiedDataSource.size();
                List<DXTemplateWidgetNode> listDeepCopyChildForSection = null;
                int i4 = 0;
                while (i4 < list2.size()) {
                    int i5 = i4;
                    listDeepCopyChildForSection = deepCopyChildForSection(dXAbsContainerBaseLayout, list2.get(i4), obj, list, i3, size, falcoSpan);
                    if (listDeepCopyChildForSection != null) {
                        break;
                    }
                    i4 = i5 + 1;
                }
                if (listDeepCopyChildForSection == null || listDeepCopyChildForSection.size() == 0) {
                    DXRecyclerEmptyLayout dXRecyclerEmptyLayout = new DXRecyclerEmptyLayout();
                    dXRecyclerEmptyLayout.setDXRuntimeContext(dXAbsContainerBaseLayout.getDXRuntimeContext().cloneWithWidgetNode(dXRecyclerEmptyLayout));
                    dXRecyclerEmptyLayout.setVisibility(2);
                    arrayList.add(dXRecyclerEmptyLayout);
                    this.copiedDataSource.add(list);
                } else {
                    arrayList.addAll(listDeepCopyChildForSection);
                }
            }
        }
        return arrayList;
    }
}
