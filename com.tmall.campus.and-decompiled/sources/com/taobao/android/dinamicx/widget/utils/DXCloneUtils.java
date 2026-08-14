package com.taobao.android.dinamicx.widget.utils;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXCloneUtils {
    public static DXWidgetNode deepCloneWithRuntimeContext(DXRuntimeContext dXRuntimeContext, DXWidgetNode dXWidgetNode) {
        DXWidgetNode dXWidgetNode2;
        if (dXWidgetNode == null || (dXWidgetNode2 = (DXWidgetNode) shallowCloneWithCopyOldContext(dXRuntimeContext, dXWidgetNode, true)) == null) {
            return null;
        }
        if (dXWidgetNode.getChildren() != null) {
            dXWidgetNode2.removeAllChild();
            for (int i = 0; i < dXWidgetNode.getChildren().size(); i++) {
                dXWidgetNode2.addChild(deepCloneWithRuntimeContext(dXRuntimeContext, dXWidgetNode.getChildren().get(i)), false);
            }
        }
        return dXWidgetNode2;
    }

    public static Object shallowCloneWithCopyOldContext(DXRuntimeContext dXRuntimeContext, DXWidgetNode dXWidgetNode, boolean z) {
        DXWidgetNode dXWidgetNodeBuild;
        if (dXWidgetNode == null || (dXWidgetNodeBuild = dXWidgetNode.build(null)) == null) {
            return null;
        }
        if (dXWidgetNode.getDXRuntimeContext() != null) {
            dXWidgetNodeBuild.setDXRuntimeContext(dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNodeBuild));
        } else if (dXRuntimeContext != null) {
            dXWidgetNodeBuild.setDXRuntimeContext(dXRuntimeContext.cloneWithWidgetNode(dXWidgetNodeBuild));
        }
        dXWidgetNodeBuild.onClone(dXWidgetNode, z);
        return dXWidgetNodeBuild;
    }
}
