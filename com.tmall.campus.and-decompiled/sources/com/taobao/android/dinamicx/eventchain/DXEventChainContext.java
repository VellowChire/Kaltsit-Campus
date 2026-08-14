package com.taobao.android.dinamicx.eventchain;

import android.text.TextUtils;
import android.view.View;
import com.taobao.analysis.p1452v3.FalcoBusinessSpan;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.analysis.p1452v3.FalcoStage;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.EventChainRecord;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChainContext {
    private static final String FULL_TRACE_TAG = "DXFullTrace";
    private static final String TAG = "DXEventChainContext";
    private WeakReference<AKAbilityRuntimeContext> abilityRuntimeContext;
    private FalcoBusinessSpan businessSpan;
    private FalcoContainerSpan containerSpan;
    private WeakReference<DXEventChainManager> dxEventChainManager;
    private WeakReference<DXRuntimeContext> dxRuntimeContextWeakReference;
    private EventChainRecord.EventChainInfo eventChainInfo;
    private DXEventChains eventChainList;
    private DXEventChainExpressionSourceContext expressionSourceContext;
    private FalcoStage falcoStage;
    private boolean fromEngine;
    private EventChainRecord.LastNodeInfo lastNodeInfo;
    private boolean needInterrupterMega;
    private WeakReference<View> viewWeakReference;
    private boolean isCancel = false;
    private int referenceCount = 0;
    private String eventChainName = "";
    private final AtomicInteger nodeUniqueId = new AtomicInteger(0);

    public DXRuntimeContext getDxRuntimeContext() {
        WeakReference<DXRuntimeContext> weakReference = this.dxRuntimeContextWeakReference;
        DXRuntimeContext dXRuntimeContextForView = weakReference == null ? null : weakReference.get();
        if (dXRuntimeContextForView == null) {
            dXRuntimeContextForView = getDXRuntimeContextForView();
        }
        if (dXRuntimeContextForView != null && dXRuntimeContextForView.getEventChainExpressionSourceContext() == null) {
            dXRuntimeContextForView.setEventChainExpressionSourceContext(this.expressionSourceContext);
        }
        return dXRuntimeContextForView;
    }

    public void updateRuntimeContext() {
        WeakReference<DXRuntimeContext> weakReference = this.dxRuntimeContextWeakReference;
        DXRuntimeContext dXRuntimeContextForView = weakReference == null ? null : weakReference.get();
        if (dXRuntimeContextForView == null) {
            dXRuntimeContextForView = getDXRuntimeContextForView();
        }
        if (dXRuntimeContextForView != null) {
            dXRuntimeContextForView.setEventChainExpressionSourceContext(this.expressionSourceContext);
        }
    }

    private DXRuntimeContext getDXRuntimeContextForView() {
        DXWidgetNode nodeFromTagWidgetNodeOnView;
        WeakReference<View> weakReference = this.viewWeakReference;
        if (weakReference == null || weakReference.get() == null || (nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(this.viewWeakReference.get())) == null || nodeFromTagWidgetNodeOnView.getReferenceNode() == null) {
            return null;
        }
        return nodeFromTagWidgetNodeOnView.getReferenceNode().getDXRuntimeContext();
    }

    public AKAbilityRuntimeContext getAbilityRuntimeContext() {
        WeakReference<AKAbilityRuntimeContext> weakReference = this.abilityRuntimeContext;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void cancel() {
        this.isCancel = true;
        DXEventChainExpressionSourceContext dXEventChainExpressionSourceContext = this.expressionSourceContext;
        if (dXEventChainExpressionSourceContext != null) {
            dXEventChainExpressionSourceContext.setCancel(true);
        }
    }

    public boolean isCancel() {
        return this.isCancel;
    }

    public DXEventChainManager getDxEventChainManager() {
        WeakReference<DXEventChainManager> weakReference = this.dxEventChainManager;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setNativeView(View view) {
        this.viewWeakReference = new WeakReference<>(view);
    }

    public void setDxRuntimeContext(DXRuntimeContext dXRuntimeContext) {
        this.dxRuntimeContextWeakReference = new WeakReference<>(dXRuntimeContext);
    }

    public void setAbilityRuntimeContext(AKAbilityRuntimeContext aKAbilityRuntimeContext) {
        this.abilityRuntimeContext = new WeakReference<>(aKAbilityRuntimeContext);
    }

    public void setDxEventChainManager(DXEventChainManager dXEventChainManager) {
        this.dxEventChainManager = new WeakReference<>(dXEventChainManager);
    }

    public AKAbilityEngine getAbilityEngine() {
        WeakReference<DXEventChainManager> weakReference = this.dxEventChainManager;
        if (weakReference == null || weakReference.get() == null) {
            DXLog.m78477e(TAG, "getAbilityEngine : dxEventChainManager is null");
            return null;
        }
        return this.dxEventChainManager.get().getAbilityEngine();
    }

    public DXEventChains getEventChainList() {
        if (this.eventChainList != null && DXConfigCenter.useNewEventChainList() && this.fromEngine) {
            return this.eventChainList;
        }
        DXRuntimeContext dxRuntimeContext = getDxRuntimeContext();
        if (dxRuntimeContext == null || dxRuntimeContext.getWidgetNode() == null || dxRuntimeContext.getWidgetNode().queryRootWidgetNode() == null) {
            return null;
        }
        return dxRuntimeContext.getWidgetNode().queryRootWidgetNode().getDxEventChains();
    }

    public DXEventChain getDXEventChain(String str) {
        if (TextUtils.isEmpty(str)) {
            DXLog.m78477e(TAG, "getEventChain : eventchain name is null");
            return null;
        }
        DXEventChains eventChainList = getEventChainList();
        if (eventChainList == null) {
            return null;
        }
        return eventChainList.getDxEventChain(str);
    }

    public DXAtomicEventNode getDXAtomicEventNode(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            DXLog.m78477e(TAG, "getAtomicNode : eventchain name  or atomic name is null");
        }
        DXEventChain dXEventChain = getDXEventChain(str);
        if (dXEventChain == null) {
            return null;
        }
        return dXEventChain.getAtomicEvent(str2);
    }

    public void setExpressionSourceContext(DXEventChainExpressionSourceContext dXEventChainExpressionSourceContext) {
        this.expressionSourceContext = dXEventChainExpressionSourceContext;
    }

    public DXEventChainExpressionSourceContext getExpressionSourceContext() {
        return this.expressionSourceContext;
    }

    public void resetNodeUniqueId() {
        this.nodeUniqueId.set(0);
    }

    public int getAndIncrementNodeUniqueId() {
        return this.nodeUniqueId.getAndIncrement();
    }

    public int getNodeUniqueId() {
        return this.nodeUniqueId.get();
    }

    public EventChainRecord.LastNodeInfo getLastNodeInfo() {
        return this.lastNodeInfo;
    }

    public void setLastNodeInfo(EventChainRecord.LastNodeInfo lastNodeInfo) {
        this.lastNodeInfo = lastNodeInfo;
    }

    public EventChainRecord.EventChainInfo getEventChainInfo() {
        return this.eventChainInfo;
    }

    public void setEventChainInfo(EventChainRecord.EventChainInfo eventChainInfo) {
        this.eventChainInfo = eventChainInfo;
    }

    public FalcoBusinessSpan getBusinessSpan() {
        return this.businessSpan;
    }

    public FalcoContainerSpan getContainerSpan() {
        return this.containerSpan;
    }

    public void setBusinessSpan(FalcoBusinessSpan falcoBusinessSpan) {
        this.businessSpan = falcoBusinessSpan;
    }

    public void setContainerSpan(FalcoContainerSpan falcoContainerSpan) {
        this.containerSpan = falcoContainerSpan;
    }

    public int getReferenceCount() {
        DXLog.m78476e(FULL_TRACE_TAG, "getReferenceCount ", Integer.valueOf(this.referenceCount));
        return this.referenceCount;
    }

    public void setReferenceCount(int i) {
        this.referenceCount = i;
    }

    public void addReferenceCount() {
        int i = this.referenceCount + 1;
        this.referenceCount = i;
        DXLog.m78476e(FULL_TRACE_TAG, "addReferenceCount ", Integer.valueOf(i));
    }

    public void subReferenceCount() {
        int i = this.referenceCount;
        if (i > 0) {
            this.referenceCount = i - 1;
        }
        DXLog.m78476e(FULL_TRACE_TAG, "subReferenceCount ", Integer.valueOf(this.referenceCount));
    }

    public void clearReferenceCount() {
        this.referenceCount = 0;
        DXLog.m78476e(FULL_TRACE_TAG, "clearReferenceCount ", 0);
    }

    public String getEventChainName() {
        return TextUtils.isEmpty(this.eventChainName) ? "" : this.eventChainName;
    }

    public void setEventChainName(String str) {
        this.eventChainName = str;
    }

    public FalcoStage getFalcoStage() {
        return this.falcoStage;
    }

    public void setFalcoStage(FalcoStage falcoStage) {
        this.falcoStage = falcoStage;
    }

    public void setEventChainList(DXEventChains dXEventChains) {
        this.eventChainList = dXEventChains;
    }

    public void setFromEngine(boolean z) {
        this.fromEngine = z;
    }

    public boolean isNeedInterrupterMega() {
        return this.needInterrupterMega;
    }

    public void setNeedInterrupterMega(boolean z) {
        this.needInterrupterMega = z;
    }
}
