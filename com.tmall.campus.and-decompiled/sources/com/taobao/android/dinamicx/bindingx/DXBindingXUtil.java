package com.taobao.android.dinamicx.bindingx;

import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXBindingXUtil {
    public static DXWidgetNode queryRootWidget(DXWidgetNode dXWidgetNode) {
        return dXWidgetNode.getParentWidget() == null ? dXWidgetNode : queryRootWidget(dXWidgetNode.getParentWidget());
    }

    public static boolean checkRootViewIsReuse(DXWidgetNode dXWidgetNode) {
        DXWidgetNode dXWidgetNodeQueryRootWidget = queryRootWidget(dXWidgetNode);
        DXRootView rootView = (dXWidgetNode == null || dXWidgetNode.getDXRuntimeContext() == null) ? null : dXWidgetNode.getDXRuntimeContext().getRootView();
        return rootView == null || rootView.getExpandWidgetNode() != dXWidgetNodeQueryRootWidget;
    }
}
