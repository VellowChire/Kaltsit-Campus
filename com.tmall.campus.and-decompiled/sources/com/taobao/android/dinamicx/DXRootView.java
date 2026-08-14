package com.taobao.android.dinamicx;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.bindingx.DXBindingXManager;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXMsgCenterEvent;
import com.taobao.android.dinamicx.expression.event.DXViewAppearEvent;
import com.taobao.android.dinamicx.expression.event.DXViewDisappearEvent;
import com.taobao.android.dinamicx.model.DXPools;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.nested.DXNestedScrollerView;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class DXRootView extends DXNativeFrameLayout implements DXPools.DXPoolItem {
    List<DXWidgetNode> animationWidgets;
    WeakReference<DXBindingXManager> bindingXManagerWeakReference;
    JSONObject data;
    DXNestedScrollerView dxNestedScrollerView;
    Map<Integer, DXNestedScrollerView> dxNestedScrollerViewMap;
    DXTemplateItem dxTemplateItem;
    boolean isRendering;
    int parentHeightSpec;
    int parentWidthSpec;
    private Stack<DXPendingRenderInfo> pendingRenderInfoStack;
    private Map<String, String> perfromTrackData;
    private int position;
    DXRootViewLifeCycle rootViewLifeCycle;

    public DXRootView(@NonNull Context context) {
        super(context);
    }

    public DXRootView(@NonNull Context context, DXWidgetNode dXWidgetNode) {
        super(context);
        setExpandWidgetNode(dXWidgetNode);
    }

    public void setMeasureDimension(int i, int i2) {
        setMeasuredDimension(i, i2);
    }

    public DXTemplateItem getDxTemplateItem() {
        return this.dxTemplateItem;
    }

    public void setDxTemplateItem(DXTemplateItem dXTemplateItem) {
        this.dxTemplateItem = dXTemplateItem;
    }

    public JSONObject getData() {
        return this.data;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public DXWidgetNode getExpandWidgetNode() {
        Object tag = getTag(DXPublicConstant.TAG_EXPANDED_WIDGET_ON_VIEW);
        if (tag instanceof DXWidgetNode) {
            return (DXWidgetNode) tag;
        }
        return null;
    }

    public void setExpandWidgetNode(DXWidgetNode dXWidgetNode) {
        setTag(DXPublicConstant.TAG_EXPANDED_WIDGET_ON_VIEW, dXWidgetNode);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public DXWidgetNode getFlattenWidgetNode() {
        if (!DXABGlobalManager.isOpenFlattenOpt()) {
            return DXUtils.getNodeFromTagWidgetNodeOnView(this);
        }
        return DXUtils.getNodeFromTagWidgetNodeOnView(this);
    }

    public void setFlattenWidgetNode(DXWidgetNode dXWidgetNode) {
        DXUtils.setTagWidgetNodeOnView(this, dXWidgetNode);
    }

    public DXBindingXManager getBindingXManager() {
        WeakReference<DXBindingXManager> weakReference = this.bindingXManagerWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setBindingXManagerWeakReference(DXBindingXManager dXBindingXManager) {
        this.bindingXManagerWeakReference = new WeakReference<>(dXBindingXManager);
    }

    public void postMessage(Object obj) {
        JSONObject jSONObject;
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj;
                String string = jSONObject2.getString("type");
                if (DXMsgConstant.DX_MSG_TYPE_BNDX.equalsIgnoreCase(string) && getBindingXManager() != null) {
                    getBindingXManager().processDXMsg(this, jSONObject2);
                } else {
                    DXWidgetNode expandWidgetNode = getExpandWidgetNode();
                    if (expandWidgetNode == null || (jSONObject = jSONObject2.getJSONObject("params")) == null) {
                        return;
                    }
                    String string2 = jSONObject.getString(DXMsgConstant.DX_MSG_TARGET_ID);
                    DXMsgCenterEvent dXMsgCenterEvent = new DXMsgCenterEvent(DXHashConstant.DX_VIEW_EVENT_ON_MSG_CENTER_EVENT);
                    dXMsgCenterEvent.setParams(jSONObject);
                    dXMsgCenterEvent.setTargetId(string2);
                    dXMsgCenterEvent.setType(string);
                    DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode.queryWidgetNodeByUserId(string2);
                    if (dXWidgetNodeQueryWidgetNodeByUserId != null && dXWidgetNodeQueryWidgetNodeByUserId.getReferenceNode() != null) {
                        dXWidgetNodeQueryWidgetNodeByUserId.postEvent(dXMsgCenterEvent);
                    } else {
                        expandWidgetNode.sendBroadcastEvent(dXMsgCenterEvent);
                    }
                }
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            String str = getBindingXManager() != null ? getBindingXManager().bizType : null;
            if (TextUtils.isEmpty(str)) {
                str = "dinamicx";
            }
            DXAppMonitor.trackerError(str, null, DXMonitorConstant.DX_MONITOR_BINDINGX, DXMonitorConstant.DX_BINDINGX_CRASH, DXError.BINDINGX_POST_MSG_CRASH, DXExceptionUtil.getStackTrace(th));
        }
    }

    public void onRootViewAppear(int i) {
        DXTraceUtil.beginSection("RootView#onRootViewAppear");
        DXViewAppearEvent dXViewAppearEvent = new DXViewAppearEvent(DXHashConstant.DX_VIEW_EVENT_ON_APPEAR);
        dXViewAppearEvent.setItemIndex(i);
        DXWidgetNode expandWidgetNode = getExpandWidgetNode();
        if (expandWidgetNode == null) {
            return;
        }
        expandWidgetNode.sendBroadcastEvent(dXViewAppearEvent);
        DXTraceUtil.endSection();
    }

    public void onRootViewDisappear(int i) {
        DXTraceUtil.beginSection("RootView#onRootViewDisappear");
        DXViewDisappearEvent dXViewDisappearEvent = new DXViewDisappearEvent(DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR);
        dXViewDisappearEvent.setItemIndex(i);
        DXWidgetNode expandWidgetNode = getExpandWidgetNode();
        if (expandWidgetNode == null) {
            return;
        }
        expandWidgetNode.sendBroadcastEvent(dXViewDisappearEvent);
        DXTraceUtil.endSection();
    }

    public void registerDXRootViewLifeCycle(DXRootViewLifeCycle dXRootViewLifeCycle) {
        this.rootViewLifeCycle = dXRootViewLifeCycle;
    }

    public boolean hasDXRootViewLifeCycle() {
        return this.rootViewLifeCycle != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchWindowVisibilityChanged(int i) {
        try {
            super.dispatchWindowVisibilityChanged(i);
            DXRootViewLifeCycle dXRootViewLifeCycle = this.rootViewLifeCycle;
            if (dXRootViewLifeCycle != null) {
                dXRootViewLifeCycle.dispatchWindowVisibilityChanged(this, i);
            }
        } catch (Throwable th) {
            trackError(DXError.DX_NATIVE_CRASH_7, th);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        try {
            super.onWindowVisibilityChanged(i);
            DXRootViewLifeCycle dXRootViewLifeCycle = this.rootViewLifeCycle;
            if (dXRootViewLifeCycle != null) {
                dXRootViewLifeCycle.onWindowVisibilityChanged(this, i);
            }
        } catch (Throwable th) {
            trackError(DXError.DX_NATIVE_CRASH_8, th);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        try {
            super.onVisibilityChanged(view, i);
            DXRootViewLifeCycle dXRootViewLifeCycle = this.rootViewLifeCycle;
            if (dXRootViewLifeCycle != null) {
                dXRootViewLifeCycle.onVisibilityChanged(view, i);
            }
        } catch (Throwable th) {
            trackError(DXError.DX_NATIVE_CRASH_9, th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
            DXRootViewLifeCycle dXRootViewLifeCycle = this.rootViewLifeCycle;
            if (dXRootViewLifeCycle != null) {
                dXRootViewLifeCycle.onDetachedFromWindow(this);
            }
        } catch (Throwable th) {
            trackError(DXError.DX_NATIVE_CRASH_10, th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            DXRootViewLifeCycle dXRootViewLifeCycle = this.rootViewLifeCycle;
            if (dXRootViewLifeCycle != null) {
                dXRootViewLifeCycle.onAttachedToWindow(this);
            }
        } catch (Throwable th) {
            trackError(DXError.DX_NATIVE_CRASH_11, th);
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        try {
            super.onStartTemporaryDetach();
            DXRootViewLifeCycle dXRootViewLifeCycle = this.rootViewLifeCycle;
            if (dXRootViewLifeCycle != null) {
                dXRootViewLifeCycle.onStartTemporaryDetach(this);
            }
        } catch (Throwable th) {
            trackError(DXError.DX_NATIVE_CRASH_12, th);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        try {
            super.onFinishTemporaryDetach();
            DXRootViewLifeCycle dXRootViewLifeCycle = this.rootViewLifeCycle;
            if (dXRootViewLifeCycle != null) {
                dXRootViewLifeCycle.onFinishTemporaryDetach(this);
            }
        } catch (Throwable th) {
            trackError(DXError.DX_NATIVE_CRASH_13, th);
        }
    }

    @Override // com.taobao.android.dinamicx.model.DXPools.DXPoolItem
    public Object getKey() {
        return this.data;
    }

    public static abstract class DXRootViewLifeCycle {
        public void dispatchWindowVisibilityChanged(int i) {
        }

        public void onAttachedToWindow() {
        }

        public void onDetachedFromWindow() {
        }

        public void onFinishTemporaryDetach() {
        }

        public void onStartTemporaryDetach() {
        }

        public void onVisibilityChanged(@NonNull View view, int i) {
        }

        public void onWindowVisibilityChanged(int i) {
        }

        public void dispatchWindowVisibilityChanged(DXRootView dXRootView, int i) {
            dispatchWindowVisibilityChanged(i);
        }

        public void onWindowVisibilityChanged(DXRootView dXRootView, int i) {
            onWindowVisibilityChanged(i);
        }

        public void onDetachedFromWindow(DXRootView dXRootView) {
            onDetachedFromWindow();
        }

        public void onAttachedToWindow(DXRootView dXRootView) {
            onAttachedToWindow();
        }

        public void onStartTemporaryDetach(DXRootView dXRootView) {
            onStartTemporaryDetach();
        }

        public void onFinishTemporaryDetach(DXRootView dXRootView) {
            onFinishTemporaryDetach();
        }
    }

    public void _addAnimationWidget(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return;
        }
        if (this.animationWidgets == null) {
            this.animationWidgets = new ArrayList();
        }
        if (this.animationWidgets.contains(dXWidgetNode)) {
            return;
        }
        this.animationWidgets.add(dXWidgetNode);
    }

    public void _removeAnimationWidget(DXWidgetNode dXWidgetNode) {
        List<DXWidgetNode> list = this.animationWidgets;
        if (list == null) {
            return;
        }
        list.remove(dXWidgetNode);
    }

    public boolean _containAnimationWidget(DXWidgetNode dXWidgetNode) {
        List<DXWidgetNode> list;
        if (dXWidgetNode == null || (list = this.animationWidgets) == null || list.size() == 0) {
            return false;
        }
        return this.animationWidgets.contains(dXWidgetNode);
    }

    public List<DXWidgetNode> _getAnimationWidgets() {
        return this.animationWidgets;
    }

    public void _clearAnimationWidgets() {
        this.animationWidgets = new ArrayList();
    }

    public DXNestedScrollerView getDxNestedScrollerView(DXRuntimeContext dXRuntimeContext) {
        if (this.dxNestedScrollerViewMap == null || dXRuntimeContext == null || dXRuntimeContext.getViewPagerIndex() < 0) {
            if (this.dxNestedScrollerView == null) {
                this.dxNestedScrollerView = new DXNestedScrollerView(getContext());
            }
            return this.dxNestedScrollerView;
        }
        DXNestedScrollerView dXNestedScrollerView = this.dxNestedScrollerViewMap.get(Integer.valueOf(dXRuntimeContext.getViewPagerIndex()));
        if (dXNestedScrollerView != null) {
            return dXNestedScrollerView;
        }
        DXNestedScrollerView dXNestedScrollerView2 = new DXNestedScrollerView(getContext());
        this.dxNestedScrollerViewMap.put(Integer.valueOf(dXRuntimeContext.getViewPagerIndex()), dXNestedScrollerView2);
        return dXNestedScrollerView2;
    }

    public DXNestedScrollerView getDxNestedScrollerView() {
        return getDxNestedScrollerView(null);
    }

    public Map<Integer, DXNestedScrollerView> getDxNestedScrollerViewMap() {
        return this.dxNestedScrollerViewMap;
    }

    public void initDxNestedScrollerViewMap() {
        if (this.dxNestedScrollerViewMap == null) {
            this.dxNestedScrollerViewMap = new HashMap();
        }
    }

    public void removeDxNestedScrollerViewMap() {
        this.dxNestedScrollerViewMap = null;
    }

    private void trackError(int i, Throwable th) {
        DXExceptionUtil.printStack(th);
        String str = getBindingXManager() != null ? getBindingXManager().bizType : null;
        if (TextUtils.isEmpty(str)) {
            str = "dinamicx";
        }
        DXAppMonitor.trackerError(str, getDxTemplateItem(), "native", DXMonitorConstant.NATIVE_CRASH, i, DXExceptionUtil.getStackTrace(th));
    }

    public Map<String, String> getPerfromTrackData() {
        return this.perfromTrackData;
    }

    public void setPerfromTrackData(Map<String, String> map) {
        this.perfromTrackData = map;
    }

    public void addPendingInfo(DXPendingRenderInfo dXPendingRenderInfo) {
        if (dXPendingRenderInfo == null) {
            return;
        }
        if (this.pendingRenderInfoStack == null) {
            this.pendingRenderInfoStack = new Stack<>();
        }
        this.pendingRenderInfoStack.push(dXPendingRenderInfo);
    }

    public DXPendingRenderInfo popPendingInfo() {
        Stack<DXPendingRenderInfo> stack = this.pendingRenderInfoStack;
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        return this.pendingRenderInfoStack.pop();
    }
}
