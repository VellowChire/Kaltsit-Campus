package com.taobao.android.dinamicx.muise;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRenderPipeline;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXViewPager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXWidgetUtil {
    public static void render(JSONObject jSONObject, DXWidgetNode dXWidgetNode, boolean z) throws Throwable {
        DXRuntimeContext dXRuntimeContext;
        if (dXWidgetNode == null) {
            return;
        }
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode();
        if (dXWidgetNodeQueryRootWidgetNode != null && (dXRuntimeContext = dXWidgetNodeQueryRootWidgetNode.getDXRuntimeContext()) != null) {
            JSONObject data = dXRuntimeContext.getData();
            if (data != null) {
                data.clear();
                if (jSONObject != null) {
                    data.putAll(jSONObject);
                }
            } else {
                dXRuntimeContext.setData(jSONObject);
            }
        }
        if (!z) {
            dXWidgetNode = dXWidgetNodeQueryRootWidgetNode;
        }
        renderTemplate(dXWidgetNode, dXWidgetNodeQueryRootWidgetNode, z);
    }

    public static void refresh(JSONObject jSONObject, DXWidgetNode dXWidgetNode, boolean z) throws Throwable {
        DXRuntimeContext dXRuntimeContext;
        if (dXWidgetNode == null || jSONObject == null) {
            return;
        }
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode();
        if (dXWidgetNodeQueryRootWidgetNode != null && (dXRuntimeContext = dXWidgetNodeQueryRootWidgetNode.getDXRuntimeContext()) != null) {
            JSONObject data = dXRuntimeContext.getData();
            if (data != null) {
                for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
                    if (entry != null) {
                        data.put(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                dXRuntimeContext.setData(jSONObject);
            }
        }
        if (!z) {
            dXWidgetNode = dXWidgetNodeQueryRootWidgetNode;
        }
        renderTemplate(dXWidgetNode, dXWidgetNodeQueryRootWidgetNode, z);
    }

    private static void renderTemplate(DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2, boolean z) throws Throwable {
        DXRuntimeContext dXRuntimeContext;
        if (dXWidgetNode == null || dXWidgetNode2 == null || (dXRuntimeContext = dXWidgetNode.getDXRuntimeContext()) == null) {
            return;
        }
        if (dXWidgetNode2.getParentWidget() instanceof DXTemplateWidgetNode) {
            DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNode2.getParentWidget();
            dXTemplateWidgetNode.updateRefreshType(1);
            clearInitFlag(dXTemplateWidgetNode, z);
            for (DXWidgetNode parentWidget = dXTemplateWidgetNode; parentWidget.getParentWidget() != null; parentWidget = parentWidget.getParentWidget()) {
                if (parentWidget.getParentWidget() instanceof DXRecyclerLayout) {
                    ((DXRecyclerLayout) parentWidget.getParentWidget()).updateItem(dXTemplateWidgetNode);
                    return;
                }
            }
            return;
        }
        DXWidgetNode dXWidgetNodeClearInitFlagForParent = clearInitFlagForParent(dXWidgetNode, z);
        clearInitFlag(dXWidgetNode, z);
        renderWidget(dXWidgetNodeClearInitFlagForParent, dXRuntimeContext.getRootView(), dXRuntimeContext);
    }

    public static DXWidgetNode clearInitFlagForParent(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null) {
            return null;
        }
        DXWidgetNode parentWidget = dXWidgetNode.getParentWidget();
        if (parentWidget == null) {
            if (z) {
                dXWidgetNode.updateRefreshType(1);
            }
            return dXWidgetNode;
        }
        parentWidget.setStatFlag(16384);
        parentWidget.unsetStatFlag(8);
        parentWidget.unsetStatFlag(32);
        return clearInitFlagForParent(parentWidget, z);
    }

    public static void clearInitFlag(DXWidgetNode dXWidgetNode, boolean z) {
        DXLayout dXLayout;
        List<DXWidgetNode> originItems;
        if (dXWidgetNode == null) {
            return;
        }
        dXWidgetNode.setVisibility(0);
        dXWidgetNode.unsetStatFlag(2);
        dXWidgetNode.setStatFlag(1);
        dXWidgetNode.setStatFlag(4);
        dXWidgetNode.setStatFlag(256);
        dXWidgetNode.unsetStatFlag(2048);
        dXWidgetNode.unsetStatFlag(4096);
        if (!z) {
            dXWidgetNode.setStatFlag(16384);
            dXWidgetNode.unsetStatFlag(4);
            dXWidgetNode.unsetStatFlag(32);
        }
        if ((dXWidgetNode instanceof DXLayout) && (originItems = (dXLayout = (DXLayout) dXWidgetNode).getOriginItems()) != null && !originItems.isEmpty() && (dXWidgetNode.getChildren() == null || dXWidgetNode.getChildren().isEmpty() || (dXLayout.isHandleListData() && dXLayout.getListData() != null && !dXLayout.getListData().isEmpty()))) {
            dXWidgetNode.removeAllChild();
            Iterator<DXWidgetNode> it = originItems.iterator();
            while (it.hasNext()) {
                dXWidgetNode.addChild(it.next(), false);
            }
        }
        for (int i = 0; i < dXWidgetNode.getChildrenCount(); i++) {
            clearInitFlag(dXWidgetNode.getChildAt(i), z);
        }
    }

    private static void renderWidget(DXWidgetNode dXWidgetNode, DXRootView dXRootView, DXRuntimeContext dXRuntimeContext) throws Throwable {
        DXRenderPipeline dxRenderPipeline;
        if (dXWidgetNode == null || dXRuntimeContext == null || dXRootView == null || (dxRenderPipeline = dXRuntimeContext.getDxRenderPipeline()) == null) {
            return;
        }
        dxRenderPipeline.renderWidget(dXWidgetNode, dXRootView.getFlattenWidgetNode(), dXRootView, dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode), new DXRenderOptions.Builder().withIsControlEvent(true).withFromStage(2).withToStage(9).withWidthSpec(dXRuntimeContext.getRootWidthSpec()).withHeightSpec(dXRuntimeContext.getRootHeightSpec()).build());
    }

    public static JSONArray getMethods(DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
        if (dXRuntimeContext == null || dXRuntimeContext.getWidgetNode() == null || (dXWidgetNodeQueryRootWidgetNode = dXRuntimeContext.getWidgetNode().queryRootWidgetNode()) == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        parseRefFromWidgetNode(dXWidgetNodeQueryRootWidgetNode, jSONArray);
        return jSONArray;
    }

    private static void parseRefFromWidgetNode(DXWidgetNode dXWidgetNode, JSONArray jSONArray) {
        List<DXWidgetNode> children;
        if (dXWidgetNode != null) {
            String ref = dXWidgetNode.getRef();
            JSONArray jSONArrayExportMethods = dXWidgetNode.exportMethods();
            if (!TextUtils.isEmpty(ref)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AtomString.ATOM_EXT_ref, (Object) ref);
                if (jSONArrayExportMethods == null) {
                    jSONArrayExportMethods = new JSONArray();
                }
                jSONObject.put("methods", (Object) jSONArrayExportMethods);
                jSONArray.add(jSONObject);
            }
            if (dXWidgetNode instanceof DXViewPager) {
                children = ((DXViewPager) dXWidgetNode).getItemWidgetNodes();
            } else {
                children = dXWidgetNode.getChildren();
            }
            if (children != null) {
                Iterator<DXWidgetNode> it = children.iterator();
                while (it.hasNext()) {
                    parseRefFromWidgetNode(it.next(), jSONArray);
                }
            }
        }
    }
}
