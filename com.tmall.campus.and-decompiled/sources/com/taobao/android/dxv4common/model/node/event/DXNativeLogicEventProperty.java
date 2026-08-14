package com.taobao.android.dxv4common.model.node.event;

import androidx.annotation.Keep;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dxng.bridge.BridgeContant;
import com.taobao.android.dxv4common.logic.dex.DXNativeLogicLoadTask;
import com.taobao.android.dxv4common.logic.dex.bridge.DXNativeLogicEngine;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXNativeLogicEventProperty extends DXEventProperty {
    String className;
    String methodName;

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public int getEventArgsExprIndex() {
        return -1;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public long getEventNameExprIndex() {
        return -1L;
    }

    public DXNativeLogicEventProperty(String str, String str2) {
        this.className = str;
        this.methodName = str2;
        this.eventType = (byte) 4;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public String getMethodName() {
        return this.methodName;
    }

    @Override // com.taobao.android.dxv4common.model.node.IDXEventProperty
    public boolean executeEvent(final DXEvent dXEvent, final DXRuntimeContext dXRuntimeContext) {
        final long jNanoTime = System.nanoTime();
        final DXRuntimeContext dXRuntimeContextFindRootRuntimeContext = findRootRuntimeContext(dXRuntimeContext.getWidgetNode());
        if (dXRuntimeContextFindRootRuntimeContext == null || dXRuntimeContext.getEngineContext() == null || dXRuntimeContext.getEngineContext().getEngine() == null || dXRuntimeContextFindRootRuntimeContext.getWidgetNode() == null) {
            DXLog.m78477e(BridgeContant.TAG, "call logic 失败 rootRuntimeContext == null");
            return false;
        }
        if (dXRuntimeContext.getDxTemplateItem() == null) {
            DXLog.m78477e(BridgeContant.TAG, "call logic 失败 runtimeContext.getDxTemplateItem() == null");
            return false;
        }
        DXNativeLogicEngine dxNativeLogicEngine = dXRuntimeContextFindRootRuntimeContext.getWidgetNode().getDxv4Properties().getDxNativeLogicEngine();
        if (dxNativeLogicEngine == null) {
            DXNativeLogicLoadTask.syncLoadData(dXRuntimeContextFindRootRuntimeContext.getWidgetNode(), new DXNativeLogicLoadTask.IDXNativeLogicLoadCallback() { // from class: com.taobao.android.dxv4common.model.node.event.DXNativeLogicEventProperty.1
                @Override // com.taobao.android.dxv4common.logic.dex.DXNativeLogicLoadTask.IDXNativeLogicLoadCallback
                public void onFinish() {
                    HashMap map = new HashMap();
                    map.put("dx_runtimeContext", dXRuntimeContext);
                    map.put(BridgeContant.KEY_DX_EVENT, dXEvent);
                    DXNativeLogicEngine dxNativeLogicEngine2 = dXRuntimeContextFindRootRuntimeContext.getWidgetNode().getDxv4Properties().getDxNativeLogicEngine();
                    if (dxNativeLogicEngine2 == null) {
                        DXLog.m78477e(BridgeContant.TAG, " dxNativeLogicEngine  是 null ");
                    } else {
                        dxNativeLogicEngine2.callNativeLogicFunc(dXRuntimeContext, dXEvent, DXNativeLogicEventProperty.this.methodName, map);
                    }
                    long jNanoTime2 = System.nanoTime();
                    DXLog.m78477e(BridgeContant.TAG, "syncLoadData流程 消耗时间为" + ((jNanoTime2 - jNanoTime) / 1000000.0d) + "ms");
                }

                @Override // com.taobao.android.dxv4common.logic.dex.DXNativeLogicLoadTask.IDXNativeLogicLoadCallback
                public void onFail(String str) {
                    DXRemoteLog.remoteLoge(" 构建engine失败，无法执行事件" + str);
                    if (DinamicXEngine.isDebug()) {
                        throw new RuntimeException(str);
                    }
                }
            });
            return true;
        }
        HashMap map = new HashMap();
        map.put("dx_runtimeContext", dXRuntimeContext);
        map.put(BridgeContant.KEY_DX_EVENT, dXEvent);
        dxNativeLogicEngine.callNativeLogicFunc(dXRuntimeContext, dXEvent, this.methodName, map);
        long jNanoTime2 = System.nanoTime();
        DXLog.m78477e(BridgeContant.TAG, "消耗时间为" + ((jNanoTime2 - jNanoTime) / 1000000.0d) + "ms");
        return true;
    }

    private DXRuntimeContext findRootRuntimeContext(DXWidgetNode dXWidgetNode) {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
        if (dXWidgetNode == null || (dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode()) == null) {
            return null;
        }
        if ((dXWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) dXWidgetNodeQueryRootWidgetNode.getParentWidget()).get__StorageType() == 1) {
            return findRootRuntimeContext(dXWidgetNodeQueryRootWidgetNode.getParentWidget());
        }
        return dXWidgetNodeQueryRootWidgetNode.getDXRuntimeContext();
    }
}
