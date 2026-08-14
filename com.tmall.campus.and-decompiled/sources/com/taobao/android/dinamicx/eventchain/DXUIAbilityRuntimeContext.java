package com.taobao.android.dinamicx.eventchain;

import com.taobao.android.abilitykit.AKFullTracingRuntimeContext;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class DXUIAbilityRuntimeContext extends AKFullTracingRuntimeContext {
    private WeakReference<DXRootView> rootViewWeakReference;
    private WeakReference<DXWidgetNode> widgetNodeWeakReference;

    public DXRuntimeContext getDXRootViewRuntimeContext() {
        DXWidgetNode expandWidgetNode;
        DXRootView dXRootView = getDXRootView();
        if (dXRootView == null || (expandWidgetNode = dXRootView.getExpandWidgetNode()) == null) {
            return null;
        }
        return expandWidgetNode.getDXRuntimeContext();
    }

    public DXRootView getDXRootView() {
        WeakReference<DXRootView> weakReference = this.rootViewWeakReference;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.rootViewWeakReference.get();
    }

    public void setDXRootView(DXRootView dXRootView) {
        this.rootViewWeakReference = new WeakReference<>(dXRootView);
    }

    public DXWidgetNode getWidgetNode() {
        WeakReference<DXWidgetNode> weakReference = this.widgetNodeWeakReference;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.widgetNodeWeakReference.get();
    }

    public void setWidgetNode(DXWidgetNode dXWidgetNode) {
        this.widgetNodeWeakReference = new WeakReference<>(dXWidgetNode);
    }
}
